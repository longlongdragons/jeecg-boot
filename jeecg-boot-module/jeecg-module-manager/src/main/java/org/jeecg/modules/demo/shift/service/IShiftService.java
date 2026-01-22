package org.jeecg.modules.demo.shift.service;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.shift.entity.Shift;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 班次信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
public interface IShiftService extends IService<Shift> {
    /**
     * 新增方法
     * @param shift
     * @return
     */
    Result<String> insertShift(Shift shift);
}
