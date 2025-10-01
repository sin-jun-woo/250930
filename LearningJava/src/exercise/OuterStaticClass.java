package exercise;

// 'OuterStaticClass'라는 이름의 외부 클래스를 정의합니다.
public class OuterStaticClass {

    // 외부 클래스의 '정적(static)' 멤버 변수입니다.
    // static 변수는 클래스 자체에 속하며, 이 클래스의 모든 인스턴스가 공유하는 하나의 변수입니다.
    // 인스턴스(객체)를 생성하지 않아도 접근할 수 있습니다.
    private static int outerData = 0;

    // OuterStaticClass의 생성자입니다.
    public OuterStaticClass(int outerData) {
        // 이 라인은 주석 처리되어 있어 현재 아무 동작도 하지 않습니다.
        // 만약 주석이 해제된다면, 생성자의 파라미터로 받은 값을 static 변수인 outerData에 할당하려고 시도할 것입니다.
        // (올바른 방법은 'OuterStaticClass.outerData = outerData;' 입니다.)
//        this.outerData = outerData;
    }

    // 'InnerClass'라는 이름의 '정적 중첩 클래스(Static Nested Class)'를 정의합니다.
    // static 키워드 때문에 이 클래스는 외부 클래스(OuterStaticClass)의 인스턴스에 종속되지 않습니다.
    // 따라서 외부 클래스의 객체를 먼저 만들지 않고도 InnerClass의 객체를 생성할 수 있습니다.
    public static class InnerClass {

        // 정적 중첩 클래스 자신만의 인스턴스 변수입니다.
        private int innerData;

        // InnerClass의 생성자입니다.
        public InnerClass(int innerData) {
            this.innerData = innerData;
        }

        // 내부 클래스의 메소드입니다.
        void display() {
            // 정적 중첩 클래스는 자신을 감싸는 외부 클래스의 'static' 멤버에만 접근할 수 있습니다.
            // outerData는 static 변수이므로 접근이 가능합니다.
            System.out.println("outerData: " + outerData);
            // 내부 클래스 자신의 멤버 변수(innerData)에 접근합니다.
            System.out.println("innerData: " + innerData);
        }
    }
}
