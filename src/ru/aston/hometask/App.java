package ru.aston.hometask;

public class App {

    public static void main(final String[] args) {
        MutableAddress original = new MutableAddress("Москва");
        ImmutablePerson person = new ImmutablePerson("Юлия", original);
        System.out.println("Исходно:        " + person);

        // меняем исходный объект, который передавали в конструктор
        original.setCity("Казань");
        System.out.println("После изменения original города: " + person);

        // меняем объект, полученный из геттера
        MutableAddress fromGetter = person.getAddress();
        fromGetter.setCity("Самара");
        System.out.println("После изменения города через геттер:  " + person);
    }
}