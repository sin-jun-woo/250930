package exercise;

import java.util.Optional;
import java.util.function.Supplier;

public class OptionalLambdaTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // null 값을 가진 String 변수를 선언합니다.
        // 이런 변수를 직접 다루면 NullPointerException이 발생하기 쉽습니다.
        String str = null;

        // Optional.ofNullable() 메소드는 파라미터가 null일 수도 있고 아닐 수도 있을 때 사용합니다.
        // str이 null이므로, stringOptional은 비어 있는(empty) Optional 객체가 됩니다.
        // 만약 str에 값이 있었다면, 그 값을 감싼 Optional 객체가 생성됩니다.
        Optional<String> stringOptional = Optional.ofNullable(str);

        // orElseGet() 메소드에 전달할 람다식을 Supplier 타입의 변수에 담는 예시입니다. (현재는 주석 처리됨)
//        Supplier<String> stringSupplier = () -> "default";

        // orElseGet()은 Optional 객체가 비어있을 경우, 인자로 받은 람다식(Supplier)을 실행하여 그 결과값을 반환합니다.
        // 여기서는 stringOptional이 비어있으므로, () -> "default" 람다식이 실행되어 "default" 문자열이 반환됩니다.
        // 그 후, 반환된 "default" 문자열에 toUpperCase()가 적용되어 "DEFAULT"가 str2에 저장됩니다.
        String str2 = stringOptional.orElseGet(() -> "default").toUpperCase();

        // orElseThrow()는 Optional 객체가 비어있을 경우, 인자로 받은 람다식이 생성하는 예외를 던집니다(throw).
        // 여기서는 stringOptional이 비어있으므로, CustomException이 생성되고 던져집니다.
        // 이 라인에서 예외가 발생하므로 프로그램은 여기서 중단됩니다.
        String str3 = stringOptional.orElseThrow(() -> {
            throw new CustomException("customexception 입니다.");
        });

        // 위에서 예외가 발생하지 않았다면 이 코드가 실행됩니다.
        System.out.println(str2);
    }
}
