package com.mycompany.registration;

import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {
      Login login = new Login();
      Scanner scanner = new Scanner(System.in);
      
      //registration process
        System.out.println("Register.........");
        System.out.println("Enter your first name: ");
        login.firstName = scanner.next();
        System.out.println("Enter your last name: ");
        login.lastName = scanner.next();
        System.out.println("Enter Username: ");
        login.userName = scanner.next();
        System.out.println("Enter pasword: ");
        login.password = scanner.next();
        System.out.println("Enter cellphone number: ");
        login.cellPhone = scanner.next();
        System.out.println(login.registerUser());
        
      //ensure valid username and password
      while (!login.checkUserName() || !login.checkPasswordComplexity()){
        System.out.println("Try to register again!!!1");
         System.out.println("Enter your first name: ");
        login.firstName = scanner.next();
        System.out.println("Enter your last name: ");
        login.lastName = scanner.next();
        System.out.println("Enter Username: ");
        login.userName = scanner.next();
        System.out.println("Enter pasword: ");
        login.password = scanner.next();
        System.out.println("Enter cellphone number: ");
        login.cellPhone = scanner.next();
        System.out.println(login.registerUser());
        
    }
      //login process
       System.out.println("Enter Username: ");
        login.userName = scanner.next();
        System.out.println("Enter pasword: ");
        login.password = scanner.next();
        System.out.println("Enter cellphone number: ");
        login.cellPhone = scanner.next();
        System.out.println(login.returnLoginStatus());
      
        while (!login.loginUser()){
        System.out.println("Try to login again.........");
        System.out.println("Enter Username: ");
        login.enteredUser = scanner.next();
        System.out.println("Enter pasword: ");
        login.enteredPass = scanner.next();
        System.out.println("Enter cellphone number: ");
        login.enteredCell = scanner.next();
            System.out.println(login.returnLoginStatus());
        }
      
      
      
      
    }
}
