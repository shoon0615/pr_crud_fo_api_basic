/**
 * packageName  : com.side_project.pr_crud_fo_api.util
 * fileName     : RestClientUtil
 * author       : SangHoon
 * date         : 2025-01-10
 * description  : API 호출 util(restClient)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-10          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.util;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public final class RestClientUtil {

    private final RestClient restClient;

    /**
     * API 호출(GET) - 인자 X
     * @method       : get
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public Map<String, Object> get(String url) {
        return this.exchange(HttpMethod.GET, url, null);
    }

    /**
     * API 호출(GET) - 인자 O
     * @method       : getList
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public <V> Map<String, Object> get(String url, V requestDto) {
        Map<String, Object> requestMap = ObjectMapperUtils.typeConvert(requestDto, new TypeReference<>() {});

        UriComponentsBuilder uriBuilder = UriComponentsBuilder.fromHttpUrl(url);
        if(requestMap != null) {
            for (Map.Entry<String, ?> entry : requestMap.entrySet()) {
                uriBuilder.queryParam(entry.getKey(), entry.getValue());
            }
        }
        UriComponents builder = uriBuilder.build().encode(StandardCharsets.UTF_8);

        return this.exchange(HttpMethod.GET, builder.toUriString(), requestMap);
    }

    /**
     * API 호출(POST)
     * @method       : post
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public <V> Map<String, Object> post(String url, V requestDto) {
        return this.exchange(HttpMethod.POST, url, requestDto);
    }

    /**
     * API 호출(PUT)
     * @method       : put
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public <V> Map<String, Object> put(String url, V requestDto) {
        return this.exchange(HttpMethod.PUT, url, requestDto);
    }

    /**
     * API 호출(PATCH)
     * @method       : patch
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public <V> Map<String, Object> patch(String url, V requestDto) {
        return this.exchange(HttpMethod.PATCH, url, requestDto);
    }

    /**
     * API 호출(DELETE)
     * @method       : delete
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
    public <V> Map<String, Object> delete(String url) {
        return this.exchange(HttpMethod.DELETE, url, null);
    }

    /**
     * API 호출(Custom)
     * @method       : exchange
     * @author       : SangHoon
     * @date         : 2025-01-10 PM 12:38
     */
//    public <V> ApiResponse exchange(HttpMethod method, String url, V requestDto) {
    public <V> Map<String, Object> exchange(HttpMethod method, String url, V requestDto) {
        return restClient.method(method)
                .uri(url)
                .body(requestDto == null ? new HashMap<>() : requestDto)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

}