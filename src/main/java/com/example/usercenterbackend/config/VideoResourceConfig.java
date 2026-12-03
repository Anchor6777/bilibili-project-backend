package com.example.usercenterbackend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.concurrent.TimeUnit;

/**
 * 将视频url和封面url转发到本地磁盘目录，用于本地开发环境
 */
@Configuration
public class VideoResourceConfig implements WebMvcConfigurer {

    // 静态资源本地路径
    private final String VIDEO_DIR;
    private final String COVER_DIR;

    public VideoResourceConfig(
            @Value("${bili.media.video-dir:file:/D:/web-projects/bilibili-project/video-records/videos}") String videoDir,
            @Value("${bili.media.cover-dir:file:/D:/web-projects/bilibili-project/video-records/covers}") String coverDir) {
        this.VIDEO_DIR = videoDir;
        this.COVER_DIR = coverDir;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // /videos/xxx.mp4  ->  D:\web-projects\bilibili-project\video-records\videos\xxx.mp4
        registry.addResourceHandler("/videos/**")
                .addResourceLocations(VIDEO_DIR)
                .setCacheControl(CacheControl.maxAge(7, TimeUnit.DAYS));

        // /covers/xxx.webp ->  D:\web-projects\bilibili-project\video-records\covers\xxx.webp
        registry.addResourceHandler("/covers/**")
                .addResourceLocations(COVER_DIR)
                .setCacheControl(CacheControl.maxAge(30, TimeUnit.DAYS));
    }
}
