package com.ws.system.service;

import java.util.List;
import com.ws.system.domain.FlinkJob;

/**
 * Flink作业监控Service接口
 * 
 * @author WS
 * @date 2025-08-14
 */
public interface IFlinkJobService 
{
    /**
     * 查询Flink作业监控
     * 
     * @param id Flink作业监控主键
     * @return Flink作业监控
     */
    public FlinkJob selectFlinkJobById(Long id);

    /**
     * 查询Flink作业监控列表
     * 
     * @param flinkJob Flink作业监控
     * @return Flink作业监控集合
     */
    public List<FlinkJob> selectFlinkJobList(FlinkJob flinkJob);

    /**
     * 新增Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    public int insertFlinkJob(FlinkJob flinkJob);

    /**
     * 修改Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    public int updateFlinkJob(FlinkJob flinkJob);

    /**
     * 批量删除Flink作业监控
     * 
     * @param ids 需要删除的Flink作业监控主键集合
     * @return 结果
     */
    public int deleteFlinkJobByIds(Long[] ids);

    /**
     * 删除Flink作业监控信息
     * 
     * @param id Flink作业监控主键
     * @return 结果
     */
    public int deleteFlinkJobById(Long id);
}
