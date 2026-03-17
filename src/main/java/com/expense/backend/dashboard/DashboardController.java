package com.expense.backend.dashboard;

import com.expense.backend.dashboard.dto.DashboardSummaryResponse;
import com.expense.backend.security.AuthenticatedUserFacade;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final AuthenticatedUserFacade authenticatedUserFacade;

    public DashboardController(DashboardService dashboardService, AuthenticatedUserFacade authenticatedUserFacade) {
        this.dashboardService = dashboardService;
        this.authenticatedUserFacade = authenticatedUserFacade;
    }

    @GetMapping("/summary")
    public DashboardSummaryResponse summary() {
        return dashboardService.summary(authenticatedUserFacade.requiredUserId());
    }
}
