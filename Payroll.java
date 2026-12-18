package MiniProjects;

class Address {
    private String streetName;
    private String cityName;
    private String stateName;
    private int pincode;

    public Address() {}

    public Address(String streetName, String cityName, String stateName, int pincode) {
        this.streetName = streetName;
        this.cityName = cityName;
        this.stateName = stateName;
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return streetName + ", " + cityName + ", " + stateName + " - " + pincode;
    }
}

class SalaryStructure {
    private double basicPay;
    private double hraPercentage;
    private double specialAllowance;
    private final int professionalTax = 200;

    public SalaryStructure() {}

    public SalaryStructure(double basicPay, double hraPercentage, double specialAllowance) {
        this.basicPay = basicPay;
        this.hraPercentage = hraPercentage;
        this.specialAllowance = specialAllowance;
    }

    public double getHra() {
        return (hraPercentage / 100.0) * basicPay;
    }

    public double getPfContribution() {
        return 0.12 * basicPay;
    }

    public double getNetMonthlyPay() {
        double grossPay = basicPay + getHra() + specialAllowance;
        double deductions = getPfContribution() + professionalTax;
        return grossPay - deductions;
    }

    @Override
    public String toString() {
        return "Basic: ₹" + basicPay +
                ", HRA (" + hraPercentage + "%): ₹" + getHra() +
                ", Special Allowance: ₹" + specialAllowance +
                ", PF Deduction: ₹" + getPfContribution() +
                ", Net Monthly Pay: ₹" + getNetMonthlyPay();
    }
}

class Employee {
    private int empId;
    private String empName;
    private String department;
    private final SalaryStructure salary;
    private final Address address;

    // Pass composed objects into the constructor
    public Employee(int empId, String empName, String department, SalaryStructure salary, Address address) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
        this.address = address;
    }

    public void printPaySlip() {
        System.out.println("=== Pay Slip ===");
        System.out.println("ID: " + empId + " | Name: " + empName + " | Dept: " + department);
        System.out.println("Address: " + address);
        System.out.println("Salary Breakdown -> " + salary);
    }
}

public class payrollSystem {
    public static void main(String[] args) {
        Address a1 = new Address("Ghodbunder Road", "Lexington Tower, Thane", "Maharashtra", 400615);
        SalaryStructure s1 = new SalaryStructure(56100.00, 12, 15000.00);

        // Inject a1 and s1 into Employee
        Employee e1 = new Employee(101, "Amarendra", "SDG", s1, a1);

        e1.printPaySlip();
    }
}
