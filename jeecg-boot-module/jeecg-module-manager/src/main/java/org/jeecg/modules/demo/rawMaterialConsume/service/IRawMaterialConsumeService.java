package org.jeecg.modules.demo.rawMaterialConsume.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.rawMaterialConsume.entity.RawMaterialConsume;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 原料消耗数据表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
public interface IRawMaterialConsumeService extends IService<RawMaterialConsume> {

    /**
     * 新增数据
     * 保存原料数据消耗
     * @param rawMaterialConsume
     * @return
     */
    Result<String> saveData(RawMaterialConsume rawMaterialConsume);
    /**
     * 导入方法
     *
     * @param request
     * @param response
     * @return
     */
    Result<?> importExcel(HttpServletRequest request, HttpServletResponse response);

}