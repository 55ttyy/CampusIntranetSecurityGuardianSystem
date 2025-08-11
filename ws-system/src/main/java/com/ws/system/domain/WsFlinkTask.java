package com.ws.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 规则模块对象 ws_flink_task
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
public class WsFlinkTask extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 任务编号 */
    private Long id;

    /** 源IP */
    @Excel(name = "源IP")
    private String srcIp;

    /** 源端口 */
    @Excel(name = "源端口")
    private Long srcPort;

    /** 目的IP */
    @Excel(name = "目的IP")
    private String dstIp;

    /** 目的端口 */
    @Excel(name = "目的端口")
    private Long dstPort;

    /** 协议类型 */
    @Excel(name = "协议类型")
    private Long protocol;

    /** 源mac */
    @Excel(name = "源mac")
    private String srcMac;

    /** 目的mac */
    @Excel(name = "目的mac")
    private String dstMac;

    /** 任务运行时间 */
    @Excel(name = "任务运行时间")
    private String durationTime;

    /** 任务状态 */
    @Excel(name = "任务状态")
    private Long taskStatus;

    /** 任务参数 */
    @Excel(name = "任务参数")
    private String taskParam;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setSrcIp(String srcIp) 
    {
        this.srcIp = srcIp;
    }

    public String getSrcIp() 
    {
        return srcIp;
    }

    public void setSrcPort(Long srcPort) 
    {
        this.srcPort = srcPort;
    }

    public Long getSrcPort() 
    {
        return srcPort;
    }

    public void setDstIp(String dstIp) 
    {
        this.dstIp = dstIp;
    }

    public String getDstIp() 
    {
        return dstIp;
    }

    public void setDstPort(Long dstPort) 
    {
        this.dstPort = dstPort;
    }

    public Long getDstPort() 
    {
        return dstPort;
    }

    public void setProtocol(Long protocol) 
    {
        this.protocol = protocol;
    }

    public Long getProtocol() 
    {
        return protocol;
    }

    public void setSrcMac(String srcMac) 
    {
        this.srcMac = srcMac;
    }

    public String getSrcMac() 
    {
        return srcMac;
    }

    public void setDstMac(String dstMac) 
    {
        this.dstMac = dstMac;
    }

    public String getDstMac() 
    {
        return dstMac;
    }

    public void setDurationTime(String durationTime) 
    {
        this.durationTime = durationTime;
    }

    public String getDurationTime() 
    {
        return durationTime;
    }

    public void setTaskStatus(Long taskStatus) 
    {
        this.taskStatus = taskStatus;
    }

    public Long getTaskStatus() 
    {
        return taskStatus;
    }

    public void setTaskParam(String taskParam) 
    {
        this.taskParam = taskParam;
    }

    public String getTaskParam() 
    {
        return taskParam;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("srcIp", getSrcIp())
            .append("srcPort", getSrcPort())
            .append("dstIp", getDstIp())
            .append("dstPort", getDstPort())
            .append("protocol", getProtocol())
            .append("srcMac", getSrcMac())
            .append("dstMac", getDstMac())
            .append("createTime", getCreateTime())
            .append("durationTime", getDurationTime())
            .append("taskStatus", getTaskStatus())
            .append("taskParam", getTaskParam())
            .toString();
    }
}
