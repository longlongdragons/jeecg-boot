package org.jeecg.common.util;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
public class GenerateUtils {
    // ========== 核心：提前定义好0-9、a-z的字符池 ==========
// 直接通过字符串定义字符集，再转为字符数组，直观且易维护
    private static final char[] CHAR_POOL = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final Random RANDOM = new Random();
    // 定义日期时间格式化器：yyyyMMddHHmmss（自动补0，无需手动判断）
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    /**
     * 生成单个随机字符（0-9或a-z
     *
     * @return 随机字符
     */
    public static String generateRandomChar() {
        // 生成0-35的随机索引（CHAR_POOL长度为36，索引范围0~35）
        int randomIndex = RANDOM.nextInt(CHAR_POOL.length);
        // 从提前定义的字符池中取对应索引的字符
        return String.valueOf(CHAR_POOL[randomIndex]);
    }

    /**
     * 生成编码的方法 - 简易版的
     * prefix 是我们的编码的一个前缀
     */
    public static String generateCode(String prefix, LocalDateTime now) {
        //根据当前的年月日时分秒再加上一个随机的1位数字
        //示例数据
        //prefix + 20260116095159 + 随机的一位数字或者英文
        //获取当前年份
        int year = now.getYear();
        //如果小于10的话，则返回的是01，02，03等等，大于10返回原本的值
        //获取月份
        String monthValue = now.getMonthValue() < 10 ? "0" + now.getMonthValue() : String.valueOf(now.getMonthValue());
        //获取日
        String dayOfMonth = now.getDayOfMonth() < 10 ? "0" + now.getDayOfMonth() : String.valueOf(now.getDayOfMonth());
        //获取小时
        String hour = now.getHour() < 10 ? "0" + now.getHour() : String.valueOf(now.getHour());
        //获取分钟
        String minute = now.getMinute() < 10 ? "0" + now.getMinute() : String.valueOf(now.getMinute());
        //获取秒
        String second = now.getSecond() < 10 ? "0" + now.getSecond() : String.valueOf(now.getSecond());
        //随机生成一个数字
        String rand = generateRandomChar();
        //拼接我们的编码值返回
        return prefix + year + monthValue + dayOfMonth + hour + minute + second + rand;
    }

    /**
     * 生成编码的方法 - 进阶版的
     * prefix 是我们的编码的一个前缀
     */
    public static String generateCodePlus(String prefix, LocalDateTime now) {
        //根据当前的年月日时分秒再加上一个随机的1位数字
        //示例数据
        //prefix + 20260116095159 + 随机的一位数字或者英文
        //yyyymmddHHMMSS
        //随机生成一个数字
        String rand = generateRandomChar();
        //格式化我们的日期返回类
        String format = now.format(DATE_TIME_FORMATTER);
        return prefix + format + rand;
    }

}