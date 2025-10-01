package exercise;

// @FunctionalInterface 어노테이션은 이 인터페이스가 '함수형 인터페이스'임을 명시합니다.
// 함수형 인터페이스는 단 하나의 추상 메소드(abstract method)만을 가져야 하는 규칙이 있습니다.
// 이 어노테이션을 붙이면 컴파일러가 이 규칙을 잘 지켰는지 검사해줍니다.
// 람다식이나 메소드 참조는 바로 이 함수형 인터페이스의 구현체로 사용될 수 있습니다.
@FunctionalInterface
// 'GenericLambda'라는 이름의 인터페이스를 정의합니다.
// <T>는 '제네릭(Generic)'을 의미하며, 이 인터페이스가 특정 타입에 국한되지 않고
// 다양한 타입을 다룰 수 있게 해줍니다. T는 'Type'의 약자로, 나중에 실제 타입(예: String, Integer)으로 대체됩니다.
public interface GenericLambda<T> {
    // 이 인터페이스가 가져야 할 단 하나의 추상 메소드입니다.
    // 파라미터로 T 타입의 값 't'를 받고, T 타입의 값을 반환합니다.
    // 예를 들어, T가 String이라면, 문자열을 받아 문자열을 반환하는 동작을 정의하게 됩니다.
    T calculate(T t);
}
