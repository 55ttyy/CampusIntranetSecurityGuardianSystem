package com.ws.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ws.system.domain.MergedNetworkPacket;
import com.ws.system.domain.MergedSwitchStrategy;
import com.ws.system.domain.WsSwitch;
import com.ws.system.service.IMergedNetworkPacketService;
import com.ws.system.service.IMergedSwitchStrategyService;
import com.ws.system.service.IWsSwitchService;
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
import com.ws.system.domain.WsSwitchStrategy;
import com.ws.system.service.IWsSwitchStrategyService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;

/**
 * 网络交换策略配置Controller
 * 
 * @author ruoyi
 * @date 2025-08-08
 */
@RestController
@RequestMapping("/system/strategy")
public class WsSwitchStrategyController extends BaseController
{
    @Autowired
    private IWsSwitchStrategyService wsSwitchStrategyService;

    @Autowired
    private IMergedSwitchStrategyService mergedSwitchStrategyService;

    @Autowired
    private IMergedNetworkPacketService mergedNetworkPacketService;

    @Autowired
    private IWsSwitchService wsSwitchService;

    /**
     * 查询网络交换策略配置列表
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:list')")
    @GetMapping("/list")
    public TableDataInfo list(WsSwitchStrategy wsSwitchStrategy)
    {
        startPage();
        List<WsSwitchStrategy> list = wsSwitchStrategyService.selectWsSwitchStrategyList(wsSwitchStrategy);
        return getDataTable(list);
    }

    /**
     * 导出网络交换策略配置列表
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:export')")
    @Log(title = "网络交换策略配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WsSwitchStrategy wsSwitchStrategy)
    {
        List<WsSwitchStrategy> list = wsSwitchStrategyService.selectWsSwitchStrategyList(wsSwitchStrategy);
        ExcelUtil<WsSwitchStrategy> util = new ExcelUtil<WsSwitchStrategy>(WsSwitchStrategy.class);
        util.exportExcel(response, list, "网络交换策略配置数据");
    }

    /**
     * 获取网络交换策略配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:query')")
    @GetMapping(value = "/{strategyId}")
    public AjaxResult getInfo(@PathVariable("strategyId") Long strategyId)
    {
        return success(wsSwitchStrategyService.selectWsSwitchStrategyByStrategyId(strategyId));
    }

    /**
     * 新增网络交换策略配置
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:add')")
    @Log(title = "网络交换策略配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WsSwitchStrategy wsSwitchStrategy)
    {
        return toAjax(wsSwitchStrategyService.insertWsSwitchStrategy(wsSwitchStrategy));
    }

    /**
     * 修改网络交换策略配置
     * 增加功能在 策略模块修改的 如果能在融合日志模块找到对应日志
     * 那么也一并修改
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:edit')")
    @Log(title = "网络交换策略配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WsSwitchStrategy wsSwitchStrategy)
    {
        MergedSwitchStrategy mergedSwitchStrategy = new MergedSwitchStrategy();
        mergedSwitchStrategy.setStrategyId(wsSwitchStrategy.getStrategyId());
        // 查询数据库 查看是否更新或插入
        List<MergedSwitchStrategy> mergedSwitchStrategies = mergedSwitchStrategyService.selectMergedSwitchStrategyList(mergedSwitchStrategy);
        if(!mergedSwitchStrategies.isEmpty())
        {
            for (MergedSwitchStrategy mss : mergedSwitchStrategies)
            {
                System.out.println("mss = " + mss);
                MergedNetworkPacket mergedNetworkPacket = mergedNetworkPacketService.selectMergedNetworkPacketById(mss.getMergedId());
                if(mergedNetworkPacket!=null)
                {
                    // 修改策略状态，策略方法 ， 策略备注
                    mergedNetworkPacket.setProcessingStatus(wsSwitchStrategy.getStrategyStatus());
                    mergedNetworkPacket.setProcessingMethod(wsSwitchStrategy.getStrategy());
                    mergedNetworkPacket.setProcessingRemark(wsSwitchStrategy.getStrategyRemark());
                    mergedNetworkPacketService.updateMergedNetworkPacket(mergedNetworkPacket);
                    return toAjax(wsSwitchStrategyService.updateWsSwitchStrategy(wsSwitchStrategy));
                }
            }

        }
        return toAjax(wsSwitchStrategyService.updateWsSwitchStrategy(wsSwitchStrategy));
    }

    /**
     * 删除网络交换策略配置
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:remove')")
    @Log(title = "网络交换策略配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{strategyIds}")
    public AjaxResult remove(@PathVariable Long[] strategyIds)
    {
        System.out.println("strategyIds = " + strategyIds);
        return toAjax(wsSwitchStrategyService.deleteWsSwitchStrategyByStrategyIds(strategyIds));
    }
}
