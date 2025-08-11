package com.ws.web.controller;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.lang.Snowflake;
import com.ws.common.constant.HttpStatus;
import com.ws.common.core.domain.model.LoginUser;
import com.ws.common.utils.SecurityUtils;
import com.ws.system.domain.MergedSwitchStrategy;
import com.ws.system.domain.WsSwitchStrategy;
import com.ws.system.service.IMergedSwitchStrategyService;
import com.ws.system.service.IWsSwitchStrategyService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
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

    @Autowired
    private IWsSwitchStrategyService wsSwitchStrategyService;

    @Autowired
    private IMergedSwitchStrategyService mergedSwitchStrategyService;

    private Snowflake snowflake = new Snowflake(0,1);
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
     * 处置融合日志
     */
    @PreAuthorize("@ss.hasAnyPermi('system:merged:edit')")
    @Log(title = "融合日志", businessType = BusinessType.UPDATE)
    @PostMapping("/processingMerged")
    public AjaxResult processingMerged(@RequestBody MergedNetworkPacket mergedNetworkPacket)
    {
        // 检查：接收到的数据是否合理
        System.out.println("mergedNetworkPacket = " + mergedNetworkPacket);
        if(mergedNetworkPacket==null || mergedNetworkPacket.getEquipmentNumber()==null || mergedNetworkPacket.getProcessingMethod()==null || mergedNetworkPacket.getProtocol()==null)
        {
            return AjaxResult.error(HttpStatus.BAD_REQUEST,"请求参数错误");
        }
        // 获取处理 人员姓名 ，处理时间，处理状态
        LoginUser loginUser = SecurityUtils.getLoginUser();
        mergedNetworkPacket.setProcessingPersonnelName(loginUser.getUser().getUserName());
        mergedNetworkPacket.setProcessingTime(new Date());
        mergedNetworkPacket.setProcessingStatus(2L);

        // 数据库 操作
        UpdateAndInsertProcess(mergedNetworkPacket);
        return AjaxResult.success("修改成功");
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
//    @Transactional(rollbackFor = Exception.class)
    public void UpdateAndInsertProcess(MergedNetworkPacket mergedNetworkPacket)
    {
        mergedNetworkPacketService.updateMergedNetworkPacket(mergedNetworkPacket);


        // 获取对应 SwitchNumber 交换机 上所有 交换机策略 进行全量更新

        List<WsSwitchStrategy> wsSwitchStrategies = wsSwitchStrategyService.selectWsSwitchStrategyBySwitchNumberList(mergedNetworkPacket.getEquipmentNumber());
        // 判断是否应该插入或更新
        WsSwitchStrategy Strategy = new WsSwitchStrategy();
        Strategy.setStrategyId(snowflake.nextId());
        Strategy.setSwitchNumber(mergedNetworkPacket.getEquipmentNumber());
        Strategy.setStrategyRanking((long) wsSwitchStrategies.size());
        Strategy.setStrategy(mergedNetworkPacket.getProcessingMethod());
        Strategy.setCreateBy(mergedNetworkPacket.getProcessingPersonnelName());
        Strategy.setCreateTime(mergedNetworkPacket.getProcessingTime());
        Strategy.setStrategyRemark(mergedNetworkPacket.getProcessingRemark());
        Strategy.setStrategyStatus(1L);
        Strategy.setSrcIp(mergedNetworkPacket.getSrcIp());
        Strategy.setSrcPort(mergedNetworkPacket.getSrcPort());
        Strategy.setDstIp(mergedNetworkPacket.getDstIp());
        Strategy.setDstPort(mergedNetworkPacket.getDstPort());
        Strategy.setProtocol(mergedNetworkPacket.getProtocol());


        // 先根据 MergedId  查询对应 strategyId
        MergedSwitchStrategy mss = new MergedSwitchStrategy();
        mss.setMergedId(mergedNetworkPacket.getId());
        List<MergedSwitchStrategy> mergedSwitchStrategies = mergedSwitchStrategyService.selectMergedSwitchStrategyList(mss);
        if(mergedSwitchStrategies!=null && !mergedSwitchStrategies.isEmpty())
        {
            // 走更新
            for (MergedSwitchStrategy mergedSwitchStrategy : mergedSwitchStrategies)
            {
                if(mergedSwitchStrategy.getStrategyId() != null && mergedSwitchStrategy.getStrategyId()>100)
                {
                    Strategy.setStrategyId(mergedSwitchStrategy.getStrategyId());
                    wsSwitchStrategyService.updateWsSwitchStrategy(Strategy);
                    return;
                }
            }
        }
        // 走插入 同时向 MergedSwitchStrategy表 插入对应数据
        wsSwitchStrategyService.insertWsSwitchStrategy(Strategy);
        MergedSwitchStrategy mergedSwitchStrategy = new MergedSwitchStrategy();
        mergedSwitchStrategy.setMergedId(mergedNetworkPacket.getId());
        mergedSwitchStrategy.setStrategyId(Strategy.getStrategyId());
        mergedSwitchStrategyService.insertMergedSwitchStrategy(mergedSwitchStrategy);



//        // 判断是否应该插入或更新 以5元组确定一个策略 1 原策略表没有该策略 2 原策略表有该策略 但是其他属性不同
//        int temp = 1;
//        for(WsSwitchStrategy wsSwitchStrategy:wsSwitchStrategies)
//        {
//            if(Objects.equals(Strategy.getDstIp(), wsSwitchStrategy.getDstIp()) && Objects.equals(Strategy.getDstPort(), wsSwitchStrategy.getDstPort())
//            && Objects.equals(Strategy.getProtocol(), wsSwitchStrategy.getProtocol()) && Objects.equals(Strategy.getSrcIp(), wsSwitchStrategy.getSrcIp()) && Objects.equals(Strategy.getSrcPort(), wsSwitchStrategy.getSrcPort()))
//            {
//
//                temp = 2;
//                Strategy.setStrategyId(wsSwitchStrategy.getStrategyId());
//
//            }
//        }
//        switch(temp)
//        {
//            case 1:
//                break;
//            case 2:
//                wsSwitchStrategyService.updateWsSwitchStrategy(Strategy);
//                break;
//            default:
//                break;
//        }

    }
}
