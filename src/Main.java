// Пример 1
public static void main(String[] args){
    int value = 33;
    changeValue(value);
    System.out.println("value = " + value);
}

public static void changeValue(int value){
    value = 22;
}
//Программа выводит: value = 33

// Переменная value в методе main имеет примитивный тип int

// В Java примитивные типы передаются в методы по значению

// При вызове changeValue(value) в метод передается копия значения 33

// Внутри метода changeValue меняется только локальная копия переменной на 22

// После завершения метода исходная переменная value в main остается неизменной и равной 33

// Пример 2
public static void main(String[] args){
    Integer value = 33;
    changeValue(value);
    System.out.println("value = " + value);
}

public static void changeValue(Integer value){
    value = 22;
}
// Программа выводит: value = 33
        //Это происходит, потому что:

// Integer — это класс, который является неизменяемым

// Хотя Integer — ссылочный тип, в Java все параметры передаются по значению

// При вызове changeValue(value) копируется ссылка на объект Integer(33)

// Внутри метода создается новый объект Integer(22), и локальная копия ссылки теперь указывает на него

// Исходная ссылка в методе main продолжает указывать на старый объект Integer(33)

// Класс Integer не позволяет изменить свое внутреннее состояние, поэтому создать новый объект — единственный способ "изменить" значение

//Пример 3
public static void main(String[] args){
    Integer[] value = {3,4};
    changeValue(value);
    System.out.println("value = " + Arrays.toString(value));
}

public static void changeValue(Integer[] value){
    value = new Integer[]{1, 2};
}
// Программа выводит: value = [3, 4]

//    Это происходит, потому что:

// Массив Integer[] — ссылочный тип

// В метод changeValue передается копия ссылки на исходный массив {3,4}

// Внутри метода переменной value присваивается новая ссылка на новый массив {1,2}

// Это изменение затрагивает только локальную копию ссылки внутри метода

// Исходная ссылка в методе main продолжает указывать на старый массив {3,4}

// Поскольку мы не изменяем содержимое исходного массива, а только перенаправляем локальную ссылку, изменения не видны из main

// Пример 4
public static void main(String[] args){
    Integer[] value = {3,4};
    changeValue(value);
    System.out.println("value = " + Arrays.toString(value));
}

public static void changeValue(Integer[] value){
    value[0] = 99;
}
// Программа выводит: value = [99, 4]

//        Это происходит, потому что:

// Как и в предыдущем примере, в метод передается копия ссылки на массив

// Однако в этом случае мы не переназначаем ссылку, а изменяем состояние объекта, на который она указывает

//Операция value[0] = 99 модифицирует содержимое массива в памяти (заменяет первый элемент)

// Поскольку и исходная ссылка в main, и копия в методе указывают на один и тот же объект в куче, изменения, сделанные через одну ссылку, видны через другую

// Это демонстрирует важное различие между "изменением ссылки" и "изменением состояния объекта"

// Пример 5
public class Person {
    private String name;
    private String surname;

    public Person(String name, String surname){
        this.name = name;
        this.surname = surname;
    }

    @Override
    public String toString(){
        return this.name + " " + this.surname;
    }
}

public static void main(String[] args){
    Person person = new Person("Fedor","Dostoevskiy");
    changePerson(person);
    System.out.println("person = " + person);
}

public static void changePerson(Person person){
    person = new Person("Lev", "Tolstoy");
}
// Программа выводит: person = Fedor Dostoevskiy

//        Это происходит, потому что:

// Создается объект Person с полями "Fedor" и "Dostoevskiy", и переменная person в main хранит ссылку на него

// В метод changePerson передается копия этой ссылки

// Внутри метода создается новый объект Person("Lev", "Tolstoy"), и локальная копия ссылки перенаправляется на него

// Исходная ссылка в методе main не меняется и продолжает указывать на первый объект

// Поля name и surname в классе Person объявлены как private, но это не влияет на результат в данном случае (важен механизм передачи ссылок)

// Ключевой момент: мы меняем куда указывает ссылка, а не состояние объекта, на который она указывала изначально

// Пример 6
public class Person {
    public String name;
    public String surname;

    public Person(String name, String surname){
        this.name = name;
        this.surname = surname;
    }

    @Override
    public String toString(){
        return this.name + " " + this.surname;
    }
}

public static void main(String[] args){
    Person person = new Person("Fedor","Dostoevskiy");
    changePerson(person);
    System.out.println("person = " + person);
}

public static void changePerson(Person person){
    person.name = "Lev";
    person.surname = "Tolstoy";
}
// Программа выводит: person = Lev Tolstoy

//        Это происходит, потому что:

// Как и в примере 5, передается копия ссылки на объект Person

// Однако в этом случае поля класса Person объявлены как public (что позволяет прямой доступ к ним)

// Внутри метода changePerson мы изменяем состояние существующего объекта, устанавливая новые значения полям name и surname

// Мы не создаем новый объект, а модифицируем текущий

// Поскольку обе ссылки (оригинальная в main и копия в методе) указывают на один и тот же объект в памяти, изменения состояния этого объекта видны через любую из ссылок

//        Это демонстрирует, что хотя сама ссылка передается по значению (копируется), объект, на который она указывает, может быть изменен, если предоставлен доступ к его состоянию