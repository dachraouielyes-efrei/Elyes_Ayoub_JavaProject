package model.core;

import java.time.LocalDate;

public abstract class Person {

    private static int nextId = 1;

    protected int idPerson;
    protected String firstName;
    protected String lastName;
    protected String address;
    protected LocalDate birthDate;
    protected String phone;
    protected String email;

    public Person(){}

    public Person(String firstName, String lastName, String address, LocalDate birthDate,
                  String phone, String email){
        this.idPerson = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
    }

    // Copy Constructor
    public Person(Person other){
        if (other == null){ return ; }

        this.idPerson = other.getIdPerson();
        this.firstName = other.getFirstName();
        this.lastName = other.getLastName();
        this.address = other.getAddress();
        this.birthDate = other.getBirthDate();
        this.phone = other.getPhone();
        this.email = other.getEmail();
    }

    // Getters
    public int getIdPerson(){
        return idPerson;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getAddress(){
        return address;
    }

    public LocalDate getBirthDate(){
        return birthDate;
    }

    public String getPhone(){
        return phone;
    }

    public String getEmail(){
        return email;
    }

    // Setters
    public void setIdPerson(int id){
        this.idPerson = id;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public void setBirthDate(LocalDate birthDate){
        this.birthDate = birthDate;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public void setEmail(String email){
        this.email = email;
    }


    // Full name
    public String getFullName(){
        return this.getFirstName() + " " + this.getLastName();
    }
}

