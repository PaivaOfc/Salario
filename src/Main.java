import entities.Salario;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Salario salario = new Salario();

    IO.print("Name: ");
    salario.name = sc.nextLine();
    IO.print("Gross salary: ");
    salario.grossSalary = sc.nextDouble();
    IO.print("Tax: ");
    salario.tax = sc.nextDouble();

    IO.println("\nEmployee: " + salario.name + ", $ " + String.format("%.2f",salario.NetSalary()));

    IO.print("\nWhit percentage to increase salary?: ");
    Double percentage = sc.nextDouble();
    salario.IncreaseSalary(percentage);

    IO.println("\nUpdate data: " + salario.name + ", $ " + String.format("%.2f",salario.NetSalary()));
    sc.close();
}
