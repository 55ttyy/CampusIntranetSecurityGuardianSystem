package com.ws.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 融合日志对象 merged_network_packet
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
public class MergedNetworkPacket extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID  强制将数值型Long转为字符串类型 */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /** 源IP地址 */
    @Excel(name = "源IP地址")
    private String srcIp;

    /** 目标IP地址 */
    @Excel(name = "目标IP地址")
    private String dstIp;

    /** 源端口号 */
    @Excel(name = "源端口号")
    private Long srcPort;

    /** 目标端口号 */
    @Excel(name = "目标端口号")
    private Long dstPort;

    /** 源MAC地址 */
    @Excel(name = "源MAC地址")
    private String srcMac;

    /** 目标MAC地址 */
    @Excel(name = "目标MAC地址")
    private String dstMac;

    /** 协议类型 */
    @Excel(name = "协议类型")
    private Long protocol;

    /** 设备序列号 */
    @Excel(name = "设备序列号")
    private String equipmentNumber;

    /** 融合包数量 */
    @Excel(name = "融合包数量")
    private Long mergedQuantity;

    /** 融合ID列表（JSON数组） */
    @Excel(name = "融合ID列表", readConverterExp = "J=SON数组")
    private String mergedIds;

    /** 时间窗口起始 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "时间窗口起始", width = 30, dateFormat = "yyyy-MM-dd  HH:mm:ss")
    private Date mergedStartTime;

    /** 时间窗口结束 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "时间窗口结束", width = 30, dateFormat = "yyyy-MM-dd  HH:mm:ss")
    private Date mergedEndTime;

    /** 日志类型 */
    @Excel(name = "日志类型")
    private Long dataType;

    /** 处理人 */
    @Excel(name = "处理人")
    private String processingPersonnelName;

    /** 处理状态 */
    @Excel(name = "处理状态")
    private Long processingStatus;

    /** 处理方法 */
    @Excel(name = "处理方法")
    private Long processingMethod;

    /** 处理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "处理时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date processingTime;

    /** 处理详情 */
    @Excel(name = "处理详情")
    private String processingRemark;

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

    public void setDstIp(String dstIp) 
    {
        this.dstIp = dstIp;
    }

    public String getDstIp() 
    {
        return dstIp;
    }

    public void setSrcPort(Long srcPort) 
    {
        this.srcPort = srcPort;
    }

    public Long getSrcPort() 
    {
        return srcPort;
    }

    public void setDstPort(Long dstPort) 
    {
        this.dstPort = dstPort;
    }

    public Long getDstPort() 
    {
        return dstPort;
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

    public void setProtocol(Long protocol) 
    {
        this.protocol = protocol;
    }

    public Long getProtocol() 
    {
        return protocol;
    }

    public void setEquipmentNumber(String equipmentNumber) 
    {
        this.equipmentNumber = equipmentNumber;
    }

    public String getEquipmentNumber() 
    {
        return equipmentNumber;
    }

    public void setMergedQuantity(Long mergedQuantity) 
    {
        this.mergedQuantity = mergedQuantity;
    }

    public Long getMergedQuantity() 
    {
        return mergedQuantity;
    }

    public void setMergedIds(String mergedIds)
    {
        this.mergedIds = mergedIds;
    }

    public String getMergedIds()
    {
        return mergedIds;
    }

    public void setMergedStartTime(Date mergedStartTime) 
    {
        this.mergedStartTime = mergedStartTime;
    }

    public Date getMergedStartTime() 
    {
        return mergedStartTime;
    }

    public void setMergedEndTime(Date mergedEndTime) 
    {
        this.mergedEndTime = mergedEndTime;
    }

    public Date getMergedEndTime() 
    {
        return mergedEndTime;
    }

    public void setDataType(Long dataType) 
    {
        this.dataType = dataType;
    }

    public Long getDataType() 
    {
        return dataType;
    }

    public void setProcessingPersonnelName(String processingPersonnelName) 
    {
        this.processingPersonnelName = processingPersonnelName;
    }

    public String getProcessingPersonnelName() 
    {
        return processingPersonnelName;
    }

    public void setProcessingStatus(Long processingStatus) 
    {
        this.processingStatus = processingStatus;
    }

    public Long getProcessingStatus() 
    {
        return processingStatus;
    }

    public void setProcessingMethod(Long processingMethod) 
    {
        this.processingMethod = processingMethod;
    }

    public Long getProcessingMethod() 
    {
        return processingMethod;
    }

    public void setProcessingTime(Date processingTime) 
    {
        this.processingTime = processingTime;
    }

    public Date getProcessingTime() 
    {
        return processingTime;
    }

    public void setProcessingRemark(String processingRemark)
    {
        this.processingRemark = processingRemark;
    }

    public String getProcessingRemark()
    {
        return processingRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("srcIp", getSrcIp())
            .append("dstIp", getDstIp())
            .append("srcPort", getSrcPort())
            .append("dstPort", getDstPort())
            .append("srcMac", getSrcMac())
            .append("dstMac", getDstMac())
            .append("protocol", getProtocol())
            .append("equipmentNumber", getEquipmentNumber())
            .append("mergedQuantity", getMergedQuantity())
            .append("mergedIds", getMergedIds())
            .append("mergedStartTime", getMergedStartTime())
            .append("mergedEndTime", getMergedEndTime())
            .append("dataType", getDataType())
            .append("processingPersonnelName", getProcessingPersonnelName())
            .append("processingStatus", getProcessingStatus())
            .append("processingMethod", getProcessingMethod())
            .append("processingTime", getProcessingTime())
            .append("processingRemark", getProcessingRemark())
            .toString();
    }
}
