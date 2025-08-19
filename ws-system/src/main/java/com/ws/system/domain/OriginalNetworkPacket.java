package com.ws.system.domain;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 原始网络数据包对象 original_network_packet
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
public class OriginalNetworkPacket extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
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

    /** 协议类型：6-TCP,17-UDP,1-ICMP */
    @Excel(name = "协议类型：6-TCP,17-UDP,1-ICMP")
    private Long protocol;

    /** 设备编码 */
    @Excel(name = "设备编码")
    private String equipmentNumber;

    /** 数据收集时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "数据收集时间", width = 30, dateFormat = "yyyy-MM-dd  HH:mm:ss")
    private Date collectTime;

    /** 数据类型：0-告警数据, 1-流量数据 */
    @Excel(name = "数据类型：0-告警数据, 1-流量数据")
    private Long dataType;

    private String mergedIds;

    public String getMergedIds() {
        return mergedIds;
    }

    public void setMergedIds(String mergedIds) {
        this.mergedIds = mergedIds;
    }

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

    public void setCollectTime(Date collectTime) 
    {
        this.collectTime = collectTime;
    }

    public Date getCollectTime() 
    {
        return collectTime;
    }

    public void setDataType(Long dataType) 
    {
        this.dataType = dataType;
    }

    public Long getDataType() 
    {
        return dataType;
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
            .append("collectTime", getCollectTime())
            .append("dataType", getDataType())
            .append("mergedIds", getMergedIds())
            .toString();
    }
}
