package exercise;

// 여행 고객의 정보를 저장하기 위한 클래스입니다. (Data Transfer Object, DTO)
public class TravelCustomer {
    // --- 필드 (Fields) 또는 멤버 변수 ---
    // private으로 선언하여 외부에서 직접 접근하고 수정하는 것을 막아 데이터의 무결성을 보호합니다. (캡슐화)
    private String name;
    private int age;
    private int price;

    // --- 생성자 (Constructor) ---
    // TravelCustomer 객체를 생성할 때 호출됩니다.
    // 이름, 나이, 가격 정보를 받아 객체의 필드를 초기화합니다.
    public TravelCustomer(String name, int age, int price) {
        this.name = name;
        this.age = age;
        this.price = price;
    }

    // --- Getter 메소드 ---
    // private 필드의 값을 외부에서 읽을 수 있도록 제공하는 public 메소드입니다.

    // 고객의 이름을 반환합니다.
    public String getName() {
        return name;
    }

    // 고객의 나이를 반환합니다.
    public int getAge() {
        return age;
    }

    // 여행 비용을 반환합니다.
    public int getPrice() {
        return price;
    }

    // --- toString 메소드 오버라이드 ---
    // Object 클래스의 toString() 메소드를 재정의합니다.
    // 이 객체를 System.out.println() 등으로 출력할 때, 메모리 주소 대신 알아보기 쉬운 문자열 형태로 출력되도록 합니다.
    @Override
    public String toString() {
        return "TravelCustomer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", price=" + price +
                '}';
    }
}
