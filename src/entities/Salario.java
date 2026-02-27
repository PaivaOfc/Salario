package entities;

public class Salario {
    public String name;
    public Double grossSalary;
    public Double tax;

    public Double NetSalary() {
        return (grossSalary-tax);
    }

    public void IncreaseSalary(Double porcentage) {
        this.grossSalary = this.grossSalary + ((this.grossSalary*porcentage)/100);
    }
}
