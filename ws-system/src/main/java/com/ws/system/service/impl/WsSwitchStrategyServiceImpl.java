package com.ws.system.service.impl;

import java.util.Collections;
import java.util.List;
import com.ws.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.WsSwitchStrategyMapper;
import com.ws.system.domain.WsSwitchStrategy;
import com.ws.system.service.IWsSwitchStrategyService;

/**
 * 网络交换策略配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-08
 */
@Service
public class WsSwitchStrategyServiceImpl implements IWsSwitchStrategyService 
{
    @Autowired
    private WsSwitchStrategyMapper wsSwitchStrategyMapper;

    /**
     * 查询网络交换策略配置
     * 
     * @param strategyId 网络交换策略配置主键
     * @return 网络交换策略配置
     */
    @Override
    public WsSwitchStrategy selectWsSwitchStrategyByStrategyId(Long strategyId)
    {
        return wsSwitchStrategyMapper.selectWsSwitchStrategyByStrategyId(strategyId);
    }

    /**
     * 查询网络交换策略配置列表
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 网络交换策略配置
     */
    @Override
    public List<WsSwitchStrategy> selectWsSwitchStrategyList(WsSwitchStrategy wsSwitchStrategy)
    {
        return wsSwitchStrategyMapper.selectWsSwitchStrategyList(wsSwitchStrategy);
    }

    @Override
    public List<WsSwitchStrategy> selectWsSwitchStrategyBySwitchNumberList(String switchNumber) {

        return wsSwitchStrategyMapper.selectWsSwitchStrategyBySwitchNumberList(switchNumber);
    }

    /**
     * 新增网络交换策略配置
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 结果
     */
    @Override
    public int insertWsSwitchStrategy(WsSwitchStrategy wsSwitchStrategy)
    {
        wsSwitchStrategy.setCreateTime(DateUtils.getNowDate());
        return wsSwitchStrategyMapper.insertWsSwitchStrategy(wsSwitchStrategy);
    }

    /**
     * 修改网络交换策略配置
     * 
     * @param wsSwitchStrategy 网络交换策略配置
     * @return 结果
     */
    @Override
    public int updateWsSwitchStrategy(WsSwitchStrategy wsSwitchStrategy)
    {
        wsSwitchStrategy.setUpdateTime(DateUtils.getNowDate());
        return wsSwitchStrategyMapper.updateWsSwitchStrategy(wsSwitchStrategy);
    }

    /**
     * 批量删除网络交换策略配置
     * 
     * @param strategyIds 需要删除的网络交换策略配置主键
     * @return 结果
     */
    @Override
    public int deleteWsSwitchStrategyByStrategyIds(Long[] strategyIds)
    {
        return wsSwitchStrategyMapper.deleteWsSwitchStrategyByStrategyIds(strategyIds);
    }

    /**
     * 删除网络交换策略配置信息
     * 
     * @param strategyId 网络交换策略配置主键
     * @return 结果
     */
    @Override
    public int deleteWsSwitchStrategyByStrategyId(Long strategyId)
    {
        return wsSwitchStrategyMapper.deleteWsSwitchStrategyByStrategyId(strategyId);
    }
}
