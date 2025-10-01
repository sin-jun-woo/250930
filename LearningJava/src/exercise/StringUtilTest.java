package exercise;

// 이 클래스는 StringUtils 유틸리티 클래스의 기능들을 테스트하기 위한 클래스입니다.
public class StringUtilTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {

        // 테스트에 사용할 문자열 변수를 선언하고 "Hello, World!"로 초기화합니다.
        String str = "Hello, World!";
        // 테스트에 사용할 문자 변수를 선언하고 'o'로 초기화합니다.
        char target = 'o';

        // --- 1. 문자열이 비어 있는지 확인 ---
        // StringUtils 클래스의 static 메소드인 isEmpty를 호출하여 str이 비어있는지 확인합니다.
        // str은 "Hello, World!"이므로 false가 반환됩니다.
        boolean isEmpty = StringUtils.isEmpty(str);
        // 확인 결과를 콘솔에 출력합니다.
        System.out.println("str이 비어있는지? : " + isEmpty);

        // --- 2. 문자열을 반대로 뒤집기 ---
        // StringUtils 클래스의 static 메소드인 reverse를 호출하여 str을 뒤집습니다.
        // 결과는 "!dlroW ,olleH"가 됩니다.
        String str2 = StringUtils.reverse(str);
        // 뒤집힌 문자열을 콘솔에 출력합니다.
        System.out.println("뒤집은 문자열 : " + str2);

        // --- 3. 주어진 문자열에서 특정 문자의 개수 세기 ---
        // StringUtils의 정적 중첩 클래스인 CharChecker의 static 메소드 countChar를 호출합니다.
        // str("Hello, World!")에서 target('o') 문자의 개수를 셉니다. 결과는 2가 됩니다.
        int countChar = StringUtils.CharChecker.countChar(str, target);
        // 계산된 문자 개수를 콘솔에 출력합니다.
        System.out.println("'o'는 몇개가 있을까? : " + countChar);

        // --- 4. 주어진 문자열에 특정 문자가 있는지 확인 ---
        // StringUtils.CharChecker의 static 메소드 containsChar를 호출합니다.
        // str에 target('o')이 포함되어 있는지 확인합니다. 결과는 true가 됩니다.
        boolean containChar = StringUtils.CharChecker.containsChar(str, target);
        // 확인 결과를 콘솔에 출력합니다.
        System.out.println("'o'가 있는지 확인 : " + containChar);
    }
}
