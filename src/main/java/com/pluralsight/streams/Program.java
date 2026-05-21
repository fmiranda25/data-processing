package com.pluralsight.streams;

import java.util.*;
import com.pluralsight.Person;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program {
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Person("Abe", "Zee", 45));
        people.add(new Person("Bea", "Wai", 32));
        people.add(new Person ("Cee", "Ex", 32));
        people.add(new Person("Dee", "Dubayoo", 18));
        people.add(new Person("Ea", "Vee", 38));
        people.add(new Person("Eff", "Yu", 27));
        people.add(new Person("Gee", "Tee", 24));
        people.add(new Person("Aech", "Ess", 41));
        people.add(new Person("Aye", "Arr", 21));
        people.add(new Person("Jay", "Qeau", 36));

        System.out.println("Please enter a name: ");
        String namePrompt = input.nextLine();

        ArrayList<Person> matching = (ArrayList<Person>) people.stream().filter(person -> person.getFirstName()).collect(Collectors.toList());
    }
}
