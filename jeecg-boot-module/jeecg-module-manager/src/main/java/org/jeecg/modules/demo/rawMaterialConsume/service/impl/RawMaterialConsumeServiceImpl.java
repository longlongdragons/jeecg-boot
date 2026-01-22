package org.jeecg.modules.demo.rawMaterialConsume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.shiro.lang.util.StringUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
// 替换为你实际的BlastFurnace Service接口包路径
import org.jeecg.modules.demo.furnace.service.IBlastFurnaceService;
import org.jeecg.modules.demo.material.entity.RawMaterial;
// 替换为你实际的RawMaterial Service接口包路径
import org.jeecg.modules.demo.material.service.IRawMaterialService;
import org.jeecg.modules.demo.rawMaterialConsume.entity.RawMaterialConsume;
import org.jeecg.modules.demo.rawMaterialConsume.mapper.RawMaterialConsumeMapper;
import org.jeecg.modules.demo.rawMaterialConsume.service.IRawMaterialConsumeService;
import org.jeecg.modules.demo.shift.entity.Shift;
// 替换为你实际的Shift Service接口包路径
import org.jeecg.modules.demo.shift.service.IShiftService;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: 原料消耗数据表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
@Service
public class RawMaterialConsumeServiceImpl extends ServiceImpl<RawMaterialConsumeMapper, RawMaterialConsume> implements IRawMaterialConsumeService {

    // 1. 注入依赖的Service（核心修复点1）
    @Autowired
    private IBlastFurnaceService blastFurnaceService; // 高炉Service

    @Autowired
    private IRawMaterialService rawMaterialService; // 原料Service

    @Autowired
    private IShiftService shiftService; // 班次Service

    // 2. 正确定义SLF4J日志对象（核心修复点2）
    private static final Logger log = LoggerFactory.getLogger(RawMaterialConsumeServiceImpl.class);

    @Override
    public Result<String> saveData(RawMaterialConsume rawMaterialConsume) {
        //数据格式校验
        //判断高炉号是否为空，不为空则查询数据
        if (!StringUtils.hasLength(rawMaterialConsume.getFurnaceNo())) {
            return Result.error("高炉号为空");
        }
        //查询数据库判断高炉号是否存在,且未被删除
        BlastFurnace blastFurnace = blastFurnaceService.getOne(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getFurnaceNo, rawMaterialConsume.getFurnaceNo()).eq(BlastFurnace::getDelFlag, 0));
        if (ObjectUtils.isEmpty(blastFurnace)) {
            return Result.error("未查询到相关高炉数据");
        }
        //判断原料编码是否存在
        if (!StringUtils.hasLength(rawMaterialConsume.getMaterialCode())) {
            return Result.error("原料编码为空");
        }
        //查询数据库判断原料编码是否存在,且未被删除
        RawMaterial rawMaterial = rawMaterialService.getOne(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getMaterialCode, rawMaterialConsume.getMaterialCode()).eq(RawMaterial::getDelFlag, 0));
        if (ObjectUtils.isEmpty(rawMaterial)) {
            return Result.error("未查询到相关原料数据");
        }
        //判断班次编码是否存在
        if (!StringUtils.hasLength(rawMaterialConsume.getShiftCode())) {
            return Result.error("班次编码为空");
        }
        //查询数据库判断班次编码是否存在,且未被删除
        Shift shift = shiftService.getOne(new LambdaQueryWrapper<Shift>().eq(Shift::getShiftCode, rawMaterialConsume.getShiftCode()).eq(Shift::getDelFlag, 0));
        if (ObjectUtils.isEmpty(shift)) {
            return Result.error("未查询到相关班次数据");
        }
        //判断消耗数量是否为负或者为空
        if (rawMaterialConsume.getConsumeQuantity() == null) {
            return Result.error("消耗数量为空");
        }
        //BigDecimal判断大小如果等于返回的是0，如果大于返回的是1，如果小于返回的是-1,compareTo是比较的方法
        if (rawMaterialConsume.getConsumeQuantity().compareTo(BigDecimal.ZERO) < 0) {
            return Result.error("消耗数量为负数");
        }
        //判断损耗率不为负数且大于0小于等于100
        if (rawMaterialConsume.getLossRate() == null) {
            return Result.error("损耗率为空");
        }
        //判断损耗率不为负数
        if (rawMaterialConsume.getLossRate().compareTo(BigDecimal.ZERO) < 0) {
            return Result.error("损耗率为负数");
        }
        //判断是否小于等于100
        if (rawMaterialConsume.getLossRate().compareTo(BigDecimal.valueOf(100)) > 0) {
            return Result.error("损耗率大于100");
        }
        //插入数据库
        save(rawMaterialConsume);
        return Result.OK("添加成功");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @Override
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
        Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
        for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
            // 获取上传文件对象
            MultipartFile file = entity.getValue();
            ImportParams params = new ImportParams();
            params.setTitleRows(2);
            params.setHeadRows(1);
            params.setNeedSave(true);
            try {
                List<RawMaterialConsume> list = ExcelImportUtil.importExcel(file.getInputStream(), RawMaterialConsume.class, params);
                //成功条数
                int success = 0;
                //失败条数
                int error = 0;
                //返回信息
                List<String> resultMsg = new ArrayList<>();
                // 代码逻辑说明: 批量插入数据
                long start = System.currentTimeMillis();
                for (int i = 0; i < list.size(); i++) {
                    //判断是否插入成功
                    Result<String> result = saveData(list.get(i));
                    if (result.getCode() == 200) {
                        success += 1;
                        resultMsg.add("第" + (i + 1) + "条数据" + result.getMessage());
                    } else {
                        error += 1;
                        resultMsg.add("第" + (i + 1) + "条添加失败！失败原因：" + result.getMessage());
                    }
                }
                //400条 saveBatch消耗时间1592毫秒  循环插入消耗时间1947毫秒
                //1200条  saveBatch消耗时间3687毫秒 循环插入消耗时间5212毫秒
                log.info("消耗时间{}毫秒", (System.currentTimeMillis() - start)); // 修复日志调用方式
                //添加消耗数据统计
                resultMsg.add("数据行数：" + list.size() + "成功条数：" + success + "，失败条数：" + error);
                //拼接返回数据
                String msg = String.join("<br/>", resultMsg);
                Map<String, Object> result = new HashMap<>();
                result.put("msg", msg);
                result.put("fileUrl", "");
                result.put("fileName", "导入详情");
                return new Result<>(201, "导入详情", result);
            } catch (Exception e) {
                // 代码逻辑说明: 导入数据重复增加提示
                String msg = e.getMessage();
                log.error("Excel导入失败", e); // 优化日志打印，包含异常堆栈
                if (msg != null && msg.indexOf("Duplicate entry") >= 0) {
                    return Result.error("文件导入失败:有重复数据！");
                } else {
                    return Result.error("文件导入失败:" + e.getMessage());
                }
            } finally {
                try {
                    file.getInputStream().close();
                } catch (IOException e) {
                    log.error("关闭文件流失败", e); // 增加异常日志
                }
            }
        }
        return Result.error("文件导入失败！");
    }
}