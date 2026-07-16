package com.example.Personal_Expense_Tracker;

import com.example.Personal_Expense_Tracker.dto.ResponseDto;
import com.example.Personal_Expense_Tracker.entity.ExpenseEntity;
import com.example.Personal_Expense_Tracker.repository.ExpenseRepository;
import com.example.Personal_Expense_Tracker.service.impl.ExpenseServiceImpl;
import com.example.Personal_Expense_Tracker.util.ExpenseCategory;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

@SpringBootTest
class PersonalExpenseTrackerApplicationTests {

	@Test
	void totalByCategory_food_shouldBe150() {
		ExpenseRepository repo = mock(ExpenseRepository.class);
		when(repo.findAll()).thenReturn(List.of(
				new ExpenseEntity(UUID.randomUUID(), "Lunch", 100.0, LocalDate.now(), ExpenseCategory.FOOD),
				new ExpenseEntity(UUID.randomUUID(), "Dinner", 50.0, LocalDate.now(), ExpenseCategory.FOOD)
		));

		ExpenseServiceImpl service = new ExpenseServiceImpl(new ModelMapper(), repo);
		ResponseDto res = service.getTotalExpenseByCategory();

		Map<String, Double> map = (Map<String, Double>) res.getData();
		assertEquals(150.0, map.get("FOOD"));
	}

	private void assertEquals(double expected, Double actual) {
		org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
	}

}
