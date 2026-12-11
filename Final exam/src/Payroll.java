public class Payroll {
    static final int MEAL = 200000;
    private static final int[] BASE_PAY = {2450000, 2880000, 3300000, 4120000, 5450000};

    static void calculateDepartment(Department department, Employee[] team) {
        for (Employee employee : team) {
            employee.basePay = BASE_PAY[employee.grade - '1'];
            employee.grossPay = employee.basePay + department.allowance + MEAL + department.transport;
            employee.payBeforeTax = employee.grossPay - employee.savings;
            employee.tax = calculateTax(employee.payBeforeTax, department);
            employee.netPay = employee.payBeforeTax - employee.tax;
        }
    }

    static int calculateTax(int payBeforeTax, Department department) {
        // 세율은 지급액으로 정하고, 면세 항목은 과세 대상에서 제외한다.
        int ratePerThousand;
        if (payBeforeTax < 3000000) {
            ratePerThousand = 44;
        } else if (payBeforeTax < 4000000) {
            ratePerThousand = 62;
        } else {
            ratePerThousand = 86;
        }

        int taxablePay = payBeforeTax - MEAL;
        if (department == Department.DEVELOPMENT) {
            taxablePay -= department.allowance;
        }
        long taxInWon = (long) taxablePay * ratePerThousand / 1000;
        return (int) (taxInWon / 100 * 100);
    }

    static void sortByNetPay(Employee[] team) {
        for (int end = team.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (team[i].netPay < team[i + 1].netPay) {
                    Employee temp = team[i];
                    team[i] = team[i + 1];
                    team[i + 1] = temp;
                }
            }
        }
    }

    static double averageNetPay(Employee[] team) {
        long total = 0;
        for (Employee employee : team) {
            total += employee.netPay;
        }
        return team.length == 0 ? 0.0 : (double) total / team.length;
    }
}