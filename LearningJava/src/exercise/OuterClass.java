package exercise;

// 'OuterClass'라는 이름의 외부 클래스를 정의합니다.
public class OuterClass {

    // 외부 클래스의 인스턴스 변수입니다. private으로 선언되어 외부에서 직접 접근할 수 없습니다.
    private int outerData;

    // OuterClass의 생성자입니다.
    // 객체가 생성될 때 외부에서 받은 정수 값으로 outerData를 초기화합니다.
    public OuterClass(int outerData) {
        this.outerData = outerData;
    }

    // 'InnerClass'라는 이름의 내부 클래스(Inner Class)를 정의합니다.
    // static 키워드가 없으므로, 이 클래스는 OuterClass의 인스턴스(객체)에 속하게 됩니다.
    // 따라서 OuterClass 객체가 먼저 생성되어야만 InnerClass 객체를 생성할 수 있습니다.
    public class InnerClass {

        // 내부 클래스 자신만의 인스턴스 변수입니다.
        private int innerData;

        // InnerClass의 생성자입니다.
        // 객체가 생성될 때 외부에서 받은 정수 값으로 innerData를 초기화합니다.
        public InnerClass(int innerData) {
            this.innerData = innerData;
        }

        // 내부 클래스의 메소드입니다.
        void display() {
            // 내부 클래스는 자신을 감싸고 있는 외부 클래스(OuterClass)의 private 멤버(outerData)에
            // 별도의 객체 참조 없이 직접 접근할 수 있습니다.
            System.out.println("outerData: " + outerData);
            // 내부 클래스 자신의 멤버 변수(innerData)에 접근합니다.
            System.out.println("innerData: " + innerData);
        }
    }
}
