package ru.netology.services;

public class VacationPlannerTest {

    private static void assertEquals(String message, int expected, int actual) {
        if (expected != actual) {
            System.out.println("❌ FAIL: " + message);
            System.out.println("   Expected: " + expected + ", but was: " + actual);
        } else {
            System.out.println("✅ PASS: " + message);
        }
    }

    public static void main(String[] args) {
        VacationPlanner planner = new VacationPlanner();

        // Тест 1: пример из условия (ответ должен быть 3)
        int result1 = planner.calculate(10_000, 3_000, 20_000);
        assertEquals("Example 1 from condition", 3, result1);

        // Тест 2: второй пример из условия (ответ должен быть 2)
        int result2 = planner.calculate(100_000, 60_000, 150_000);
        assertEquals("Example 2 from condition", 2, result2);

        // Дополнительный тест: если дохода едва хватает на жизнь, отдыхать не получится
        int result3 = planner.calculate(5_000, 5_000, 1_000);
        assertEquals("Zero profit scenario", 0, result3);
    }
}