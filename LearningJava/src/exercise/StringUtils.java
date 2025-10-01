package exercise;

// 문자열 관련 유용한 기능들을 모아놓은 유틸리티 클래스입니다.
// 모든 메소드가 static으로 선언되어 있어, 객체 생성 없이 바로 사용할 수 있습니다.
public class StringUtils {

    // 주어진 문자열(str)이 비어있는지 확인하는 static 메소드입니다.
    public static boolean isEmpty(String str) {
        // 문자열이 null이거나, 내용이 없는 빈 문자열("")일 경우 true를 반환합니다.
        if(str == null || str.isEmpty()) {
            return true;
        } else {
            // 그 외의 경우(문자열에 내용이 있는 경우) false를 반환합니다.
            return false;
        }
    }

    // 주어진 문자열(str)을 거꾸로 뒤집는 static 메소드입니다.
    public static String reverse(String str) {
        // StringBuilder는 문자열을 더할 때마다 새로운 객체를 만들지 않고,
        // 기존 객체 내부의 문자 배열을 변경하여 효율적입니다.
        StringBuilder sb = new StringBuilder();

        // for 반복문을 사용하여 문자열의 마지막 문자부터 첫 번째 문자까지 역순으로 순회합니다.
        // str.length() - 1은 마지막 문자의 인덱스입니다.
        for(int i = str.length() - 1; i >= 0; i--) {
            // charAt(i)로 i번째 문자를 가져와 StringBuilder에 추가합니다.
            sb.append(str.charAt(i));
        }

        // StringBuilder에 만들어진 문자열을 최종적으로 String 객체로 변환하여 반환합니다.
        return sb.toString();
    }

    // 문자(char)와 관련된 검사 기능들을 그룹화하기 위한 정적 중첩 클래스(Static Nested Class)입니다.
    // StringUtils.CharChecker.메소드이름() 형태로 호출할 수 있습니다.
    public static class CharChecker {
        // 주어진 문자열(str)에서 특정 문자(target)가 몇 개 포함되어 있는지 세는 static 메소드입니다.
        public static int countChar(String str, char target) {
            // 문자의 개수를 저장할 변수를 0으로 초기화합니다.
            int count = 0;
            // for 반복문으로 문자열의 첫 번째부터 마지막 문자까지 순회합니다.
            for(int i = 0; i < str.length(); i++) {
                // 만약 현재 문자가 찾으려는 문자(target)와 같다면,
                if(str.charAt(i) == target) {
                    // count를 1 증가시킵니다.
                    count++;
                }
            }

            // 최종적으로 계산된 개수를 반환합니다.
            return count;
        }

        // 주어진 문자열(str)에 특정 문자(target)가 포함되어 있는지 확인하는 static 메소드입니다.
        public static boolean containsChar(String str, char target) {
            // 위에서 만든 countChar 메소드를 재사용합니다.
            // 문자의 개수가 1개 이상이면 true를, 그렇지 않으면(0개이면) false를 반환합니다.
            return countChar(str, target) >= 1;
        }
    }

}
