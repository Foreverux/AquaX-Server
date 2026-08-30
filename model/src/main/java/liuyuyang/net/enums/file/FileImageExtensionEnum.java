package liuyuyang.net.enums.file;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 文件管理模块允许上传的图片扩展名及对应 MIME。
 */
@Getter
@AllArgsConstructor
public enum FileImageExtensionEnum {
    JPG("jpg", "image/jpeg"),
    JPEG("jpeg", "image/jpeg"),
    PNG("png", "image/png"),
    ICO("ico", "image/x-icon"),
    WEBP("webp", "image/webp");

    private final String extension;
    private final String mimeType;

    public static Set<String> allowedMimeTypes() {
        return Arrays.stream(values()).map(FileImageExtensionEnum::getMimeType).collect(Collectors.toUnmodifiableSet());
    }

    public static Set<String> allowedExtensions() {
        return Arrays.stream(values()).map(FileImageExtensionEnum::getExtension).collect(Collectors.toUnmodifiableSet());
    }
}
