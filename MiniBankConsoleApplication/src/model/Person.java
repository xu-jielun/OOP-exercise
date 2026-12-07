package model;

import java.time.LocalDate;
import java.time.Period;

public abstract class Person {
    private int id;
    private String fullName;
    private LocalDate dateOfBirth;
    private String phone;
    private String email;
    private String address;

    public Person(int id, String fullName){
        this.id=id;
        this.fullName = fullName;
    }

    public Person(int id, String fullName, LocalDate dateOfBirth, String phone, String email, String address){
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.phone=phone;
        this.email=email;
        this.address=address;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getFullName(){
        return fullName;
    }

    public void setFullName(String fullName){
        this.fullName=fullName;
    }

    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth){
        this.dateOfBirth = dateOfBirth;
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String phone){
        this.phone=phone;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public abstract String getRole();

    public int getAge(){
        if(dateOfBirth == null){
            return 0;
        }
        
        return Period.between(
            dateOfBirth,
             LocalDate.now()
            ).getYears();
    }

    @Override 
    public String toString(){
        return "[ID = " + id +",Full Name = " +fullName
                + ",Date Of Birth = " + dateOfBirth +
                ",Phone = " + phone + ",Email = " + email + ",Address = " + address + "]";
    }
}
