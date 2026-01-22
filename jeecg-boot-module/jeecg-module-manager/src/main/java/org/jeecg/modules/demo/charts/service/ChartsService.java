package org.jeecg.modules.demo.charts.service;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import org.jeecg.modules.demo.material.entity.RawMaterial;

import java.util.List;

public interface ChartsService {
    /**
     * 获取高炉列表
     *
     * @return
     */
    Result<List<BlastFurnace>> getBlastFurnaceList();

    /**
     * 获取原料列表
     *
     * @return
     */
    Result<List<RawMaterial>> getRawMaterialList();
}