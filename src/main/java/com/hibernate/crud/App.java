package com.hibernate.crud;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.service.OwnerService;
import com.hibernate.crud.service.impl.OwnerServiceImpl;
import com.hibernate.crud.util.InputUtil;

import java.util.List;
import java.util.Scanner;

public class App {
    private OwnerService ownerservice;
    public static void main(String[] args) {
        App app=new App();
        app.run();
    }
    public void run(){
        ownerservice=new OwnerServiceImpl();
        try(Scanner sc=new Scanner(System.in)){
            do{
                InputUtil.menus();
                int options=InputUtil.getInput(sc);
                switch(options){
                    case 1:
                        ownerservice.saveOwner(InputUtil.getOwner(sc));
                        System.out.println("owner save successfully");
                        break;
                    case 2:
                        OwnerDTO ownerDTO=ownerservice.findOwner(InputUtil.getownerId(sc));
                        System.out.println(ownerDTO);
                        break;
                    case 3:
                        int ownerId=InputUtil.getownerId(sc);
                        String petName=InputUtil.getpetName(sc);
                        ownerservice.updatePetDetails(ownerId,petName);
                        System.out.println("updated pet name sucessfully");
                        break;
                    case 4:
                        ownerId=InputUtil.getownerId((sc));
                        ownerservice.deleteOwner(ownerId);
                        System.out.println("owner deleted successfully");
                        break;
                    case 5:
                        List<OwnerDTO> ownerDTOList=ownerservice.findALLOwners();
                        ownerDTOList.forEach(System.out::println);
                        break;
                    default:
                        System.out.println("Not found");

                }
            }while(InputUtil.wantToContinue(sc));

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
