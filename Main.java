public class Main {
  public static void main(String[] args) {
    // Создаем два счета с разными владельцами
    BankAccount acc1 = new BankAccount("абдалла");
    BankAccount acc2 = new BankAccount("Мария");

    System.out.println("=== Тестирование методов BankAccount ===\n");

    // 1. Проверка deposit
    System.out.println("1. Пополнение счета acc1 на 1000:");
    boolean result = acc1.deposit(1000);
    System.out.println("Результат: " + (result ? "успешно" : "ошибка"));
    System.out.println("Баланс acc1: " + acc1.getBalance() + "\n");

    // 2. Проверка withdraw
    System.out.println("2. Снятие со счета acc1 300:");
    result = acc1.withdraw(300);
    System.out.println("Результат: " + (result ? "успешно" : "ошибка"));
    System.out.println("Баланс acc1: " + acc1.getBalance() + "\n");

    // 3. Попытка снять больше, чем есть
    System.out.println("3. Попытка снять 800 (больше остатка):");
    result = acc1.withdraw(800);
    System.out.println("Результат: " + (result ? "успешно" : "ошибка (ожидаемо)"));
    System.out.println("Баланс acc1: " + acc1.getBalance() + "\n");

    // 4. Перевод средств
    System.out.println("4. Перевод 200 с acc1 на acc2:");
    result = acc1.transfer(acc2, 200);
    System.out.println("Результат: " + (result ? "успешно" : "ошибка"));
    System.out.println("Баланс acc1 после перевода: " + acc1.getBalance());
    System.out.println("Баланс acc2 после перевода: " + acc2.getBalance() + "\n");

    // 5. Попытка перевести больше, чем есть
    System.out.println("5. Попытка перевести 1000 с acc1 на acc2 (недостаточно средств):");
    result = acc1.transfer(acc2, 1000);
    System.out.println("Результат: " + (result ? "успешно" : "ошибка (ожидаемо)"));
    System.out.println("Баланс acc1: " + acc1.getBalance());
    System.out.println("Баланс acc2: " + acc2.getBalance());
  }
}