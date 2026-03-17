package com.expense.backend.category;

import com.expense.backend.category.dto.CategoryRequest;
import com.expense.backend.category.dto.CategoryResponse;
import com.expense.backend.security.AuthenticatedUserFacade;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final AuthenticatedUserFacade authenticatedUserFacade;

    public CategoryController(CategoryService categoryService, AuthenticatedUserFacade authenticatedUserFacade) {
        this.categoryService = categoryService;
        this.authenticatedUserFacade = authenticatedUserFacade;
    }

    @GetMapping
    public List<CategoryResponse> list() {
        return categoryService.list(authenticatedUserFacade.requiredUserId());
    }

    @PostMapping
    public CategoryResponse create(@Valid @RequestBody CategoryRequest request) {
        return categoryService.create(authenticatedUserFacade.requiredUserId(), request);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable UUID id, @Valid @RequestBody CategoryRequest request) {
        return categoryService.update(authenticatedUserFacade.requiredUserId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        categoryService.delete(authenticatedUserFacade.requiredUserId(), id);
    }
}
