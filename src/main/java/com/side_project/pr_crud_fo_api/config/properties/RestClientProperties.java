/**
 * packageName  : com.side_project.pr_crud_fo_api.config.properties
 * fileName     : RestClientProperties
 * author       : SangHoon
 * date         : 2025-01-19
 * description  : yml 데이터 수신(restClient)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-19          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.properties;

/**
 * @param conTimeout 연결 대기시간(Connect-Timeout)
 * @param rwTimeout 읽기/쓰기 대기시간(Request Timeout)
 * @param resTimeout 응답 대기시간(Read Timeout)
 * @param maxToTotal 최대 커넥션 수(전체)
 * @param maxPerRoute 최대 커넥션 수(서버별)
 * @param validateAfterInactivity 유휴상태 검증 시간
 * @param idleConnectionTimeoutSec 유휴 커넥션이 이 시간이 지나면 풀에서 제거되는 시간
 * @param retryCount 예외가 발생했을 때 요청을 재시도할 최대 횟수
 * @param backoff 재시도 간의 대기 시간(간격)
 */
//@ConfigurationProperties("rest-client")
public record RestClientProperties(
        int conTimeout,
        int rwTimeout,
        int resTimeout,
        int maxToTotal,
        int maxPerRoute,
        long validateAfterInactivity,
        int idleConnectionTimeoutSec,
        int retryCount,
        long backoff
) {

}
