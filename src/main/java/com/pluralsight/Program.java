package com.pluralsight;

import java.util.*;

public class Program {
    static Scanner input = new Scanner(System.in);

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

        int ageSum = 0;
        int maxAge = 0;
        int minAge = 1000;

        System.out.println("Enter a first or last name: ");
        String namePrompt = input.nextLine();

        for (Person person : people) {

            if (namePrompt.equals(person.getFirstName())) {
                System.out.println(person.getFirstName() + " " + person.getLastName());
            } else if (namePrompt.equals(person.getLastName())) {
                System.out.println(person.getFirstName() + " " + person.getLastName());
            }

            if (person.getAge() > maxAge) {
                maxAge = person.getAge();
            }
            if (person.getAge() < minAge) {
                minAge = person.getAge();
            }


            ageSum += person.getAge();
        }


        System.out.println("The average age of everyone is " + ageSum/people.size() + ".");
        System.out.println("The max age is " + maxAge + ".");
        System.out.println("The minimum age is " + minAge + ".");

    }

}
