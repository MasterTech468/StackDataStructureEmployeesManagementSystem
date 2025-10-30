package stackdatastructureapplication.Worker;
public class Worker {
  private String name;
  private  double Salary;  

    public Worker() {
    }

    public Worker(String name, double Salary) {
        this.name = name;
        this.Salary = Salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double Salary) {
        this.Salary = Salary;
    }
    
}
