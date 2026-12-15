package com.joysistvi.s17.discussion;


public class Main {

    // Enum inside the class
    enum Role {
        TRAINEE,
        TRAINER,
        ADMIN
    }

    public static void main(String[] args) {
        // Invoke an enum values



        //Role role = Role.TRAINEE;

        // Loop through an enum
        for (Role role : Role.values()) {
            System.out.println(role);
        }

        //for (Role.values())



        //System.out.println(Day.FRIDAY);
        // AUTHENTICATION
        // AUTHORIZATION

        //int role = 2;



//        if (role == 1) {
//            System.out.println(Role.TRAINEE);
//            // TRAINEE Dashboard
//        } else if (role == 2) {
//            System.out.println(Role.ADMIN);
//        } else if (role == 3) {
//            System.out.println(Role.TRAINER);
//        } else {
//            System.out.println("Invalid Credential.");
//        }

//        switch (role) {
//            case 1:
//                //System.out.println(Role.TRAINEE);
//
//            case 2:
//                //System.out.println(Role.TRAINER);
//                System.out.println("Trainer/Trainee Dashboard");
//                break;
//            case 3:
//                System.out.println(Role.ADMIN);
//                break;
//        }


    }
}
