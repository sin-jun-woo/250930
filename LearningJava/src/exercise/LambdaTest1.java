package exercise;

public class LambdaTest1 {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {

        // --- 람다 표현식: 파라미터가 하나일 때 ---
        // MultipleNum은 int 하나를 받아 int를 반환하는 calculate 메소드를 가진 함수형 인터페이스입니다.

        // 가장 기본적인 람다 표현식입니다. (파라미터) -> { 실행문 }
        // 파라미터가 하나일 때는 소괄호 ()를 생략할 수 있습니다. (예: x -> x * 1)
        MultipleNum multipleNum1 = (x) -> x * 1;

        // 파라미터 이름은 자유롭게 정할 수 있습니다. (여기서는 'i' 사용)
        MultipleNum multipleNum2 = (i) -> i * 2;

        // 실행문이 여러 줄이거나 return 키워드를 명시적으로 사용해야 할 경우, 중괄호 {}로 감싸줍니다.
        MultipleNum multipleNum3 = (x) -> {
            return x * 3;
        };

        // 파라미터의 타입을 명시적으로 선언할 수도 있습니다. (예: int myInt)
        MultipleNum multipleNum4 = (int myInt) -> {
            return myInt * 4;
        };

        // 위에서 정의한 람다 표현식들을 각각 실행하고 결과를 출력합니다.
        System.out.println(multipleNum1.calculate(5));
        System.out.println(multipleNum2.calculate(5));
        System.out.println(multipleNum3.calculate(5));
        System.out.println(multipleNum4.calculate(5));

        // --- 람다 표현식: 파라미터가 여러 개일 때 ---
        // StringNum은 String과 int 두 개를 받아 아무것도 반환하지 않는(void) printString 메소드를 가진 함수형 인터페이스입니다.

        // 파라미터가 여러 개일 때는 소괄호 ()를 생략할 수 없습니다.
        // 이 람다는 파라미터 y를 사용하지 않고 x만 출력합니다.
        StringNum stringNum1 = (x, y) -> System.out.println("StringNum1 : " + x);

        // 실행문이 여러 줄일 경우 중괄호 {}로 감싸줍니다.
        // for문을 사용하여 문자열 x를 y번 반복 출력합니다.
        StringNum stringNum2 = (x, y) -> {
            for(int i = 0; i < y; i++) {
                System.out.println("StringNum2 : " + x);
            }
        };

        // 파라미터들의 타입을 명시적으로 선언할 수도 있습니다.
        // StringBuilder를 사용하여 문자열을 y번 반복해서 붙인 후 한 번에 출력합니다.
        StringNum stringNum3 = (String x, int y) -> {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < y; i++) {
                sb.append(x);
            }
            System.out.println("StringNum3 : " + sb.toString());
        };

        // 위에서 정의한 람다 표현식들을 각각 실행합니다.
        stringNum1.printString("Hello", 5);
        stringNum2.printString("Hello", 5);
        stringNum3.printString("Hello", 5);

    }
}
