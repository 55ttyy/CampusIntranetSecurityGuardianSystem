package com.ws.quartz.dto;


import com.ws.system.domain.WsSwitch;

import java.util.List;

public class DeviceInfo {
    private String code;
    private String status;
    private List<WsSwitch> data;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<WsSwitch> getData() {
        return data;
    }

    public void setData(List<WsSwitch> data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "DeviceInfo{" +
                "code='" + code + '\'' +
                ", status='" + status + '\'' +
                ", data=" + data +
                '}';
    }
}
