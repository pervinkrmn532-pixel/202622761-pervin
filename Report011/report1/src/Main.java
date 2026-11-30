import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] days = {"월", "화", "수", "목", "금"};
        String[][] table = new String[6][5];   // 행: 교시(6), 열: 요일(5)
        Scanner sc = new Scanner(System.in);

        System.out.println("시간표 입력 (종료: 요일에 0 입력)");
        while (true) {
            System.out.print("요일 (1:월 2:화 3:수 4:목 5:금, 종료 0) : ");
            int day = sc.nextInt();
            if (day == 0) break;
            System.out.print("교시 (1~6) : ");
            int period = sc.nextInt();
            if (day < 1 || day > 5 || period < 1 || period > 6) {
                System.out.println("잘못된 입력입니다. 다시 입력하세요.");
                continue;
            }
            System.out.print("수업명 : ");
            String name = sc.next();

            if (table[period - 1][day - 1] != null) {   // 중복 체크
                System.out.println("이미 [" + table[period - 1][day - 1]
                        + "] 수업이 있습니다. 다른 시간을 선택하세요.");
            } else {
                table[period - 1][day - 1] = name;
            }
        }

        System.out.println("\n===== 이번 학기 시간표 =====");
        System.out.printf("%-6s", "");
        for (String d : days) System.out.printf("%-10s", d);
        System.out.println();
        for (int row = 0; row < table.length; row++) {
            System.out.printf("%-6s", (row + 1) + "교시");
            for (int col = 0; col < table[row].length; col++) {
                System.out.printf("%-10s", table[row][col] == null ? "-" : table[row][col]);
            }
            System.out.println();
        }
    }
}