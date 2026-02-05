public class Main {
    public static void main(String[] args) {
        User user = new User("Ivan",19);
        System.out.println(user.getAge());
        System.out.println(user.getName());

       Logger fileLogger = new FileLogger();
       Logger dbLogger = new DbLogger();
       System.out.println(fileLogger);
       fileLogger.log("тест file");
        System.out.println(dbLogger);
       dbLogger.log("тест db");

// ПЛЮСЫ ИНТЕРФЕЙСА:
// + Новый логгер = новый класс, а не переделка системы
// + Один код работает с любым логгером
// + Легко тестировать и менять
// + Не ломаем старое, добавляя новое
    }
    }