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
import com.ws.system.domain.MergedNetworkPacket;
import com.ws.system.service.IMergedNetworkPacketService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;

/**
 * 融合日志Controller
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
@RestController
@RequestMapping("/system/merged")
public class MergedNetworkPacketController extends BaseController
{
    @Autowired
    private IMergedNetworkPacketService mergedNetworkPacketService;

    /**
     * 查询融合日志列表
     */
    @PreAuthorize("@ss.hasPermi('system:merged:list')")
    @GetMapping("/list")
    public TableDataInfo list(MergedNetworkPacket mergedNetworkPacket)
    {
        startPage();
        List<MergedNetworkPacket> list = mergedNetworkPacketService.selectMergedNetworkPacketList(mergedNetworkPacket);
        return getDataTable(list);
    }

    /**
     * 导出融合日志列表
     */
    @PreAuthorize("@ss.hasPermi('system:merged:export')")
    @Log(title = "融合日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MergedNetworkPacket mergedNetworkPacket)
    {
        List<MergedNetworkPacket> list = mergedNetworkPacketService.selectMergedNetworkPacketList(mergedNetworkPacket);
        ExcelUtil<MergedNetworkPacket> util = new ExcelUtil<MergedNetworkPacket>(MergedNetworkPacket.class);
        util.exportExcel(response, list, "融合日志数据");
    }

    /**
     * 获取融合日志详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:merged:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mergedNetworkPacketService.selectMergedNetworkPacketById(id));
    }

    /**
     * 新增融合日志
     */
    @PreAuthorize("@ss.hasPermi('system:merged:add')")
    @Log(title = "融合日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MergedNetworkPacket mergedNetworkPacket)
    {
        return toAjax(mergedNetworkPacketService.insertMergedNetworkPacket(mergedNetworkPacket));
    }

    /**
     * 修改融合日志
     */
    @PreAuthorize("@ss.hasPermi('system:merged:edit')")
    @Log(title = "融合日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MergedNetworkPacket mergedNetworkPacket)
    {
        return toAjax(mergedNetworkPacketService.updateMergedNetworkPacket(mergedNetworkPacket));
    }

    /**
     * 删除融合日志
     */
    @PreAuthorize("@ss.hasPermi('system:merged:remove')")
    @Log(title = "融合日志", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mergedNetworkPacketService.deleteMergedNetworkPacketByIds(ids));
    }
}
