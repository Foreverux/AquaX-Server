package liuyuyang.net.core.config;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.module.SimpleModule;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 全局 LocalDateTime 的 JSON 处理（Spring Boot 4 / Jackson 3，tools.jackson）：
 * <ul>
 *   <li>序列化：统一输出 {@code yyyy-MM-dd HH:mm:ss}；</li>
 *   <li>反序列化：仅支持日期字符串（{@code yyyy-MM-dd HH:mm:ss}、{@code yyyy-MM-dd}、
 *       ISO {@code yyyy-MM-dd'T'HH:mm:ss}），不再兼容数字（毫秒/秒）时间戳。</li>
 * </ul>
 */
@Configuration
public class JacksonConfig {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Bean
    public JsonMapperBuilderCustomizer localDateTimeCustomizer() {
        SimpleModule module = new SimpleModule("LocalDateTimeModule");
        module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer());
        module.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer());
        return builder -> builder.addModule(module);
    }

    /** 序列化：yyyy-MM-dd HH:mm:ss。 */
    private static final class LocalDateTimeSerializer extends ValueSerializer<LocalDateTime> {
        @Override
        public void serialize(LocalDateTime value, JsonGenerator gen, SerializationContext ctxt) {
            if (value == null) {
                gen.writeNull();
            } else {
                gen.writeString(value.format(DATE_TIME_FORMATTER));
            }
        }
    }

    /** 反序列化：仅支持日期字符串。 */
    private static final class LocalDateTimeDeserializer extends ValueDeserializer<LocalDateTime> {
        @Override
        public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) {
            if (p.currentToken() != tools.jackson.core.JsonToken.VALUE_STRING) {
                return ctxt.reportInputMismatch(LocalDateTime.class,
                        "仅支持 yyyy-MM-dd HH:mm:ss 格式的时间字符串，不支持数字时间戳");
            }
            String value = p.getText().trim();
            if (value.isEmpty()) {
                return null;
            }
            try {
                if (value.length() == 10) {
                    return LocalDate.parse(value, DATE_FORMATTER).atStartOfDay();
                }
                return LocalDateTime.parse(value.replace('T', ' '), DATE_TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                return ctxt.reportInputMismatch(LocalDateTime.class,
                        "无法解析的时间（期望 yyyy-MM-dd HH:mm:ss）: %s", value);
            }
        }
    }
}
