package com.laboratory.application.security.cache;

import com.laboratory.common.event.ApiRulesChangedEvent;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import com.laboratory.infrastructure.mybatis.mapper.ApiMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.util.AntPathMatcher;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * 接口权限缓存
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ApiRuleCache {

    private final ApiMapper apiMapper;

    private final AntPathMatcher ant = new AntPathMatcher();

    private final AtomicReference<Map<String, List<Api>>> cacheRef = new AtomicReference<>(Map.of());

    /**
     * 初始化
     */
    @PostConstruct
    public void init() {
        refresh();
    }

    /**
     * 监听数据库更新
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onApiRulesChanged(ApiRulesChangedEvent event) {
        log.info("监听数据库更新：{}", event.reason());
        refresh();
    }

    /**
     * 刷新缓存
     */
    public void refresh() {
        HashMap<String, List<Api>> map = new HashMap<>();
        for (Api api : apiMapper.selectEnableApis()) {
            String method = api.getHttpMethod() == null ? "GET" : api.getHttpMethod().toUpperCase();
            map.computeIfAbsent(method, k -> new ArrayList<>()).add(api);
        }
        map.values().forEach(
                list -> list
                        .sort(
                                Comparator.comparingInt(api -> api.getPath() == null ? 0 : api.getPath().length())
                        )
        );
        Map<String, List<Api>> immutable = map.entrySet().stream()
                .collect(
                        Collectors.toUnmodifiableMap(
                                Map.Entry::getKey,
                                e -> List.copyOf(e.getValue())
                        )
                );
        cacheRef.set(immutable);
    }

    /**
     * 匹配 Api
     *
     * @param method  请求方法
     * @param reqPath 请求路径
     * @return api
     */
    public Optional<Api> match(String method, String reqPath) {
        /**
         * 匹配方法
         */
        List<Api> rules = cacheRef.get().getOrDefault(
                Optional.ofNullable(method).orElse("GET").toUpperCase(Locale.ROOT),
                List.of()
        );
        /**
         * 匹配路径
         */
        for (int i = rules.size() - 1; i >= 0; i--) {
            Api api = rules.get(i);
            if (ant.match(api.getPath(), reqPath)) {
                return Optional.of(api);
            }
        }
        return Optional.empty();
    }

}
