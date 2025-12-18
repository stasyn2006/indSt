package org.example.demo;

import java.util.ArrayList;

public class CollectionAddressBook implements AddressBook {

    private ArrayList<Person> personList = new ArrayList<>();

    public ArrayList<Person> getPersonList() {
        return personList;
    }

    @Override
    public void add(Person person) {
        personList.add(person);
    }

    @Override
    public void update(Person person) {

    }

    @Override
    public void delete(Person person) {
        personList.remove(person);
    }

    public void print() {
        int number = 1;
        for (Person p : personList) {
            System.out.println(number++ + ") " + p.getPip() + " - " + p.getPhone());
        }
    }


    public void fillTestData() {
    }
}