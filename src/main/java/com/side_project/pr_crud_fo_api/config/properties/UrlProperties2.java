/**
 * packageName  : com.side_project.pr_crud_fo_api.config.properties
 * fileName     : UrlProperties
 * author       : SangHoon
 * date         : 2025-01-11
 * description  : yml 데이터 수신(class)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-11          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.properties;

import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

//@PropertySource(value = "classpath:application-url.yml", factory = PropertySourceFactory.class)
@ConfigurationProperties("url")
@RequiredArgsConstructor
@ToString
public class UrlProperties2 {

//    private final String apiUrl;

    private final Bo bo;
    private final Fo fo;

    @RequiredArgsConstructor
    @ToString
    public static class Bo {
        private final String apiUrl;
    }

    @RequiredArgsConstructor
    @ToString
    public static class Fo {
        private final String apiUrl;
        private final String uiUrl;
    }

}
