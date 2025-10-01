package exercise;

public class LambdaUseTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // 'MultipleNum' 함수형 인터페이스의 구현체를 람다식으로 정의합니다.
        // 이 람다식은 정수 하나를 받아 10을 곱한 결과를 반환합니다.
        MultipleNum multipleNum = (num) -> num * 10;
        // 또 다른 'MultipleNum'의 구현체를 람다식으로 정의합니다.
        // 이 람다식은 정수 하나를 받아 20을 곱한 결과를 반환합니다.
        MultipleNum multipleNum2 = (num) -> num * 20;

        // printNum 메소드를 호출하면서 위에서 정의한 람다식(multipleNum)을 인자로 전달합니다.
        // 이렇게 람다식을 변수에 담아 전달할 수 있습니다.
        printNum(multipleNum);
        // printNum 메소드를 두 번째 람다식(multipleNum2)을 인자로 전달하여 호출합니다.
        printNum(multipleNum2);

        // 람다식을 변수에 할당하지 않고, 메소드를 호출할 때 인자로 직접 전달할 수도 있습니다.
        // 이 람다식은 정수 하나를 받아 100을 곱한 결과를 반환합니다.
        printNum((x) -> x * 100 );

        // 제네릭 함수형 인터페이스 'GenericLambda'를 사용하는 예제입니다.
        // 타입을 String으로 지정하여, 문자열을 받아 대문자로 바꾸는 람다식을 정의합니다.
        GenericLambda<String> genericLambda1 = (str) -> str.toUpperCase();
        // 타입을 Integer로 지정하여, 정수를 받아 2를 곱하는 람다식을 정의합니다.
        GenericLambda<Integer> genericLambda2 = (num) -> num * 2;
        // 타입을 Boolean으로 지정하여, boolean 값을 받아 논리곱(&) 연산을 하는 람다식을 정의합니다.
        GenericLambda<Boolean> genericLambda3 = (mybool) -> mybool & true;

        // 위에서 정의한 제네릭 람다식들을 각각 실행하고 결과를 출력합니다.
        System.out.println(genericLambda1.calculate("abc"));
        System.out.println(genericLambda2.calculate(100));
        System.out.println(genericLambda3.calculate(true));
    }

    // 'MultipleNum' 인터페이스 타입의 객체를 파라미터로 받는 static 메소드입니다.
    // 이 메소드는 람다 표현식 자체를 인자로 받을 수 있습니다.
    // 즉, '동작' 또는 '기능'을 파라미터로 전달받는 것과 같습니다.
    static void printNum(MultipleNum multipleNum) {
        // 파라미터로 전달받은 람다식(multipleNum)의 calculate 메소드를 호출합니다.
        // 이때, 인자로 5를 넘겨줍니다.
        int result = multipleNum.calculate(5);
        // 람다식의 실행 결과를 콘솔에 출력합니다.
        System.out.println(result);
    }
}
