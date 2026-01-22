package org.jeecg.modules.demo.shift.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.util.GenerateUtils;
import org.jeecg.modules.demo.shift.entity.Shift;
import org.jeecg.modules.demo.shift.mapper.ShiftMapper;
import org.jeecg.modules.demo.shift.service.IShiftService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.time.LocalDateTime;

/**
 * @Description: 班次信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
@Service
public class ShiftServiceImpl extends ServiceImpl<ShiftMapper, Shift> implements IShiftService {
    @Override
    public Result<String> insertShift(Shift shift) {
        //生成我们的班次编码
        String code = "";
        //循环标识
        boolean flag = true;
        //查询数据库判断班次编码是否存在，存在则重新生成，不存在则一直生成,
        while (flag) {
            code = GenerateUtils.generateCode("BC", LocalDateTime.now());
            //查询数据库判断班次是否存在，存在则重新生成编码，不存在则终止循环
            //一搬来说这里不是用循环查询，这里会用缓存进行替代
            Shift one = getOne(new LambdaQueryWrapper<Shift>().eq(Shift::getShiftCode, code));
            if (ObjectUtil.isEmpty(one)) {
                flag = false;
            }
        }
        //设置班次编码
        shift.setShiftCode(code);
        //执行插入语句
        save(shift);
        return Result.OK("添加成功");
    }

}
