package com.ws.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * Flink作业监控对象 flink_job
 * 
 * @author WS
 * @date 2025-08-14
 */
public class FlinkJob extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** Flink作业ID */
    @Excel(name = "Flink作业ID")
    private String jid;

    /** 作业名称 */
    @Excel(name = "作业名称")
    private String name;

    /** 作业状态(RUNNING/FINISHED/FAILED等) */
    @Excel(name = "作业状态(RUNNING/FINISHED/FAILED等)")
    private String state;

    /** 开始时间(时间戳) */
    @Excel(name = "开始时间(时间戳)")
    private Long startTime;

    /** 结束时间(时间戳) */
    @Excel(name = "结束时间(时间戳)")
    private Long endTime;

    /** 持续时间(毫秒) */
    @Excel(name = "持续时间(毫秒)")
    private Long duration;

    /** 最后修改时间(时间戳) */
    @Excel(name = "最后修改时间(时间戳)")
    private Long lastModification;

    /** 总任务数 */
    @Excel(name = "总任务数")
    private Long total;

    /** 运行中任务数 */
    @Excel(name = "运行中任务数")
    private Long running;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setJid(String jid) 
    {
        this.jid = jid;
    }

    public String getJid() 
    {
        return jid;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setState(String state) 
    {
        this.state = state;
    }

    public String getState() 
    {
        return state;
    }

    public void setStartTime(Long startTime) 
    {
        this.startTime = startTime;
    }

    public Long getStartTime() 
    {
        return startTime;
    }

    public void setEndTime(Long endTime) 
    {
        this.endTime = endTime;
    }

    public Long getEndTime() 
    {
        return endTime;
    }

    public void setDuration(Long duration) 
    {
        this.duration = duration;
    }

    public Long getDuration() 
    {
        return duration;
    }

    public void setLastModification(Long lastModification) 
    {
        this.lastModification = lastModification;
    }

    public Long getLastModification() 
    {
        return lastModification;
    }

    public void setTotal(Long total) 
    {
        this.total = total;
    }

    public Long getTotal() 
    {
        return total;
    }

    public void setRunning(Long running) 
    {
        this.running = running;
    }

    public Long getRunning() 
    {
        return running;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("jid", getJid())
            .append("name", getName())
            .append("state", getState())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("duration", getDuration())
            .append("lastModification", getLastModification())
            .append("total", getTotal())
            .append("running", getRunning())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
