import java.util.Scanner;

public class Main- {
    public static void main(String[] args) {
        String[] morse = {
                ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
                ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
                "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."
        };   // A ~ Z 순서

        Scanner sc = new Scanner(System.in);
        System.out.print("영어 문장을 입력하세요 : ");
        String text = sc.nextLine().toUpperCase();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result.append(morse[ch - 'A']).append(' ');
            } else if (ch == ' ') {
                result.append("/ ");      // 단어 구분
            }
        }
        System.out.println("모스 부호 : " + result.toString().trim());
    }
}