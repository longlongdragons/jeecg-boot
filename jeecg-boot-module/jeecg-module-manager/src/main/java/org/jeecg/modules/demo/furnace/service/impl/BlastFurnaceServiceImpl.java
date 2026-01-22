package org.jeecg.modules.demo.furnace.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.util.GenerateUtils;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import org.jeecg.modules.demo.furnace.mapper.BlastFurnaceMapper;
import org.jeecg.modules.demo.furnace.service.IBlastFurnaceService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

/**
 * @Description: 高炉信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-16
 * @Version: V1.0
 */
@Service
public class BlastFurnaceServiceImpl extends ServiceImpl<BlastFurnaceMapper, BlastFurnace> implements IBlastFurnaceService {

    @Override
    public Result<String> insertFurnace(BlastFurnace blastFurnace) {
        // 1. 生成唯一高炉编号 furnace_no
        String furnaceNo = "";
        boolean flag = true;
        while (flag) {
            // 编码规则：前缀「GL」（高炉）+ 时间戳编码
            furnaceNo = GenerateUtils.generateCode("GL", LocalDateTime.now());
            // 查询数据库判断编号是否重复
            BlastFurnace one = getOne(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getFurnaceNo, furnaceNo));
            if (ObjectUtil.isEmpty(one)) {
                flag = false;
            }
        }
        blastFurnace.setFurnaceNo(furnaceNo);

        // 2. 生成主键ID（UUID 适配表结构 varchar(36)）
        blastFurnace.setId(UUID.randomUUID().toString());

        // 3. 设置时间字段（创建/更新时间）
        Date now = new Date();
        blastFurnace.setCreateTime(now);
        blastFurnace.setUpdateTime(now);

        // （可选）设置创建人/更新人（需结合权限框架，如Spring Security获取当前用户）
        // String currentUser = SecurityUtils.getUsername();
        // blastFurnace.setCreateBy(currentUser);
        // blastFurnace.setUpdateBy(currentUser);

        // 4. 执行插入保存
        save(blastFurnace);

        return Result.OK("高炉信息添加成功");
    }
}