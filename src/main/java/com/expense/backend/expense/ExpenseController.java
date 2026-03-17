package com.expense.backend.expense;

import com.expense.backend.expense.dto.BatchDeleteRequest;
import com.expense.backend.expense.dto.ExpenseRequest;
import com.expense.backend.expense.dto.ExpenseResponse;
import com.expense.backend.security.AuthenticatedUserFacade;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final AuthenticatedUserFacade authenticatedUserFacade;

    public ExpenseController(ExpenseService expenseService, AuthenticatedUserFacade authenticatedUserFacade) {
        this.expenseService = expenseService;
        this.authenticatedUserFacade = authenticatedUserFacade;
    }

    @GetMapping
    public List<ExpenseResponse> list() {
        return expenseService.list(authenticatedUserFacade.requiredUserId());
    }

    @PostMapping
    public ExpenseResponse create(@Valid @RequestBody ExpenseRequest request) {
        return expenseService.create(authenticatedUserFacade.requiredUserId(), request);
    }

    @PutMapping("/{id}")
    public ExpenseResponse update(@PathVariable UUID id, @Valid @RequestBody ExpenseRequest request) {
        return expenseService.update(authenticatedUserFacade.requiredUserId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        expenseService.delete(authenticatedUserFacade.requiredUserId(), id);
    }

    @PostMapping("/batch-delete")
    public void deleteBatch(@Valid @RequestBody BatchDeleteRequest request) {
        expenseService.deleteBatch(authenticatedUserFacade.requiredUserId(), request.ids());
    }

    @PostMapping("/import")
    public List<ExpenseResponse> importBatch(@Valid @RequestBody List<ExpenseRequest> requests) {
        return expenseService.importBatch(authenticatedUserFacade.requiredUserId(), requests);
    }

    @GetMapping("/export")
    public List<ExpenseResponse> exportAll() {
        return expenseService.exportAll(authenticatedUserFacade.requiredUserId());
    }
}
