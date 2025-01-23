/**
 * packageName  : com.side_project.pr_crud_fo_api.in.service
 * fileName     : HttpInterfaceService
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : 메뉴1 > 메뉴2 Service
 *                  Spring Boot 는 PropertyPlaceholderConfigurer 가 기본 지원되어 @Value 처럼 바로 yml 참조 가능
 *                   -> (잘못됨) HttpServiceProxyFactory 에 configurableBeanFactory::resolveEmbeddedValue 적용 필요
 *                  @HttpExchange 는 SpEL 이 가능하기에 ${} 로 yml 값 적용
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.in.service.httpInterface;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.*;

import java.util.List;
import java.util.Map;

//@HttpExchange("http://localhost:8091")
//@HttpExchange("${url.bo.api-url}" + "/api/v1/crud")
@HttpExchange("${url.bo.api-url}")
public interface HttpInterfaceService {

    /** BO_BACKEND */
    String apiUri = "/api/v1/crud";

    /** BO_BACKEND - 조회(단건) */
    @GetExchange(apiUri + "/{id}")
    Map<String, Object> get(@PathVariable final Long id);

    /** BO_BACKEND - 조회(목록) */
    @GetExchange(apiUri)
//    List<Map<String, Object>> getList(@RequestParam(required = false) Map<String, Object> request);
    List<Map<String, Object>> getList(@RequestParam Map<String, Object> request);

    /** BO_BACKEND - 입력 */
    @PostExchange(apiUri)
    Map<String, Object> post(@RequestBody Map<String, Object> request);

    /** BO_BACKEND - 저장(입력/수정) */
    @PatchExchange(apiUri)
    Map<String, Object> patch(@RequestBody Map<String, Object> request);

    /** BO_BACKEND - 수정 */
    @PutExchange(apiUri + "/{id}")
    Map<String, Object> put(@PathVariable("id") Long id, @RequestBody Map<String, Object> request);

    /** BO_BACKEND - 삭제 */
    @DeleteExchange(apiUri)
    Map<String, Object> delete(@PathVariable("id") Long id);

}
