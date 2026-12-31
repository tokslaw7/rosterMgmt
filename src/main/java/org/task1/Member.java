package org.task1;

import java.util.Arrays;

public class Member {
    private String memberID;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int monthlyVisit1;
    private int monthlyVisit2;
    private int monthlyVisit3;


    //constructor
    public Member(
            String memberID,
            String firstName,
            String lastName,
            String email,
            int age,
            int monthlyVisit1,
            int monthlyVisit2,
            int monthlyVisit3
    ) {
        this.memberID = memberID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.monthlyVisit1 = monthlyVisit1;
        this.monthlyVisit2 = monthlyVisit2;
        this.monthlyVisit3 = monthlyVisit3;
    }

    //Accessors - Getters
    public String getMemberID() {
        return memberID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public int[] getMonthlyVisits() {
        return new int[]{monthlyVisit1, monthlyVisit2, monthlyVisit3};
    }

//Mutators - Setters

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setMonthlyVisits(int monthlyVisit1, int monthlyVisit2, int monthlyVisit3) {
        this.monthlyVisit1 = monthlyVisit1;
        this.monthlyVisit2 = monthlyVisit2;
        this.monthlyVisit3 = monthlyVisit3;
    }

    //print
    public void print() {
        System.out.print(
                getMemberID() + "\t" +
                        "First Name: " + getFirstName() + "\t" +
                        "Last Name: " + getLastName() + "\t" +
                        "Email: " + getEmail() + "\t" +
                        "Age: " + getAge() + "\t" +
                        "Monthly Visits: " +
                        Arrays.toString(getMonthlyVisits())
                );
                System.out.println();
    }
}
