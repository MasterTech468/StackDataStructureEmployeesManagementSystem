
package stackdatastructureapplication;

import java.util.Scanner;
import java.util.Stack;
import stackdatastructureapplication.Worker.Worker;

public class StackDataStructureApplication {
    private static Scanner kb = new Scanner(System.in);
    public static int displayOptions(){
        System.out.println("PRESS 999 TO EXIT\n"
                + "1.Add Employees"
                + "\n2.Display all Employees"
                + "\n3.Search for Employee"
                + "\n4.Retrench Employee (LIFO principle)"
                + "\n5.Retrench All Employees");
        int UserInput = kb.nextInt();
        
        return UserInput;
    }
    public static Worker createEmployee(){
        System.out.println("Enter Name: ");
        String name = kb.next();
        System.out.println("Enter "+name+"\'s Salary: ");
        double Salary  = kb.nextDouble();
        
        Worker w = new Worker(name,Salary);
        return  w;
    }
    public static void main(String[] args) {
       
       Stack <Worker> workers = new Stack<Worker>();
       int Options = displayOptions();
       Worker workerInfo;
       String Name;
       String data = "";
       double Salary;
       while(Options!=999){
       switch(Options){
           case 1: //add employee
               try{
               workerInfo = createEmployee();
               workers.add(workerInfo);
               }catch(Exception e){
                   System.out.println("worker couldnt be Added"+e.getMessage());
               }
            break;
           case 2://display all
               
               for(Worker a: workers){
                    Name = a.getName();
                    Salary = a.getSalary();
                    data += "Name: "+Name+"\t Salary: "+Salary+"";
                        
               }
               System.out.println(data);
               
            break;
           case 3://search 
              
             Worker target = createEmployee();
             boolean found = false;

             for (Worker w : workers) {
             if (w.getName().equals(target.getName()) && w.getSalary() == target.getSalary()) {
              found = true;
               break;
               }
             }

             if (found) {
               System.out.println("Worker Found!!");
              } else {
              System.err.println("Worker Not Found");
               } 
             /*
             workers.search(target); could be used but it is not efficient and a bit complicated
             */
            break;
           case 4 :
               try{
               System.out.println("The worker to be Retrenched is"+workers.peek());
               System.out.println("The Worker is Retrenched Successfully"+workers.pop());
               }catch(Exception e){
                   System.out.println("worker couldnt be retrenched"+e.getMessage());
               }
            break;
           case 5:
               System.err.println("You are about to retrench all employees Are you sure you want to do this [Y/n]");
               char userOption = Character.toLowerCase(kb.next().charAt(0));
               if(userOption == 'y'){workers.clear();}
               else{break;}
            break;      
       }
       Options = displayOptions();
       }
       
      
    }
    
}
