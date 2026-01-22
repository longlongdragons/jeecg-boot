package org.jeecg.modules.demo.charts.controller;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.charts.service.ChartsService;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import org.jeecg.modules.demo.material.entity.RawMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 可视化图表接口层
 */
@RestController
@RequestMapping("/charts")
public class ChartsController {
    @Autowired
    private ChartsService chartsService;

    /**
     * 获取高炉列表下拉选
     *
     * @return
     */
    @GetMapping("/blastFurnace/list")
    public Result<List<BlastFurnace>> getFurnaceList() {
        return chartsService.getBlastFurnaceList();
    }
    /**
     * 获取原料列表下拉选
     *
     * @return
     */
    @GetMapping("/rawMaterial/list")
    public Result<List<RawMaterial>> getRawMaterialList() {
        return chartsService.getRawMaterialList();
    }
}