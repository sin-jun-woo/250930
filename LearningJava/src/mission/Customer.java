package mission;

// 고객의 정보를 저장하기 위한 클래스입니다. (Data Transfer Object, DTO)
public class Customer {
    // --- 필드 (Fields) 또는 멤버 변수 ---
    // private으로 선언하여 외부에서 직접 접근하고 수정하는 것을 막아 데이터의 무결성을 보호합니다. (캡슐화)
    private String name;
    private int age;
    private Gender gender;

    // --- 생성자 (Constructor) ---
    // Customer 객체를 생성할 때 호출됩니다.
    // 이름, 나이, 성별 정보를 받아 객체의 필드를 초기화합니다.
    public Customer(String name, int age, Gender gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // --- Getter 메소드 ---
    // private 필드인 name의 값을 외부에서 읽을 수 있도록 제공하는 public 메소드입니다.
    public String getName() {
        return name;
    }

    // --- toString 메소드 오버라이드 ---
    // Object 클래스의 toString() 메소드를 재정의(Override)합니다.
    // 이 Customer 객체를 System.out.println() 등으로 출력할 때,
    // 메모리 주소 대신 "Customer{name='...', age=..., gender=...}"와 같이
    // 사람이 읽기 쉬운 형태의 문자열로 표현되도록 합니다.
    // Main.java에서 예외 메시지를 출력할 때 사용됩니다.
    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }
}