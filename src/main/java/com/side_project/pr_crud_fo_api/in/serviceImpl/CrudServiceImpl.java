/**
 * packageName  : com.side_project.pr_crud_fo_api.in.serviceImpl
 * fileName     : CrudServiceImpl
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 ServiceImpl(구현체)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.in.serviceImpl;

import com.side_project.pr_crud_fo_api.config.properties.UrlProperties;
import com.side_project.pr_crud_fo_api.in.service.CrudService;
import com.side_project.pr_crud_fo_api.util.RestClientUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service("crudService")
@RequiredArgsConstructor
//@Primary
public class CrudServiceImpl implements CrudService {

    private final RestClientUtil restClient;
    private final UrlProperties urlProperties;
    private final String apiUri = "api/v1/crud";

    // UrlProperties 가 @Value 역할 수행(@ConfigurationProperties)
    /*@Value("${url.bo.api-url}")
    private String apiUrl;*/

    @Override
    public ResponseEntity findByCrud(final Long id) {
        Map<String, Object> result = restClient.get(getUrl(id));
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity findAllCrud(final Map<String, Object> request) {
        Map<String, Object> result = restClient.get(getUrl(), request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity insertCrud(final Map<String, Object> request) {
        Map<String, Object> result = restClient.post(getUrl(), request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity updateCrud(final Long id, final Map<String, Object> request) {
        Map<String, Object> result = restClient.put(getUrl(id), request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity deleteCrud(final Long id) {
        Map<String, Object> result = restClient.delete(getUrl(id));
        return ResponseEntity.ok(result);
    }

    // (임시)
    private String getUrl() {
        return String.join("/", urlProperties.bo().apiUrl(), apiUri);
    }

    private String getUrl(Long id) {
        return String.join("/", urlProperties.bo().apiUrl(), apiUri, String.valueOf(id));
    }

}
