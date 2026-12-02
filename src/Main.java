public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1.");
        int firstFriday = 5;
        for (int i = 1; firstFriday <= 31; i++) {
            System.out.println("Сегодня пятница " + firstFriday + "-е число. Необходимо подготовить отчет");
            firstFriday = firstFriday + 7;
        }

        System.out.println("Задача 2.");
        int resultDistance = 0; // пройденная дистанция
        int totalDistance = 42195; // полная дистанция
        do {
            System.out.println("Держитесь! Осталось " + (totalDistance - resultDistance) + " метров");
            resultDistance = resultDistance + 500;
        } while (resultDistance < 42195);
        System.out.println("Решение задачи 2 с использованием оператора цикла for");
        int allWay = 42195;
        for (int resultWay = 0; resultWay < 42195; resultWay = resultWay + 500) {
            System.out.println("Держитесь! Осталось " + (allWay - resultWay) + " метров");
        }

        System.out.println("Задача 3. Решение с использованием цикла while");
        int pricePerDay = 100;      // стоимость платного дня
        int days = 1;                // номер календарного дня
        int paidDays = 0;           // оплаченных дней парковки
        int remainingAmount = 1100; // бюджет пользователя
        while (true) {
            if (days % 5 == 0) {
                System.out.println("День " + days + " — парковка бесплатная");
                paidDays++;
                days++;
                continue;
            }
            if (remainingAmount < pricePerDay) {
                break;
            }
            remainingAmount -= pricePerDay;
            paidDays++;
            System.out.println("День " + days + " — списано " + pricePerDay
                    + " ₽, остаток " + remainingAmount);
            days++;
        }

        System.out.println("Задача 3. Решение с использованием цикла for");
        int priceDay = 100; // стоимость дня парковки
        int daysPark = 0; //оплаченных дней парковки
        int cash = 1100; // бюджет
        for (int day = 1; ; day++) {
            if (day % 5 == 0) {
                daysPark++;
                System.out.println("День " + day + " — парковка бесплатная");
                continue;
            }
            if (cash < priceDay) {
                break;
            }
            cash = cash - priceDay;
            daysPark++;
            System.out.println("День " + day + " — списано " + priceDay
                    + " ₽, остаток " + cash);
        }
        System.out.println("Бюджета хватит на " + daysPark + " дней");

        System.out.println("Задача 4. Решение с использованием цикла while");
        int month = 0;
        int total = 0;
        int salary = 15000;
        double a = 1.07;
        while (true) {
            if (total < 0) ;
            total = total + salary;
            month++;
            if (month % 6 == 0) {
                total *= a;
            }
            if (total >= 12_000_000) {
                break;
            }
        }
        System.out.println("Месяц " + month + " сумма " + total);

        System.out.println("Задача 4. Решение с использованием цикла do-while");
        int monthh = 0;
        int totalMoney = 0;
        int addMoney = 15000;
        double b = 1.07;
        do {
            System.out.println("Месяц " + monthh + " сумма " + totalMoney);
            if (totalMoney >= 12_000_000) {
                break;
            }
            totalMoney = totalMoney + addMoney;
            monthh++;
            if (monthh % 6 == 0) {
                totalMoney *= b;
            }
        } while (totalMoney > 0);

        System.out.println("Задача 5.");
        int charge = 20; // - текущий уровень заряда (начинается с 20%);
        int minute = 0; // — счетчик времени зарядки;
        int timeOverheat = 0; // - 2 минуты в состоянии перегрева
        int overheats = 0; // — количество перегревов.
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев аккумулятора");
                timeOverheat += 2;
                if (overheats > 3 || charge == 100) {
                    System.out.println("Зарядка прекращена. Текущий заряд " + charge + " %");
                    break;
                }
                continue;
            }
            charge = charge + 2;
        }
        System.out.println("Время зарядки составило " + minute + timeOverheat + " минут");
    }
}