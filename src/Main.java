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
        System.out.println(6 / 5);
        System.out.println("Задача 3. Решение с использованием цикла while");

//while (true) {
//            if (day % 5 == 0) {                     // каждый пятый день бесплатный
//                System.out.println("День " + day + " — парковка бесплатная");
//                paidDays++;
//                day++;
//                continue;                           // пропускаем списание
//            }
//            if (remainingAmount < pricePerDay) {    // на платный день денег не хватает
//                break;
//            }
//            remainingAmount -= pricePerDay;         // списываем за платный день
//            paidDays++;
//            System.out.println("День " + day + " — списано " + pricePerDay
//                    + " ₽, остаток " + remainingAmount);
//            day++;
//        }
//
//        System.out.println("WHILE: бюджета хватит на " + paidDays + " дней\n")
        int daysParking = 1; // оплаченные дни парковки
        int remainingAmount = 1100;   // оставшаяся сумма
        while (true) {
            if (daysParking % 5 == 0) {
                System.out.println("День " + daysParking + " Парковка бесплатная");
                daysParking++;
                continue;
            }
            if (remainingAmount >= 100) {
                remainingAmount = remainingAmount - 100;
                daysParking++;
            }
            if (remainingAmount < 100) {
                break;
            }
            System.out.println("День " + daysParking + "- осталось " + remainingAmount);
        }
        //Внутри main-метода реализуйте первую версию программы с использованием цикла while:
        //Инициализируйте необходимые переменные для учета текущего дня и оставшейся суммы.
        //Используйте continue для пропуска пятого дня.
        //В остальные дни вычитайте из бюджета 100 ₽.
        //Выход из цикла происходит, когда бюджет полностью израсходован.
        //Реализуйте вторую версию программы с использованием цикла for и аналогичной логикой.
        //Выведите на экран количество дней, на которые хватит бюджета.
        //Убедитесь, что обе версии программы работают корректно и дают одинаковый результат.
        //Критерии оценивания:
        //Переменные инициализированы с правильными значениями (день с 1, сумма произвольная).
        //Цикл использует конструкцию
        //while, на каждой итерации инкрементирует текущий день и вычитает 100 из суммы.
        //Пропуск пятого дня реализован корректно — с использованием проверки деления на 5
        // без остатка и continue внутри условного оператора. Цикл использует конструкцию for
        //, на каждой итерации инкрементирует текущий день и вычитает 100 из суммы,
        // проверка окончания цикла происходит по израсходованной сумме.

    }
}