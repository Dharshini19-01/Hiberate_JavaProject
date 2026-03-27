package com.hibernate.crud.util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.enums.Gender;
import com.hibernate.crud.enums.PetType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {

    public static void menus(){
        System.out.println("WELCOME TO PET SHOP");
        System.out.println("1.Save owner");
        System.out.println("2.Find owner");
        System.out.println("3.Update Pet details");
        System.out.println("4.Delete owner");
        System.out.println("5.Find All owner");
    }
    public static int getInput(Scanner sc){
        System.out.println("Enter Your choice:");
        int option =sc.nextInt();
        if(option==1 || option==2|| option==3|| option==4|| option==5){
            return option;
        }else{
            return getInput(sc);
        }
    }


    public static boolean wantToContinue(Scanner sc){
        System.out.println("Y TO CONTINUE /  N TO EXIT");
//        String option=sc.nextLine().toUpperCase();
//        if(option == "Y" ){
//            return true;
//        }
//        else if(option == "N"){
//            return false;
//        }
//        else{
//            return wantToContinue(sc);
//        }
        char option=sc.next().toUpperCase().charAt(0);
        return option=='Y';
//
    }
    public static OwnerDTO getOwner(Scanner sc ){
        OwnerDTO ownerDTO =new OwnerDTO();

        System.out.println("Enter Owner ID : ");
        int ownerId=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter First Name : ");
        String firstName=sc.nextLine();

        System.out.println("Enter Last Name : ");
        String lastName=sc.nextLine();

        System.out.println("Enter the Gender : "+ Arrays.asList(Gender.values()));
        String gender=sc.nextLine().toUpperCase();

        System.out.println("Enter City: ");
        String city=sc.nextLine();

        System.out.println("Enter State : ");
        String state=sc.nextLine();

        System.out.println("Enter Mobile Number : ");
        String mobileNumber=sc.nextLine();

        System.out.println("Enter Email ID : ");
        String emailId=sc.nextLine();

        System.out.println("Enter Pet ID : ");
        int petId=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Pet Name : ");
        String petName=sc.nextLine();

        System.out.println("Enter Pet DOB : ");
        String petBirthDate=sc.nextLine();

        System.out.println("Enter Pet Gender : " + Arrays.asList(Gender.values()));
        String petGender=sc.nextLine().toUpperCase();

        System.out.println("Enter Pet Type : " + Arrays.asList(PetType.values()));
        String petType=sc.nextLine().toUpperCase();

        try{
            ownerDTO.setId(ownerId);
            ownerDTO.setFirstName(firstName);
            ownerDTO.setLastName(lastName);
            ownerDTO.setGender(Gender.valueOf(gender));
            ownerDTO.setCity(city);
            ownerDTO.setState(state);
            ownerDTO.setMobileNumber(mobileNumber);
            ownerDTO.setEmailId(emailId);
            ownerDTO.setPetId(petId);
            ownerDTO.setPetName(petName);
            ownerDTO.setPetGender(Gender.valueOf(petGender));
            ownerDTO.setPetBirthDate(convertDate(petBirthDate));
            ownerDTO.setPetType(PetType.valueOf(petType));
            return ownerDTO;
        }catch (Exception e){
            System.out.println("Enter Valid Details"+e.getMessage());
            return getOwner(sc);
        }

    }

    public static LocalDate convertDate(String petBirthDate){
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(petBirthDate,format);
    }

    public static int getownerId(Scanner sc) {
        System.out.println("Enter the ownerID");
        int ownerId=sc.nextInt();
        if(ownerId<1){
            return getownerId(sc);
        }else{
            return ownerId;
        }
    }

    public static String getpetName(Scanner sc) {
        System.out.println("Enter pet name:");
        sc.nextLine();
        return sc.nextLine();
    }
}