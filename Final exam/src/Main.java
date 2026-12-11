import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Department[] departments = Department.values();
        // 부서 순서: 영업, 개발, 생산, 총무. 행마다 실제 인원만큼 저장한다.
        Employee[][] staff = {
                {new Employee("김민준", '1'), new Employee("박서윤", '3'), new Employee("이준호", '5')},
                {new Employee("최지우", '2'), new Employee("정도현", '4'), new Employee("한수빈", '1')},
                {new Employee("윤하늘", '3'), new Employee("장유진", '2')},
                {new Employee("임서진", '4'), new Employee("오민서", '1')}
        };

        try (Scanner keyboard = new Scanner(System.in)) {
            if (!InputData.readSavings(keyboard, departments, staff)) {
                System.out.println("입력이 종료되어 급여 계산을 중단합니다.");
                return;
            }
        }
        for (int i = 0; i < staff.length; i++) {
            Payroll.calculateDepartment(departments[i], staff[i]);
            Payroll.sortByNetPay(staff[i]);
        }
        Output.printReport(departments, staff);
    }
}