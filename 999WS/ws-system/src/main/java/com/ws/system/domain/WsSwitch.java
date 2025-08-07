package com.ws.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 交换机设备信息对象 ws_switch
 * 
 * @author ruoyi
 * @date 2025-08-05
 */
public class WsSwitch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 设备ID */
    private String switchId;

    /** 设备序列号 */
    @Excel(name = "设备序列号")
    private String switchNumber;

    /** 设备简称 */
    @Excel(name = "设备简称")
    private String switchName;

    /** 设备MAC地址 */
    @Excel(name = "设备MAC地址")
    private String switchMac;

    /** 设备IP地址 */
    @Excel(name = "设备IP地址")
    private String switchIp;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private String switchType;

    /** 嵌入式软件版本 */
    @Excel(name = "嵌入式软件版本")
    private String embeddedSoftwareVersion;

    /** 交换机硬件版本 */
    @Excel(name = "交换机硬件版本")
    private String switchVersion;

    /** 设备状态 */
    @Excel(name = "设备状态")
    private Long onlineStatus;

    /** 上次上线时间 */
    @Excel(name = "上次上线时间")
    private Long onlineTime;

    /** 上次下线时间 */
    @Excel(name = "上次下线时间")
    private Long offlineTime;

    public void setSwitchId(String switchId) 
    {
        this.switchId = switchId;
    }

    public String getSwitchId() 
    {
        return switchId;
    }

    public void setSwitchNumber(String switchNumber) 
    {
        this.switchNumber = switchNumber;
    }

    public String getSwitchNumber() 
    {
        return switchNumber;
    }

    public void setSwitchName(String switchName) 
    {
        this.switchName = switchName;
    }

    public String getSwitchName() 
    {
        return switchName;
    }

    public void setSwitchMac(String switchMac) 
    {
        this.switchMac = switchMac;
    }

    public String getSwitchMac() 
    {
        return switchMac;
    }

    public void setSwitchIp(String switchIp) 
    {
        this.switchIp = switchIp;
    }

    public String getSwitchIp() 
    {
        return switchIp;
    }

    public void setSwitchType(String switchType) 
    {
        this.switchType = switchType;
    }

    public String getSwitchType() 
    {
        return switchType;
    }

    public void setEmbeddedSoftwareVersion(String embeddedSoftwareVersion) 
    {
        this.embeddedSoftwareVersion = embeddedSoftwareVersion;
    }

    public String getEmbeddedSoftwareVersion() 
    {
        return embeddedSoftwareVersion;
    }

    public void setSwitchVersion(String switchVersion) 
    {
        this.switchVersion = switchVersion;
    }

    public String getSwitchVersion() 
    {
        return switchVersion;
    }

    public void setOnlineStatus(Long onlineStatus) 
    {
        this.onlineStatus = onlineStatus;
    }

    public Long getOnlineStatus() 
    {
        return onlineStatus;
    }

    public void setOnlineTime(Long onlineTime) 
    {
        this.onlineTime = onlineTime;
    }

    public Long getOnlineTime() 
    {
        return onlineTime;
    }

    public void setOfflineTime(Long offlineTime) 
    {
        this.offlineTime = offlineTime;
    }

    public Long getOfflineTime() 
    {
        return offlineTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("switchId", getSwitchId())
            .append("switchNumber", getSwitchNumber())
            .append("switchName", getSwitchName())
            .append("switchMac", getSwitchMac())
            .append("switchIp", getSwitchIp())
            .append("switchType", getSwitchType())
            .append("embeddedSoftwareVersion", getEmbeddedSoftwareVersion())
            .append("switchVersion", getSwitchVersion())
            .append("onlineStatus", getOnlineStatus())
            .append("onlineTime", getOnlineTime())
            .append("offlineTime", getOfflineTime())
            .toString();
    }
}
