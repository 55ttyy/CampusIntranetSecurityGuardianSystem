package com.ws.system.mapper;

import java.util.List;
import com.ws.system.domain.MergedSwitchStrategy;

/**
 * 融合日志与策略对应Mapper接口
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
public interface MergedSwitchStrategyMapper 
{
    /**
     * 查询融合日志与策略对应
     * 
     * @param id 融合日志与策略对应主键
     * @return 融合日志与策略对应
     */
    public MergedSwitchStrategy selectMergedSwitchStrategyById(Long id);

    /**
     * 查询融合日志与策略对应列表
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 融合日志与策略对应集合
     */
    public List<MergedSwitchStrategy> selectMergedSwitchStrategyList(MergedSwitchStrategy mergedSwitchStrategy);

    /**
     * 新增融合日志与策略对应
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 结果
     */
    public int insertMergedSwitchStrategy(MergedSwitchStrategy mergedSwitchStrategy);

    /**
     * 修改融合日志与策略对应
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 结果
     */
    public int updateMergedSwitchStrategy(MergedSwitchStrategy mergedSwitchStrategy);

    /**
     * 删除融合日志与策略对应
     * 
     * @param id 融合日志与策略对应主键
     * @return 结果
     */
    public int deleteMergedSwitchStrategyById(Long id);

    /**
     * 批量删除融合日志与策略对应
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMergedSwitchStrategyByIds(Long[] ids);
}
