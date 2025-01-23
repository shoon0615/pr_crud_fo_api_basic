/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface
 * fileName     : HttpInterfaceFactory
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : HttpInterface Proxy 객체 생성
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface;

public interface HttpInterfaceFactory {

    <S> S create(Class<S> clientClass);

}
