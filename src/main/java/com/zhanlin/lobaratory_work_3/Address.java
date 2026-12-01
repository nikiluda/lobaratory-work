package com.zhanlin.lobaratory_work_3;

public class Address extends Phone {

    private String address;

    public Address(String phoneNumber, String address) {
        super(phoneNumber);
        this.address = address;
    }

    public void changeAddress(String address) {
        this.address = address;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Адрес: " + address);
    }
}
