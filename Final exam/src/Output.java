import java.util.Locale;

public class Output {
    static void printReport(Department[] departments, Employee[][] staff) {
        System.out.println("\n월 급여 명세서 (단위: 원)");
        for (int i = 0; i < departments.length; i++) {
            printDepartment(departments[i], staff[i]);
        }
    }

    private static void printDepartment(Department department, Employee[] team) {
        System.out.printf("%n[%s부] %d명 | 실 지급액 내림차순%n", department.label, team.length);
        System.out.println("이름   호봉 |    기본급 | 부서수당 |    식대 |  교통비 |    급여액 |   저축액 |    지급액 |     세금 | 실 지급액");
        for (Employee employee : team) {
            printEmployee(department, employee);
        }
        System.out.printf(Locale.KOREA, "부서별 평균 실지급액: %,.2f원%n", Payroll.averageNetPay(team));
    }

    private static void printEmployee(Department department, Employee employee) {
        System.out.printf(Locale.KOREA,
                "%s  %c   | %,9d | %,8d | %,7d | %,7d | %,9d | %,8d | %,9d | %,8d | %,9d%n",
                employee.name, employee.grade, employee.basePay, department.allowance, Payroll.MEAL,
                department.transport, employee.grossPay, employee.savings, employee.payBeforeTax,
                employee.tax, employee.netPay);
    }
}