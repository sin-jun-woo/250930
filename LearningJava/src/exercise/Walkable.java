package exercise;

// 'Walkable'이라는 이름의 인터페이스를 정의합니다.
// 인터페이스는 클래스가 어떤 행위(메소드)를 반드시 구현해야 하는지 명시하는 '설계도' 또는 '규약'입니다.
public interface Walkable {

    // 'walk'라는 이름의 추상 메소드(abstract method)를 선언합니다.
    // 인터페이스 내의 메소드는 기본적으로 public abstract가 생략되어 있습니다.
    // 이 인터페이스를 구현(implements)하는 클래스는 반드시 walk() 메소드를 자신의 클래스에 맞게 구현해야 합니다.
    // 이 인터페이스는 추상 메소드가 하나뿐이므로, 람다식이나 익명 클래스로 쉽게 구현할 수 있습니다.
    void walk();
}
