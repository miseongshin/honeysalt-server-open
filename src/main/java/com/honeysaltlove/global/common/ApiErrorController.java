package com.honeysaltlove.global.common;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * /error 도 { status, code, message } 로 응답한다 (Spring 기본 화이트라벨 HTML 대신)
 * <pre>
 * - 컨트롤러에 닿기 전(보안 필터 등)에 난 오류 · 없는 주소는 GlobalExceptionHandler 를 거치지 않고 /error 로 온다
 * - 상태값대로 고른다: 400 VALIDATION · 401 UNAUTHORIZED · 403 FORBIDDEN · 404 NOT_FOUND · 409 DUPLICATE · 그 밖의 4xx 는 400 VALIDATION · 나머지는 500 INTERNAL_ERROR
 *   (그 밖의 4xx를 400으로 보내는 것은 GlobalExceptionHandler와 같은 처리다. 사용자 오류가 서버 장애로 표시되지 않게 한다)
 * - 자세한 원인은 응답에 포함하지 않고 서버 로그에만 남긴다. Tomcat이 이미 서버 로그에 기록한다
 * - 화이트라벨 화면은 application.yml 에서 끈다 (server.error.whitelabel.enabled: false)
 * </pre>
 *
 * @author shinm
 * @since 2026-11-11
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-11-11        shinm              최초 생성
 */
@RestController
public class ApiErrorController implements ErrorController {

    /**
     * 오류 상태값을 결과 코드로 바꿔 응답한다
     * @author shinm
     * @since 2026-11-11
     */
    @RequestMapping("/error")
    public ResponseEntity<ApiResponse<Void>> error(HttpServletRequest request) {
        return ApiResponse.toResponseEntity(resultCodeOf(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)), null);
    }

    private static ResultCode resultCodeOf(Object status) {
        int code = status instanceof Integer i ? i : 500;
        return switch (code) {
            case 400 -> ResultCode.VALIDATION;
            case 401 -> ResultCode.UNAUTHORIZED;
            case 403 -> ResultCode.FORBIDDEN;
            case 404 -> ResultCode.NOT_FOUND;
            case 409 -> ResultCode.DUPLICATE;
            default -> code >= 400 && code < 500 ? ResultCode.VALIDATION : ResultCode.INTERNAL_ERROR;   // 405 · 415 … 는 GlobalExceptionHandler 처럼 400
        };
    }
}
