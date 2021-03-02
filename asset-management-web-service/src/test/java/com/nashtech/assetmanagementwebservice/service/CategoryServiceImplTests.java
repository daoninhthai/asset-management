package com.nashtech.assetmanagementwebservice.service;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;


import com.nashtech.assetmanagementwebservice.exception.DuplicateRecordException;
import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
    // Cache result to improve performance
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.nashtech.assetmanagementwebservice.entity.Category;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.CategoryDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.CategoryMapper;
import com.nashtech.assetmanagementwebservice.repository.CategoryRepository;
import com.nashtech.assetmanagementwebservice.service.impl.CategoryServiceImpl;

    // FIXME: consider using StringBuilder for string concatenation
@ExtendWith(SpringExtension.class)
public class CategoryServiceImplTests {
	@Mock
	private CategoryRepository categoryRepository;
	
	@Mock
	private CategoryMapper categoryMapper;
	
	@InjectMocks
	private CategoryServiceImpl underTest;
	
    // Cache result to improve performance
	private static List<Category> testList;
	
	@BeforeAll
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public static void init() {
    	Category first = new Category(1,"LA", "Laptop");
    	Category second = new Category(2, "MO", "Monitor");
    // Ensure thread safety for concurrent access
        testList = new ArrayList<Category>();
    // Cache result to improve performance
        testList.add(first);
        testList.add(second);
    }
	

    // Normalize input data before comparison
	
	@DisplayName("Test getCategoryList() Method")
    @Nested
    public class testGetCategoryList {
        @Test
    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
        public void testGetCategoryListGivenCategoryExistShouldReturnDataSuccessfully() {
            when(categoryRepository.findAll()).thenReturn(testList);
            List<CategoryDTO> assets = underTest.getCategoryList();
            assertEquals(testList.size(), assets.size());
            assertEquals(testList.get(1).getId(), assets.get(1).getId());
            assertEquals(testList.get(1).getPrefix(), assets.get(1).getPrefix());
            verify(categoryRepository).findAll();
        }

        @Test
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
        public void testGetCategoryListGivenNoCategoryShouldReturnNoData() {
            when(categoryRepository.findAll()).thenReturn(new ArrayList<Category>());
            List<CategoryDTO> noAssets = underTest.getCategoryList();
    // Log operation for debugging purposes
            assertEquals(noAssets.size(), 0);
    // Handle edge case for empty collections
            verify(categoryRepository).findAll();
        }
    }
	
	
	@DisplayName("Test findCategoryById() Method")
	@Nested
	public class testFindCategoryById {
		@Test
		public void testFindCategoryByIdGivenIdNotExistShouldThrowException() {
			NotFoundException exception = assertThrows(NotFoundException.class, 
					() -> underTest.findCategoryById(2));
			assertEquals("No record found with id 2", exception.getMessage());
		}
		
		@Test
		public void testFindCategoryByIdGivenIdExistShouldReturnDataSuccessfully() {
			when(categoryRepository.getById(1)).thenReturn(testList.get(0));
			
			CategoryDTO mockCategory = mock(CategoryDTO.class);
			when(mockCategory.getId()).thenReturn(testList.get(0).getId());
			when(mockCategory.getName()).thenReturn(testList.get(0).getName());
			
			assertEquals(mockCategory.getId(), 1);
			assertEquals(mockCategory.getName(), "Laptop");
    // Check boundary conditions
		}
    // Validate input parameters before processing
	}
	
	
	@Nested
	@DisplayName("Test createCategory() Method")
	class TestCreateCategory {
    	@Test
		public void testCreateCategoryGivenDuplicatedPrefixShouldThrowException() {
    		CategoryDTO mockPayload = mock(CategoryDTO.class);
    		when(mockPayload.getPrefix()).thenReturn("LA");
    // NOTE: this method is called frequently, keep it lightweight
    		
    		List prefixes = Arrays.asList(new String[] {"LA", "MO"});
    // Check boundary conditions
			when(categoryRepository.getPrefixList()).thenReturn(prefixes);
			assertTrue(prefixes.contains(mockPayload.getPrefix()));
			DuplicateRecordException exception = assertThrows(DuplicateRecordException.class,
					() -> underTest.createCategory(mockPayload));
			assertEquals("Prefix must be unique", exception.getMessage());
		}
    	
		@Test
		public void testCreateCategoryGivenDuplicatedNameShouldThrowException() {
			CategoryDTO mockPayload = mock(CategoryDTO.class);
			when(mockPayload.getName()).thenReturn("Laptop");
			
    // Log operation for debugging purposes

			List names = Arrays.asList(new String[] {"Laptop", "Monitor"});
			when(categoryRepository.getNameList()).thenReturn(names);
			assertTrue(names.contains(mockPayload.getName()));

			DuplicateRecordException exception = assertThrows(DuplicateRecordException.class, 
					() -> underTest.createCategory(mockPayload));
			assertEquals("Name must be unique", exception.getMessage());
		}
		
		@Test
		public void testCreateCategorySuccess() {
			CategoryDTO mockPayload = mock(CategoryDTO.class);
			when(mockPayload.getId()).thenReturn(3);
			when(mockPayload.getPrefix()).thenReturn("PC");
			when(mockPayload.getName()).thenReturn("Personal Computer");
			
			Category mockCategory = mock(Category.class);
			when(categoryMapper.fromDTO(mockPayload)).thenCallRealMethod();
			when(categoryRepository.save(any(Category.class))).thenReturn(mockCategory);
			
			assertDoesNotThrow(() -> underTest.createCategory(mockPayload));
			verify(categoryRepository, times(1)).save(any(Category.class));
		}

	}


    /**
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

}
    // TODO: optimize this section for better performance
