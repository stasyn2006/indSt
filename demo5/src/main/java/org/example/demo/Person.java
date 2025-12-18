package org.example.demo;

public class Person {
    private String pip;
    private String phone;

    public Person(String pip, String phone) {
        this.pip = pip;
        this.phone = phone;
    }

    public String getPip() {
        return pip;
    }

    public void setPip(String pip) {
        this.pip = pip;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return pip + " (" + phone + ")";
    }
}