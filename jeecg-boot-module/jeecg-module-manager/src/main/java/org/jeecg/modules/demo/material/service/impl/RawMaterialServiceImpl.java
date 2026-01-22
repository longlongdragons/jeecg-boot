package org.jeecg.modules.demo.material.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.util.GenerateUtils;
import org.jeecg.modules.demo.material.entity.RawMaterial;
import org.jeecg.modules.demo.material.mapper.RawMaterialMapper;
import org.jeecg.modules.demo.material.service.IRawMaterialService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.time.LocalDateTime;

/**
 * @Description: 原料信息表
 * @Author: jeecg-boot
 * @Date: 2026-01-16
 * @Version: V1.0
 */
@Service
public class RawMaterialServiceImpl extends ServiceImpl<RawMaterialMapper, RawMaterial> implements IRawMaterialService {
    @Override
    public Result<String> insertMaterial(RawMaterial rawMaterial) {
        //生成我们的原料编码
        String code = "";
        //循环标识
        boolean flag = true;
        //查询数据库判断原料编码是否存在，存在则重新生成，不存在则一直生成,
        while (flag) {
            code = GenerateUtils.generateCode("YL", LocalDateTime.now());
            //查询数据库判断原料数据是否存在，存在则重新生成编码，不存在则终止循环
            //一搬来说这里不是用循环查询，这里会用缓存进行替代
            RawMaterial one = getOne(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getMaterialCode, code));
            if (ObjectUtil.isEmpty(one)) {
                flag = false;
            }
        }
        //设置原料编码
        rawMaterial.setMaterialCode(code);
        //执行插入语句
        save(rawMaterial);
        return Result.OK("添加成功");
    }
}