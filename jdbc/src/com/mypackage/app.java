package com.mypackage;
import java.util.*;
public class app {
    public static void main(String[] args) {
        employeeDao dao = new employeeDao();
        Scanner sc = new Scanner(System.in);
        dao.createTable();
        while(true){
            System.out.println("****Employee Management****");
            System.out.println("Enter your Choice \n What you want to do from the following:  \n 1.Insert Data in Table \n 2.View \n 3.Update \n 4.Delete");
            System.out.println("Enter your choice");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    Employee emp = new Employee();
                    System.out.println("So you want to enter new data in database you have to give  me ");
                    System.out.print(" Enter ID = ");
                    emp.setId(sc.nextInt());
                    sc.nextLine(); 

                    System.out.print("Enter Name = ");
                    emp.setName(sc.nextLine());

                    System.out.print("Enter EmailId = ");
                    emp.setEmail(sc.nextLine());

                    System.out.print("Enter Salary = ");
                    emp.setSalary(sc.nextDouble());
                    dao.insert(emp);
                    break;
                case 2:
                    dao.readAll();
                    break;
                case 3:
                    Employee epm = new Employee();
                    System.out.println("Enter  values for updation");
                    System.out.print(" Enter ID = ");
                    epm.setId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter Name = ");
                    epm.setName(sc.nextLine());
                    System.out.print("Enter EmailId = ");
                    epm.setEmail(sc.nextLine());
                    System.out.print("Enter Salary = ");
                    epm.setSalary(sc.nextDouble());
                    dao.update(epm);
                    break;
                case 4:
                    System.out.println("Enter id to delete");
                    dao.delete(sc.nextInt());
                    break;
                case 5:
                    System.out.println("I hope you liked my program \n Have a good day \n bye bye ");
                    System.exit(0);

            }
        }
    }
}

