package org.jeecg.modules.demo.furnace.service;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 高炉信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-16
 * @Version: V1.0
 */
public interface IBlastFurnaceService extends IService<BlastFurnace> {
    //新增方法
    Result<String> insertFurnace(BlastFurnace blastFurnace);
}
