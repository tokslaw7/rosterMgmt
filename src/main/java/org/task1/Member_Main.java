package org.task1;

public class Member_Main {
    public static void main(String[] args) {
       String[] members = {
                "1,Brian,Davis,Brian.Davis1989@gmail.com,37,26,20,23",
                "2,Jessica,Hendricks,Hendricks1994gmail.com,32,25,22,6",
                "3,Gerald,Rivian,The_drifter2001@yahoocom,25,30,27,2",
                "4,Miranda,Greene,Miranda greene@comcast.net,26,19,16,21",
                "5,Tokunbo,Lawal,tlawal8@wgu.edu,39,25,22,20"
        };

        Member_Roster roster = new Member_Roster();

        //add members to roster
        System.out.println("Adding members to the roster...");

        for (String member : members) {
            String[] data = member.split(",");

            String memberID = data[0];
            String firstName = data[1];
            String lastName = data[2];
            String email = data[3];

            int age = Integer.parseInt(data[4]);

            int monthlyVisit1 = Integer.parseInt(data[5]);
            int monthlyVisit2 = Integer.parseInt(data[6]);
            int monthlyVisit3 = Integer.parseInt(data[7]);

            roster.add(
                    memberID,
                    firstName,
                    lastName,
                    email,
                    age,
                    monthlyVisit1,
                    monthlyVisit2,
                    monthlyVisit3
            );
        }
        System.out.println("All five members Have been added to the roster.");

        //print all
        System.out.println("Printing all members in the roster...");
        roster.print_all();

        //Invalid emails
        System.out.println("Printing invalid emails...");
        roster.print_invalid_emails();

        //Average monthly visits
        System.out.println("Printing average monthly visits for each member...");
        for (String member : members) {
            String[] data = member.split(",");
            String memberID = data[0];
            roster.print_average_monthly_visits(memberID);
        }
        System.out.println("============================================================");

        //Remove member with ID 3
        System.out.println("Removing member with ID 3...");
        roster.remove("3");

        //Attempt to remove member with ID 3 again
        System.out.println("Attempting to remove member with ID 3 again...");
        roster.remove("3");

        System.out.println("Printing all members in the roster after removal...");
        roster.print_all();

        System.out.println("============================================================");
        System.out.println("Member with ID 3 removed.");
    }
}
