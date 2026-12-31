package org.task1;

import java.util.ArrayList;

public class Member_Roster {
    // ArrayList to store member records
    private ArrayList<Member> members;

    // Constructor
    public Member_Roster() {
        members = new ArrayList<>();
    }

    // B3(a). Add a member to the roster
    public void add(String memberID,
                    String firstName,
                    String lastName,
                    String email,
                    int age,
                    int monthlyVisit1,
                    int monthlyVisit2,
                    int monthlyVisit3) {

        int[] visits = {
                monthlyVisit1,
                monthlyVisit2,
                monthlyVisit3
        };
        Member newMember = new Member(
                memberID,
                firstName,
                lastName,
                email,
                age,
                monthlyVisit1,
                monthlyVisit2,
                monthlyVisit3
        );
        members.add(newMember);
    }

    // B3(b). Remove a member using member ID
    public void remove(String memberID) {
        boolean found = false;
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberID().equals(memberID)) {
                    members.remove(i);
                    found = true;
                System.out.println(
                        "Member ID " + memberID + " has been successfully removed."
                );
                break;
            }
        }
        if (!found) {
            System.out.println(
                    "Error: Member ID " + memberID + " was not found in the roster."
            );
        }
    }

    // B3(c). Print all members in the roster
    public void print_all() {
        System.out.println("\n========== MEMBER ROSTER ==========");
        for (Member member : members) {
            member.print();
        }
        System.out.println("===================================\n");
    }

    // B3(d). Calculate and print average monthly visits
    public void print_average_monthly_visits(String memberID) {
        boolean found = false;
        for (Member member : members) {
            if (member.getMemberID().equals(memberID)) {
                int[] visits = member.getMonthlyVisits();
                int totalVisits = 0;
                for (int visit : visits) {
                    totalVisits += visit;
                }
                double average = (double) totalVisits / visits.length;
                System.out.printf(
                        "Member ID: %s | Name: %s %s | " + "Average Monthly Visits: %.2f%n",
                        member.getMemberID(),
                        member.getFirstName(),
                        member.getLastName(),
                        average
                );
                found = true;
                break;
            }
        }
            if (!found) {
                System.out.println(
                        "Member ID " + memberID + " was not found."
                );
            }
    }

    // B3(e). Identify invalid email addresses
    public void print_invalid_emails() {
        System.out.println("\n========== INVALID EMAIL ADDRESSES ==========");
        boolean invalidFound = false;
        for (Member member : members) {
            String email = member.getEmail();
            if (email == null ||
                    email.contains(" ") ||
                    !email.contains("@") ||
                    !email.contains(".")) {
                System.out.println(
                        "Member ID: " + member.getMemberID() +
                                " | Name: " + member.getFirstName() +
                                " " + member.getLastName() +
                                " | Invalid Email: " + email
                );
                invalidFound = true;
            }
        }
            if (!invalidFound) {
                System.out.println("No invalid email addresses found.");
            }
        System.out.println("=============================================\n");
    }
}

