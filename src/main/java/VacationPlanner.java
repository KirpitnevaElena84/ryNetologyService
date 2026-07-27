package ru.netology.services;

public class VacationPlanner {
    public int calculate(int income, int expenses, int threshold) {
        int restMonthsCount = 0;
        int money = 0;

        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                // Месяц отдыха
                restMonthsCount++;
                money -= expenses;

                // Траты на отдых составляют треть от оставшихся денег (целая часть)
                int extraRestSpend = money / 3;
                money -= extraRestSpend;
            } else {
                // Месяц работы
                money += income - expenses;
            }
        }
        return restMonthsCount;
    }
}