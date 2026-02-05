class User {
    private String name;//инкапсуляция
    private int age;

    public User(String name, int age) {
        setName(name);//запись в конструктор через сеттер
        setAge(age);
    }

    public String getName() {
        return name;//геттер для получения поля имени
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");//проверка на null и пустое поле ввода
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть в диапазоне 0-150 лет");
        }
        this.age = age;
    }
}