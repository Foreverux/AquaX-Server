package liuyuyang.net.core.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 时间工具：系统时间字段统一为 {@link LocalDateTime} 后，负责把前端筛选等入参
 * （yyyy-MM-dd / yyyy-MM-dd HH:mm:ss / ISO yyyy-MM-dd'T'HH:mm:ss）解析为 LocalDateTime。
 */
public final class TimeUtils {
    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private TimeUtils() {
    }

    /**
     * 解析日期字符串：
     * <ul>
     *   <li>yyyy-MM-dd：解析为当天 00:00:00</li>
     *   <li>yyyy-MM-dd HH:mm:ss 或 ISO yyyy-MM-dd'T'HH:mm:ss：按字面解析</li>
     * </ul>
     */
    public static LocalDateTime parseDateTime(String value) {
        if (value == null) {
            return null;
        }
        String text = value.trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            if (text.length() == 10) {
                return LocalDate.parse(text, DATE_FORMATTER).atStartOfDay();
            }
            return LocalDateTime.parse(text.replace('T', ' '), DATE_TIME_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("无法解析的时间参数（期望 yyyy-MM-dd HH:mm:ss）: " + value, e);
        }
    }
}
