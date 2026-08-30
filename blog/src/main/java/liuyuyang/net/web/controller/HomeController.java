package liuyuyang.net.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import jakarta.annotation.Resource;

@Tag(name = "首页")
@RestController
@RequestMapping("/")
public class HomeController {
    @Resource
    private BuildProperties buildProperties;

    @GetMapping
    public String Home() {
        // 构建信息：由 spring-boot-maven-plugin 的 build-info 目标在打包时写入
        String buildName = "unknown";
        String buildTime = "unknown";
        String buildVersion = "unknown";
        if (buildProperties != null) {
            buildName = buildProperties.getName();
            buildTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    .withZone(ZoneId.systemDefault())
                    .format(Objects.requireNonNull(buildProperties.getTime()));
            buildVersion = buildProperties.getVersion();
        }
        // 当前服务器时间（精确到毫秒，含时区偏移）
        String serverTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
        return """
        <h1>Hello AquaX</h1>
        <h4>Build Name: %s</h4>
        <h4>Build Version: %s</h4>
        <h4>Build Time: %s</h4>
        <h4>Server Time: %s</h4>
        """.formatted(buildName, buildVersion, buildTime, serverTime);
    }
}
