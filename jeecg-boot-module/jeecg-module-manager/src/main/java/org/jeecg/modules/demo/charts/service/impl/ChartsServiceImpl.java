package org.jeecg.modules.demo.charts.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.charts.service.ChartsService;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import org.jeecg.modules.demo.furnace.service.IBlastFurnaceService;
import org.jeecg.modules.demo.material.entity.RawMaterial;
import org.jeecg.modules.demo.material.service.IRawMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChartsServiceImpl implements ChartsService {
    /**
     * 注入高炉业务层
     */
    @Autowired
    private IBlastFurnaceService blastFurnaceService;
    /**
     * 注入原料业务层
     */
    @Autowired
    private IRawMaterialService rawMaterialService;

    @Override
    public Result<List<BlastFurnace>> getBlastFurnaceList() {
        //查询所有未被逻辑删除的高炉
        List<BlastFurnace> list = blastFurnaceService.list(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getDelFlag, 0));
        return Result.OK(list);
    }

    @Override
    public Result<List<RawMaterial>> getRawMaterialList() {
        List<RawMaterial> list = rawMaterialService.list(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getDelFlag, 0));
        return Result.OK(list);
    }
}