public class Employee {
    // 초기 자료와 키보드 입력
    final String name;
    final char grade;
    int savings;

    // 급여 계산 결과 (단위: 원)
    int basePay;
    int grossPay;
    int payBeforeTax;
    int tax;
    int netPay;

    Employee(String name, char grade) {
        this.name = name;
        this.grade = grade;
    }
}