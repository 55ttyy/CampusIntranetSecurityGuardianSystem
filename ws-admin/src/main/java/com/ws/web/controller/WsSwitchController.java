package com.ws.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ws.common.annotation.Log;
import com.ws.common.core.controller.BaseController;
import com.ws.common.core.domain.AjaxResult;
import com.ws.common.enums.BusinessType;
import com.ws.system.domain.WsSwitch;
import com.ws.system.service.IWsSwitchService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;

/**
 * 交换机设备信息Controller
 * 
 * @author ruoyi
 * @date 2025-08-05
 */
@RestController
@RequestMapping("/system/switch")
public class WsSwitchController extends BaseController
{
    @Autowired
    private IWsSwitchService wsSwitchService;

    /**
     * 查询交换机设备信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:switch:list')")
    @GetMapping("/list")
    public TableDataInfo list(WsSwitch wsSwitch)
    {
        startPage();
        List<WsSwitch> list = wsSwitchService.selectWsSwitchList(wsSwitch);
        return getDataTable(list);
    }

    /**
     * 导出交换机设备信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:switch:export')")
    @Log(title = "交换机设备信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WsSwitch wsSwitch)
    {
        List<WsSwitch> list = wsSwitchService.selectWsSwitchList(wsSwitch);
        ExcelUtil<WsSwitch> util = new ExcelUtil<WsSwitch>(WsSwitch.class);
        util.exportExcel(response, list, "交换机设备信息数据");
    }

    /**
     * 获取交换机设备信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:switch:query')")
    @GetMapping(value = "/{switchId}")
    public AjaxResult getInfo(@PathVariable("switchId") String switchId)
    {
        return success(wsSwitchService.selectWsSwitchBySwitchId(switchId));
    }

    /**
     * 新增交换机设备信息
     */
    @PreAuthorize("@ss.hasPermi('system:switch:add')")
    @Log(title = "交换机设备信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WsSwitch wsSwitch)
    {
        return toAjax(wsSwitchService.insertWsSwitch(wsSwitch));
    }

    /**
     * 修改交换机设备信息
     */
    @PreAuthorize("@ss.hasPermi('system:switch:edit')")
    @Log(title = "交换机设备信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WsSwitch wsSwitch)
    {
        return toAjax(wsSwitchService.updateWsSwitch(wsSwitch));
    }

    /**
     * 删除交换机设备信息
     */
    @PreAuthorize("@ss.hasPermi('system:switch:remove')")
    @Log(title = "交换机设备信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{switchIds}")
    public AjaxResult remove(@PathVariable String[] switchIds)
    {
        return toAjax(wsSwitchService.deleteWsSwitchBySwitchIds(switchIds));
    }
}
