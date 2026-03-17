package com.expense.backend.category;

import com.expense.backend.category.dto.CategoryRequest;
import com.expense.backend.category.dto.CategoryResponse;
import com.expense.backend.common.exception.NotFoundException;
import com.expense.backend.domain.model.Category;
import com.expense.backend.domain.model.UserAccount;
import com.expense.backend.domain.repository.CategoryRepository;
import com.expense.backend.domain.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserAccountRepository userAccountRepository;

    public CategoryService(CategoryRepository categoryRepository, UserAccountRepository userAccountRepository) {
        this.categoryRepository = categoryRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @Transactional
    public CategoryResponse create(UUID userId, CategoryRequest request) {
        UserAccount user = userAccountRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Category category = categoryRepository.save(new Category(user, request.name(), request.color(), request.icon()));
        return toResponse(category);
    }

    @Transactional
    public CategoryResponse update(UUID userId, UUID categoryId, CategoryRequest request) {
        Category category = categoryRepository.findByIdAndUserId(categoryId, userId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        category.update(request.name(), request.color(), request.icon());
        return toResponse(category);
    }

    @Transactional
    public void delete(UUID userId, UUID categoryId) {
        Category category = categoryRepository.findByIdAndUserId(categoryId, userId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    @Transactional
    public List<CategoryResponse> list(UUID userId) {
        return categoryRepository.findAllByUserIdOrderByNameAsc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getColor(), category.getIcon());
    }
}
