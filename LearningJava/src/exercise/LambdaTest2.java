package exercise;

public class LambdaTest2 {
    public static void main(String[] args) {

        // 이 파일은 람다 표현식이 사실상 '익명 내부 클래스(Anonymous Inner Class)'의
        // 축약된 형태(Syntactic Sugar)라는 것을 보여주는 예제입니다.

        // --- 첫 번째 예제: MultipleNum 인터페이스 ---

        // 아래 주석 처리된 코드는 람다 표현식입니다.
//      MultipleNum multipleNum = num -> num * 1;

        // 위 람다 표현식을 익명 내부 클래스로 구현하면 아래와 같습니다.
        // 'new MultipleNum() { ... }' 부분은 이름 없는 클래스를 즉석에서 만들어
        // MultipleNum 인터페이스를 구현하는 코드입니다.
        MultipleNum multipleNum = new MultipleNum() {
            // MultipleNum 인터페이스의 추상 메소드인 calculate를 반드시 구현해야 합니다.
            @Override
            public int calculate(int num) {
                return num * 1;
            }
        };

        // --- 두 번째 예제: StringNum 인터페이스 ---

        // 아래 주석 처리된 코드는 파라미터가 여러 개이고 실행문이 여러 줄인 람다 표현식입니다.
//      StringNum stringNum = (str, num) -> {
//          for (int i = 0; i < num; i++) {
//              System.out.println("StringNum2 : " + str);
//          }
//      };

        // 위 람다 표현식을 익명 내부 클래스로 구현한 코드입니다.
        StringNum stringNum = new StringNum() {
            // StringNum 인터페이스의 추상 메소드인 printString을 구현합니다.
            @Override
            public void printString(String str, int num) {
                for (int i = 0; i < num; i++) {
                    System.out.println("StringNum2 : " + str);
                }
            }
        };
    }
}
