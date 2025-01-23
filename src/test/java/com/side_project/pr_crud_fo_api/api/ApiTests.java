/**
 * packageName  : com.side_project.pr_crud_fo_api.basic
 * fileName     : CrudTests
 * author       : SangHoon
 * date         : 2025-01-08
 * description  :
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-08          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.api;

import com.side_project.pr_crud_fo_api.config.apiConfig.RestClientConfig;
import com.side_project.pr_crud_fo_api.in.service.CrudService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@Slf4j
@TestPropertySource("classpath:application.yml")
//@SpringBootTest
@RestClientTest(value = RestClientConfig.class)
@ActiveProfiles("local")
public class ApiTests {

    @Autowired
    private CrudService crudService;

    @Test
    @DisplayName("연결")
    public void connect() {

    }

}
