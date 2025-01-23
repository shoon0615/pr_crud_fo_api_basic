/**
 * packageName  : com.side_project.pr_crud_fo_api.in.service
 * fileName     : CrudService
 * author       : SangHoon
 * date         : 2025-01-07
 * description  : 메뉴1 > 메뉴2 Service
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-07          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.in.service;

import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface CrudService {

    /** 조회(단건) */
    ResponseEntity findByCrud(Long id);

    /** 조회(목록) */
    ResponseEntity findAllCrud(Map<String, Object> request);

    /** 저장(입력/수정) */
//    ResponseEntity saveCrud(Map<String, Object> request);

    /** 입력 */
    ResponseEntity insertCrud(Map<String, Object> request);

    /** 수정 */
    ResponseEntity updateCrud(Long id, Map<String, Object> request);

    /** 삭제 */
    ResponseEntity deleteCrud(Long id);

}
