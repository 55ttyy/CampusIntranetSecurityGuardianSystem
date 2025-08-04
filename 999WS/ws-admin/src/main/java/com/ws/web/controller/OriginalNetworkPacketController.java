package com.ws.web.controller;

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
import com.ws.system.domain.OriginalNetworkPacket;
import com.ws.system.service.IOriginalNetworkPacketService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;

/**
 * 原始网络数据包Controller
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
@RestController
@RequestMapping("/system/packet")
public class OriginalNetworkPacketController extends BaseController
{
    @Autowired
    private IOriginalNetworkPacketService originalNetworkPacketService;

    /**
     * 查询原始网络数据包列表
     */
    @PreAuthorize("@ss.hasPermi('system:packet:list')")
    @GetMapping("/list")
    public TableDataInfo list(OriginalNetworkPacket originalNetworkPacket)
    {
        startPage();
        System.out.println("originalNetworkPacket = " + originalNetworkPacket);
        List<OriginalNetworkPacket> list = originalNetworkPacketService.selectOriginalNetworkPacketList(originalNetworkPacket);
        return getDataTable(list);
    }

    /**
     * 导出原始网络数据包列表
     */
    @PreAuthorize("@ss.hasPermi('system:packet:export')")
    @Log(title = "原始网络数据包", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OriginalNetworkPacket originalNetworkPacket)
    {
        List<OriginalNetworkPacket> list = originalNetworkPacketService.selectOriginalNetworkPacketList(originalNetworkPacket);
        ExcelUtil<OriginalNetworkPacket> util = new ExcelUtil<OriginalNetworkPacket>(OriginalNetworkPacket.class);
        util.exportExcel(response, list, "原始网络数据包数据");
    }

    /**
     * 获取原始网络数据包详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:packet:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(originalNetworkPacketService.selectOriginalNetworkPacketById(id));
    }

    /**
     * 新增原始网络数据包
     */
    @PreAuthorize("@ss.hasPermi('system:packet:add')")
    @Log(title = "原始网络数据包", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OriginalNetworkPacket originalNetworkPacket)
    {
        return toAjax(originalNetworkPacketService.insertOriginalNetworkPacket(originalNetworkPacket));
    }

    /**
     * 修改原始网络数据包
     */
    @PreAuthorize("@ss.hasPermi('system:packet:edit')")
    @Log(title = "原始网络数据包", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OriginalNetworkPacket originalNetworkPacket)
    {
        return toAjax(originalNetworkPacketService.updateOriginalNetworkPacket(originalNetworkPacket));
    }

    /**
     * 删除原始网络数据包
     */
    @PreAuthorize("@ss.hasPermi('system:packet:remove')")
    @Log(title = "原始网络数据包", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(originalNetworkPacketService.deleteOriginalNetworkPacketByIds(ids));
    }
}
