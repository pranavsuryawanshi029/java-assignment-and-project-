// Q22. Employee Payroll System using interfaces and runtime polymorphism.
interface Payroll {
    double calculateSalary();
    double calculateTax();
    double calculateNetSalary();
}

class PermanentEmployee implements Payroll {
    String name;
    double basic, hra, da;

    PermanentEmployee(String name, double basic, double hra, double da) {
        this.name = name;
        this.basic = basic;
        this.hra = hra;
        this.da = da;
    }

    public double calculateSalary() { return basic + hra + da; }
    public double calculateTax()    { return calculateSalary() * 0.10; }   // 10% tax
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

class ContractEmployee implements Payroll {
    String name;
    double contractAmount;

    ContractEmployee(String name, double contractAmount) {
        this.name = name;
        this.contractAmount = contractAmount;
    }

    public double calculateSalary() { return contractAmount; }
    public double calculateTax()    { return contractAmount * 0.05; }      // 5% tax
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

class PartTimeEmployee implements Payroll {
    String name;
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int hoursWorked, double hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculateSalary() { return hoursWorked * hourlyRate; }
    public double calculateTax()    { return 0; }                          // no tax
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

public class Assignment22 {
    static void show(String type, String name, Payroll p) {
        System.out.println("Employee Type : " + type);
        System.out.println("Name          : " + name);
        System.out.println("Gross Salary  : " + p.calculateSalary());
        System.out.println("Tax           : " + p.calculateTax());
        System.out.println("Net Salary    : " + p.calculateNetSalary());
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {
        // Interface reference -> runtime polymorphism
        Payroll p;

        PermanentEmployee pe = new PermanentEmployee("Amit", 30000, 10000, 5000);
        p = pe;
        show("Permanent", pe.name, p);

        ContractEmployee ce = new ContractEmployee("Sneha", 40000);
        p = ce;
        show("Contract", ce.name, p);

        PartTimeEmployee pt = new PartTimeEmployee("Rahul", 80, 250);
        p = pt;
        show("Part Time", pt.name, p);
    }
}
