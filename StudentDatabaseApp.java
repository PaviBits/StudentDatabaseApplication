import java.util.Scanner;
import java.util.ArrayList;
public class StudentDatabaseApp{
  public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    ArrayList<student>students=new ArrayList<>();
    System.out.println("WELCOME TO STUDENT DATABASE APPLICATION!!");
    while(true){
        System.out.println("\n======STUDENT DATABASE MENU======");
        System.out.println("ADD STUDENT");
        System.out.println("VIEW ALL STUDENTS");
        System.out.println("EXIT");
        System.out.println("ENTER YOUR CHOICE");
        int choice=scan.nextInt();
        scan.nextLine();
        switch(choice){
            case 1:
                  System.out.println("ENTER STUDENT ID:");
                  int id=scan.nextInt();
                  scan.nextLine();
            
                  System.out.println("ENTER STUDENT NAME:");
                  String name=scan.nextLine();
                  scan.nextLine();
            
                  System.out.println("ENTER COURSE:");
                  String course=scan.nextLine();
                  scan.nextLine();
                  student s=new student(id,name,course);
                  students.add(s);
                  System.out.println("STUDENTS ADDED SUCCESSFULLY");
                  break;
            case 2:
                if(students.isEmpty()){
                    System.out.println("NO STUDENTS TO DISPLAY");
                } 
                else{
                    System.out.println("\n STUDENTS LIST:");
                    System.out.printf("%-6s %-15s %-20s\n","ID","NAME","COURSE");
                    for(student student:students){
                        student.displayInfo();
                    }
                }  
                break;
            case 3:
                System.out.println("ENTER STUDENT ID TO UPDATE:");
                int updateId=scan.nextInt();
                scan.nextLine();
                for(student student:students){
                   if(student.getId()== updateId){
                     System.out.println("ENTER NEW NAME:");
                     student.setName(scan.nextLine());
                     System.out.println("ENTER NEW COURSE:");
                     student.setCourse(scan.nextLine());
                     System.out.println("STUDENT DETAILS UPDATED SUCCESSFULLY");
                     break;
                   }
                } 
                break;
            case 4:
                System.out.println("ENTER STUDENT ID TO DELETE DETAILS:");
                int deleteId=scan.nextInt();  
                scan.nextLine();
                for(student student:students){
                   if(student.getId()== deleteId){
                    students.remove(student);
                     System.out.println("DELETED SUCCESSFULLY");
                    break;
                   }
                }
                break;

            case 5:
                System.out.println("EXITING PROGRAM.GOODBYE!");
                scan.close();
                return;
                default:
                System.out.println("INVALID CHOICE.TRY AGAIN.");
        }

    }
  }
}