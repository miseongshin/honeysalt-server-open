package com.honeysaltlove.global.common;

import jakarta.servlet.RequestDispatcher;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * /error — 상태값대로 { status, code } 를 고른다 (DB 없이 도는 테스트)
 *
 * @author shinm
 * @since 2026-11-11
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-11-11        shinm              최초 생성
 * 2026-11-14        shinm              그 밖의 4xx 는 400 VALIDATION 확인 추가
 */
class ApiErrorControllerTest {

    private final ApiErrorController controller = new ApiErrorController();

    @ParameterizedTest(name = "{0} → {1}")
    @DisplayName("오류 상태값을 결과 코드로 바꾼다 — 그 밖의 4xx 는 400 VALIDATION, 5xx 는 500 INTERNAL_ERROR")
    @CsvSource({"400,VALIDATION,400", "401,UNAUTHORIZED,401", "403,FORBIDDEN,403", "404,NOT_FOUND,404",
            "409,DUPLICATE,409", "405,VALIDATION,400", "415,VALIDATION,400",
            "500,INTERNAL_ERROR,500", "502,INTERNAL_ERROR,500"})
    void error(int status, String code, int httpStatus) {
        // given
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute(RequestDispatcher.ERROR_STATUS_CODE, status);

        // when
        ResponseEntity<ApiResponse<Void>> response = controller.error(request);

        // then
        assertThat(response.getStatusCode().value()).isEqualTo(httpStatus);
        assertThat(response.getBody().code()).isEqualTo(code);
        assertThat(response.getBody().status()).isEqualTo(httpStatus);
    }

    @Test
    @DisplayName("상태값이 없으면 500 INTERNAL_ERROR")
    void noStatus() {
        // when
        ResponseEntity<ApiResponse<Void>> response = controller.error(new MockHttpServletRequest());

        // then
        assertThat(response.getStatusCode().value()).isEqualTo(500);
        assertThat(response.getBody().code()).isEqualTo("INTERNAL_ERROR");
    }
}
