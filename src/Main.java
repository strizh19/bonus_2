public class Main {
    public static void main(String[] args) {
        // Объявляете переменные для входных данных и
        // параметров программы: начального счёта,
        // суммы пополнения и тп
        // Условным оператором проверяете, превысила ли
        // сумма пополнения порог, и для этих двух разных
        // сценариев рассчитываете сумму бонуса и выводите
        // на экран.
        int currentBalance = 100;// текущий баланс
        int amountReplenishment = 300; // сумма пополнения
        int bonus = 0;             // начальное значение бонуса
        int finalBalance = 0;      // итоговый баланс
        if (amountReplenishment >= 1000) {
            bonus = (amountReplenishment / 100);//формула расчета бонусов
        }
        finalBalance = currentBalance + bonus + amountReplenishment;//формула расчета итогового баланса при начислении бонусов
        if (bonus > 0) {
            System.out.println("Начислено " + bonus + " бонусных руб."); // Сообщение о начисленных бонусах
            System.out.println("Итоговый баланс: " + finalBalance + " руб."); // Итоговый баланс при начислении бонусов
        } else {
            System.out.println("Бонусные рубли отсутствуют.");
            System.out.println("Итоговый баланс: " + finalBalance + " руб."); // Итоговый баланс без бонусов
        }
    }
}