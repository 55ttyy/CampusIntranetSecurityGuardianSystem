package com.ws.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.MergedSwitchStrategyMapper;
import com.ws.system.domain.MergedSwitchStrategy;
import com.ws.system.service.IMergedSwitchStrategyService;

/**
 * 融合日志与策略对应Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
@Service
public class MergedSwitchStrategyServiceImpl implements IMergedSwitchStrategyService 
{
    @Autowired
    private MergedSwitchStrategyMapper mergedSwitchStrategyMapper;

    /**
     * 查询融合日志与策略对应
     * 
     * @param id 融合日志与策略对应主键
     * @return 融合日志与策略对应
     */
    @Override
    public MergedSwitchStrategy selectMergedSwitchStrategyById(Long id)
    {
        return mergedSwitchStrategyMapper.selectMergedSwitchStrategyById(id);
    }

    /**
     * 查询融合日志与策略对应列表
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 融合日志与策略对应
     */
    @Override
    public List<MergedSwitchStrategy> selectMergedSwitchStrategyList(MergedSwitchStrategy mergedSwitchStrategy)
    {
        return mergedSwitchStrategyMapper.selectMergedSwitchStrategyList(mergedSwitchStrategy);
    }

    /**
     * 新增融合日志与策略对应
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 结果
     */
    @Override
    public int insertMergedSwitchStrategy(MergedSwitchStrategy mergedSwitchStrategy)
    {
        return mergedSwitchStrategyMapper.insertMergedSwitchStrategy(mergedSwitchStrategy);
    }

    /**
     * 修改融合日志与策略对应
     * 
     * @param mergedSwitchStrategy 融合日志与策略对应
     * @return 结果
     */
    @Override
    public int updateMergedSwitchStrategy(MergedSwitchStrategy mergedSwitchStrategy)
    {
        return mergedSwitchStrategyMapper.updateMergedSwitchStrategy(mergedSwitchStrategy);
    }

    /**
     * 批量删除融合日志与策略对应
     * 
     * @param ids 需要删除的融合日志与策略对应主键
     * @return 结果
     */
    @Override
    public int deleteMergedSwitchStrategyByIds(Long[] ids)
    {
        return mergedSwitchStrategyMapper.deleteMergedSwitchStrategyByIds(ids);
    }

    /**
     * 删除融合日志与策略对应信息
     * 
     * @param id 融合日志与策略对应主键
     * @return 结果
     */
    @Override
    public int deleteMergedSwitchStrategyById(Long id)
    {
        return mergedSwitchStrategyMapper.deleteMergedSwitchStrategyById(id);
    }
}
