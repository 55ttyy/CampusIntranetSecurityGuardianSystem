package com.ws.system.mapper;

import java.util.List;
import com.ws.system.domain.WsSwitchStrategy;
import org.springframework.data.repository.query.Param;

/**
 * 网络交换策略配置Mapper接口
 * 
 * @author ruoyi
 * @date 2025-08-08
 */
public interface WsSwitchStrategyMapper 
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
     * 删除网络交换策略配置
     * 
     * @param strategyId 网络交换策略配置主键
     * @return 结果
     */
    public int deleteWsSwitchStrategyByStrategyId(Long strategyId);

    /**
     * 批量删除网络交换策略配置
     * 
     * @param strategyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWsSwitchStrategyByStrategyIds(Long[] strategyIds);

    List<WsSwitchStrategy> selectWsSwitchStrategyBySwitchNumberList(@Param("switchNumber") String switchNumber);
}
