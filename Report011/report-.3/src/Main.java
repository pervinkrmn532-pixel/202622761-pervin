import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        int[][] a = new int[2][2];
        int[][] result = new int[4][4];
        Scanner sc = new Scanner(System.in);

        System.out.println("2x2 행렬을 입력하세요 (4개의 정수) :");
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                a[row][col] = sc.nextInt();
            }
        }

        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                result[row][col]         = a[row][col];       // 1배 (왼쪽 위)
                result[row][col + 2]     = a[row][col] * 2;   // 2배 (오른쪽 위)
                result[row + 2][col]     = a[row][col] * 3;   // 3배 (왼쪽 아래)
                result[row + 2][col + 2] = a[row][col] * 4;   // 4배 (오른쪽 아래)
            }
        }

        System.out.println("\n최종 4x4 행렬 :");
        for (int row = 0; row < result.length; row++) {
            for (int col = 0; col < result[row].length; col++) {
                System.out.printf("%4d", result[row][col]);
            }
            System.out.println();
        }
    }
}