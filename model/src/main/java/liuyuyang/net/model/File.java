package liuyuyang.net.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class File {
    @Schema(description = "文件名称", example = "123.txt")
    private String name;
    @Schema(description = "文件大小", example = "17240424901572397")
    private Long size;
    @Schema(description = "文件类型", example = "image/png")
    private String type;
    @Schema(description = "文件地址", example = "http://xxx.com/1.jpg")
    private String url;
    @Schema(description = "文件上传时间", example = "2024-08-13 12:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
