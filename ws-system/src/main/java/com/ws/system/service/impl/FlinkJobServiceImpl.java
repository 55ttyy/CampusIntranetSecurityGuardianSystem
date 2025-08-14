package com.ws.system.service.impl;

import java.util.List;
import com.ws.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.FlinkJobMapper;
import com.ws.system.domain.FlinkJob;
import com.ws.system.service.IFlinkJobService;

/**
 * Flink作业监控Service业务层处理
 * 
 * @author WS
 * @date 2025-08-14
 */
@Service
public class FlinkJobServiceImpl implements IFlinkJobService 
{
    @Autowired
    private FlinkJobMapper flinkJobMapper;

    /**
     * 查询Flink作业监控
     * 
     * @param id Flink作业监控主键
     * @return Flink作业监控
     */
    @Override
    public FlinkJob selectFlinkJobById(Long id)
    {
        return flinkJobMapper.selectFlinkJobById(id);
    }

    /**
     * 查询Flink作业监控列表
     * 
     * @param flinkJob Flink作业监控
     * @return Flink作业监控
     */
    @Override
    public List<FlinkJob> selectFlinkJobList(FlinkJob flinkJob)
    {
        return flinkJobMapper.selectFlinkJobList(flinkJob);
    }

    /**
     * 新增Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    @Override
    public int insertFlinkJob(FlinkJob flinkJob)
    {
        flinkJob.setCreateTime(DateUtils.getNowDate());
        return flinkJobMapper.insertFlinkJob(flinkJob);
    }

    /**
     * 修改Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    @Override
    public int updateFlinkJob(FlinkJob flinkJob)
    {
        flinkJob.setUpdateTime(DateUtils.getNowDate());
        return flinkJobMapper.updateFlinkJob(flinkJob);
    }

    /**
     * 批量删除Flink作业监控
     * 
     * @param ids 需要删除的Flink作业监控主键
     * @return 结果
     */
    @Override
    public int deleteFlinkJobByIds(Long[] ids)
    {
        return flinkJobMapper.deleteFlinkJobByIds(ids);
    }

    /**
     * 删除Flink作业监控信息
     * 
     * @param id Flink作业监控主键
     * @return 结果
     */
    @Override
    public int deleteFlinkJobById(Long id)
    {
        return flinkJobMapper.deleteFlinkJobById(id);
    }
}
