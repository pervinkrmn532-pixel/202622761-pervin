import java.util.Scanner;

public class InputData {
    static final int MAX_SAVINGS = 500000;

    static boolean readSavings(Scanner keyboard, Department[] departments, Employee[][] staff) {
        System.out.println("월 저축액을 원 단위 정수로 입력하세요 (0 ~ 500,000).");
        for (int i = 0; i < staff.length; i++) {
            System.out.println("\n[" + departments[i].label + "부]");
            for (Employee employee : staff[i]) {
                int amount = readAmount(keyboard, employee.name);
                if (amount < 0) {
                    return false;
                }
                employee.savings = amount;
            }
        }
        return true;
    }

    private static int readAmount(Scanner keyboard, String name) {
        while (true) {
            System.out.print(name + " 저축액: ");
            if (!keyboard.hasNextLine()) {
                return -1;
            }
            try {
                int amount = Integer.parseInt(keyboard.nextLine().trim());
                if (amount >= 0 && amount <= MAX_SAVINGS) {
                    return amount;
                }
            } catch (NumberFormatException e) {
                // 숫자가 아닌 입력도 아래에서 다시 안내한다.
            }
            System.out.println("0부터 500000까지 쉼표 없이 입력하세요.");
        }
    }
}