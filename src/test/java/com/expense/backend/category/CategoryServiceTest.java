package com.expense.backend.category;

import com.expense.backend.category.dto.CategoryRequest;
import com.expense.backend.category.dto.CategoryResponse;
import com.expense.backend.domain.model.Category;
import com.expense.backend.domain.model.UserAccount;
import com.expense.backend.domain.repository.CategoryRepository;
import com.expense.backend.domain.repository.UserAccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private UserAccountRepository userAccountRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void shouldCreateCategoryForUser() {
        UUID userId = UUID.randomUUID();
        UserAccount user = new UserAccount("sub-1", "john@doe.com", "John", null);
        Category category = new Category(user, "Material", "#f59e0b", "Package");

        when(userAccountRepository.findById(userId)).thenReturn(Optional.of(user));
        when(categoryRepository.save(any(Category.class))).thenReturn(category);

        CategoryResponse response = categoryService.create(userId, new CategoryRequest("Material", "#f59e0b", "Package"));

        assertThat(response.name()).isEqualTo("Material");
        assertThat(response.color()).isEqualTo("#f59e0b");
        assertThat(response.icon()).isEqualTo("Package");
    }
}
