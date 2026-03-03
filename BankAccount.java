import java.time.LocalDateTime;

public class BankAccount {
    // 1. Поля класса
    private final String ownerName;      // Имя владельца (не меняется)
    private int balance;                  // Текущий баланс
    private final LocalDateTime openingDate; // Дата и время открытия счета
    private boolean isLocked;              // Флаг: заблокирован ли счет (true = заблокирован)

    // 2. Конструктор – принимает только имя владельца, остальные поля инициализируются значениями по умолчанию
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;                           // начальный баланс 0
        this.openingDate = LocalDateTime.now();     // текущая дата и время
        this.isLocked = false;                       // счет не заблокирован
    }

    // 3. Метод пополнения счета
    public boolean deposit(int amount) {
        // Проверяем, что сумма положительная и счет не заблокирован
        if (amount > 0 && !isLocked) {
            balance += amount;
            return true;    // операция успешна
        }
        return false;       // операция не удалась
    }

    // 3. Метод снятия денег со счета
    public boolean withdraw(int amount) {
        // Нельзя снять отрицательную или нулевую сумму, нельзя снять с заблокированного счета,
        // и нельзя снять больше, чем есть на балансе
        if (amount > 0 && !isLocked && balance >= amount) {
            balance -= amount;
            return true;    // успешно
        }
        return false;       // неуспешно
    }

    // 3. Метод перевода денег на другой счет
    public boolean transfer(BankAccount otherAccount, int amount) {
        // Проверяем:
        // - получатель не null
        // - сумма положительная
        // - текущий счет не заблокирован
        // - счет получателя не заблокирован
        // - на текущем счете достаточно средств
        if (otherAccount != null && amount > 0 && !isLocked && !otherAccount.isLocked && balance >= amount) {
            // Снимаем с текущего счета
            balance -= amount;
            // Зачисляем на счет получателя
            otherAccount.balance += amount;
            return true;    // перевод выполнен
        }
        return false;       // перевод не удался
    }

    // Геттеры (методы для получения значений полей) – не обязательны по заданию, но полезны для тестирования
    public String getOwnerName() {
        return ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public boolean isLocked() {
        return isLocked;
    }
}