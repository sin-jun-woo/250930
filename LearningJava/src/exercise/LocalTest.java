package exercise;

public class LocalTest {

    public static void main(String[] args) {

        // --- 지역 내부 클래스(Local Inner Class) ---
        // 'LocalWalk' 클래스는 main 메소드 내부에 선언되었습니다.
        // 이렇게 메소드 안에 선언된 클래스를 '지역 내부 클래스'라고 부릅니다.
        // 이 클래스는 선언된 메소드(여기서는 main) 안에서만 사용할 수 있습니다.
        class LocalWalk implements Walkable {
            // Walkable 인터페이스의 walk 메소드를 구현(오버라이드)합니다.
            @Override
            public void walk() {
                System.out.println("LocalWalk : Walking");
            }
        }
        // 지역 내부 클래스 'LocalWalk'의 인스턴스(객체)를 생성합니다.
        LocalWalk localWalk = new LocalWalk();
        // 생성된 객체의 walk 메소드를 호출합니다.
        localWalk.walk();



        // --- 익명 내부 클래스(Anonymous Inner Class) ---
        // 익명 클래스가 접근할 외부 메소드의 지역 변수입니다.
        int i = 100;
        // 'new Walkable() { ... }' 부분은 이름이 없는 클래스를 즉석에서 정의하고 생성하는 코드입니다.
        // 이를 '익명 내부 클래스'라고 합니다.
        // 주로 인터페이스나 추상 클래스의 인스턴스를 한 번만 만들어야 할 때 간편하게 사용합니다.
        Walkable anonymousWalk = new Walkable() {
            // Walkable 인터페이스의 walk 메소드를 구현합니다.
            @Override
            public void walk() {
                // 익명 클래스 내부에서는 외부 메소드의 지역 변수를 수정할 수 없습니다.
                // 그래서 아래 코드는 주석을 해제하면 컴파일 오류가 발생합니다.
//              i = 200;
                // 외부 지역 변수 'i'에 접근하여 값을 읽는 것은 가능합니다.
                // (이 변수는 'effectively final' 상태여야 합니다. 즉, 값이 변하지 않아야 합니다.)
                System.out.println("i : " + i);
                System.out.println("AnonymousWalk : Walking");
            }
        };

        // 생성된 익명 클래스 객체의 walk 메소드를 호출합니다.
        anonymousWalk.walk();
    }

}
