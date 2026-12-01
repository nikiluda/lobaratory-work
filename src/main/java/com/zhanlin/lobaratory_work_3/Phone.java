package com.zhanlin.lobaratory_work_3;

public class Phone {

    protected String phoneNumber;

    public Phone(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void changePhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void printInfo() {
        System.out.println("Телефон: " + phoneNumber);
    }
}
