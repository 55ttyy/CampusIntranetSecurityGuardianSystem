package com.ws.quartz.task;

import com.ws.common.constant.HttpStatus;
import com.ws.common.constant.MyRedisKeyHead;
import com.ws.common.core.redis.RedisCache;
import com.ws.system.domain.WsSwitchStrategy;
import com.ws.system.service.IWsSwitchStrategyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;


@Component("strategyTask")
public class StrategyTask
{
    @Autowired
    private IWsSwitchStrategyService switchStrategyService;
    @Autowired
    private RedisCache redisCache;

    private String SwitchStrategyRedisSaveHead = MyRedisKeyHead.SwitchStrategyRedisSaveHead;
    // 定时 获取数据库中的交换机策略，
    // 将获取策略 分组 放入 redis 中
    // 当交换机发送心跳数据时 返回其对应策略
    public void SwitchStrategyUpdate()
    {
        List<WsSwitchStrategy> wsSwitchStrategies = switchStrategyService.selectWsSwitchStrategyList(new WsSwitchStrategy());

        System.out.println("wsSwitchStrategies = " + wsSwitchStrategies);
        Map<String,List<WsSwitchStrategy>> groupedStrategy = wsSwitchStrategies.stream()
                .collect(
                        Collectors.groupingBy(WsSwitchStrategy::getSwitchNumber)
                );
        groupedStrategy.forEach((key,value)->{
            Set<WsSwitchStrategy> collect = new HashSet<>(value);

            redisCache.setCacheSet(SwitchStrategyRedisSaveHead+key,collect,30, TimeUnit.SECONDS);
        });
    }
}
