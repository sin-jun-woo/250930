package exercise;

// @FunctionalInterface 어노테이션은 이 인터페이스가 '함수형 인터페이스'임을 명시합니다.
// 함수형 인터페이스는 단 하나의 추상 메소드(abstract method)만을 가져야 하는 규칙이 있습니다.
// 이 어노테이션을 붙이면 컴파일러가 이 규칙을 잘 지켰는지 검사해줍니다.
// 람다식이나 메소드 참조는 바로 이 함수형 인터페이스의 구현체로 사용될 수 있습니다.
@FunctionalInterface
public interface StringNum {
    // 이 인터페이스가 가져야 할 단 하나의 추상 메소드입니다.
    // 파라미터로 문자열(String) 'str'과 정수(int) 'num'을 받고, 아무 값도 반환하지 않는(void) 동작을 정의합니다.
    void printString(String str, int num);
}
