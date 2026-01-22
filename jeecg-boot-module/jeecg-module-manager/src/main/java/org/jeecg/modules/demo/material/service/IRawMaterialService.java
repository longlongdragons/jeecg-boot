package org.jeecg.modules.demo.material.service;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.material.entity.RawMaterial;
import com.baomidou.mybatisplus.extension.service.IService;
/**
 @Description: 原料信息表
 @Author: jeecg-boot
 @Date:   2026-01-16
 @Version: V1.0*/
public interface IRawMaterialService extends IService<RawMaterial> {
    //新增方法
    Result<String> insertMaterial(RawMaterial rawMaterial);
}