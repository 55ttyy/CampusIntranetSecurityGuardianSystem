package com.ws.system.service;

import java.util.List;
import com.ws.system.domain.WsSwitchStrategy;

/**
 * 网络交换策略配置Service接口
 * 
 * @author ruoyi
 * @date 2025-08-08
 */
public interface IWsSwitchStrategyService 
{
    /**
     * 查询网络交换策略配置
     * 
     * @param strategyId 网络交换策略配置主键
     * @return 网络交换策略配置
     */
    public WsSwitchStrategy selectWsSwitchStrategyByStrategyId(Long strategyId);

    /**
     * 查询网络交换策略配置列表
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 网络交换策略配置集合
     */
    public List<WsSwitchStrategy> selectWsSwitchStrategyList(WsSwitchStrategy wsSwitchStrategy);

    /**
     * 根据 switchNumber 获取所有对应交换机策略
     * @param wsSwitchStrategy
     * @return
     */
    public List<WsSwitchStrategy> selectWsSwitchStrategyBySwitchNumberList(String switchNumber);

    /**
     * 新增网络交换策略配置
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 结果
     */
    public int insertWsSwitchStrategy(WsSwitchStrategy wsSwitchStrategy);

    /**
     * 修改网络交换策略配置
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 结果
     */
    public int updateWsSwitchStrategy(WsSwitchStrategy wsSwitchStrategy);

    /**
     * 批量删除网络交换策略配置
     * 
     * @param strategyIds 需要删除的网络交换策略配置主键集合
     * @return 结果
     */
    public int deleteWsSwitchStrategyByStrategyIds(Long[] strategyIds);

    /**
     * 删除网络交换策略配置信息
     * 
     * @param strategyId 网络交换策略配置主键
     * @return 结果
     */
    public int deleteWsSwitchStrategyByStrategyId(Long strategyId);
}
