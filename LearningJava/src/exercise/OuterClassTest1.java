package exercise;

public class OuterClassTest1 {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {

        // --- 일반 내부 클래스(Inner Class) 사용 예제 ---
        // 1. 외부 클래스(OuterClass)의 인스턴스를 먼저 생성합니다.
        //    생성자에 20을 전달하여 outerData를 초기화합니다.
        OuterClass outerClass = new OuterClass(20);
        // 2. 외부 클래스의 인스턴스(outerClass)를 통해 내부 클래스(InnerClass)의 인스턴스를 생성합니다.
        //    문법: 외부클래스_인스턴스.new 내부클래스_생성자();
        //    생성자에 10을 전달하여 innerData를 초기화합니다.
        OuterClass.InnerClass innerClass = outerClass.new InnerClass(10);
        // 3. 생성된 내부 클래스 인스턴스의 메소드를 호출합니다.
        innerClass.display();

        // --- 정적 중첩 클래스(Static Nested Class) 사용 예제 ---
        // 1. 외부 클래스(OuterStaticClass)의 인스턴스를 생성합니다.
        //    (정적 중첩 클래스를 사용하는 데 이 인스턴스가 꼭 필요한 것은 아닙니다.)
        OuterStaticClass outerStaticClass = new OuterStaticClass(10);
        // 2. 정적 중첩 클래스는 외부 클래스의 인스턴스 없이 바로 생성할 수 있습니다.
        //    문법: new 외부클래스.내부클래스_생성자();
        OuterStaticClass.InnerClass InnerStaticClass = new OuterStaticClass.InnerClass(20);
        // 3. 생성된 정적 중첩 클래스 인스턴스의 메소드를 호출합니다.
        InnerStaticClass.display();
    }
}
