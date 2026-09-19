package liuyuyang.net.vo.file;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "文件树中的文件节点")
public class FileTreeFileVO {
    @Schema(description = "节点类型：file")
    private String type;

    @Schema(description = "对象 key（存储路径）")
    private String path;

    @Schema(description = "域名根路径前缀")
    private String basePath;

    @Schema(description = "文件大小（字节）")
    private Long size;

    @Schema(description = "文件名")
    private String name;

    @Schema(description = "父级目录 key")
    private String dir;

    @Schema(description = "扩展名（小写）")
    private String ext;

    @Schema(description = "上传时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime date;

    @Schema(description = "公开访问 URL")
    private String url;
}
