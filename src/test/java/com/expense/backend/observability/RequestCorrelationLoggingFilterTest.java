package com.expense.backend.observability;

import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

class RequestCorrelationLoggingFilterTest {

    @Test
    void shouldSetCorrelationHeaderWhenMissing() throws ServletException, IOException {
        RequestCorrelationLoggingFilter filter = new RequestCorrelationLoggingFilter();
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/v1/expenses");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, new MockFilterChain());

        assertThat(response.getHeader("X-Correlation-Id")).isNotBlank();
    }
}
