/**
 * packageName  : com.side_project.pr_crud_fo_api.in.serviceImpl.sample
 * fileName     : HttpInterfaceServiceImpl
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : 메뉴1 > 메뉴2 ServiceImpl(구현체)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.in.serviceImpl.httpInterface;

import com.side_project.pr_crud_fo_api.in.service.CrudService;
import com.side_project.pr_crud_fo_api.in.service.httpInterface.HttpInterfaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service("httpInterfaceService")
@RequiredArgsConstructor
public class HttpInterfaceServiceImpl implements CrudService {

    private final HttpInterfaceService httpClient;

    @Override
    public ResponseEntity findByCrud(final Long id) {
        Map<String, Object> result = httpClient.get(id);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity findAllCrud(final Map<String, Object> request) {
        List<Map<String, Object>> result = httpClient.getList(request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity insertCrud(final Map<String, Object> request) {
        Map<String, Object> result = httpClient.post(request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity updateCrud(final Long id, final Map<String, Object> request) {
        Map<String, Object> result = httpClient.put(id, request);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity deleteCrud(final Long id) {
        Map<String, Object> result = httpClient.delete(id);
        return ResponseEntity.ok(result);
    }
}
