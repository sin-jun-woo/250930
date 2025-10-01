package mission;

// 'OrderStatus'라는 이름의 열거형(enum)을 정의합니다.
// 주문이 가질 수 있는 여러 상태들을 고정된 상수의 집합으로 관리하기 위해 사용됩니다.
enum OrderStatus {
    // 열거형의 상수(constant)들을 정의합니다.
    // 각 상수는 괄호 안에 있는 문자열 값(설명)을 가집니다.
    PAID("주문 완료"),
    SHIPPED("배송 완료"),
    DELIVERED("배송 완료"),
    NOT_PAID("결제 전"),
    ON_ORDER("주문 중");

    // 각 열거형 상수가 가지는 설명 문자열을 저장하기 위한 private final 필드입니다.
    // final 키워드로 인해 생성자를 통해 한 번만 초기화될 수 있습니다.
    private final String description;

    // 열거형의 생성자입니다. 열거형 상수가 생성될 때 자동으로 호출됩니다.
    // 외부에서 new OrderStatus()와 같이 직접 호출할 수 없습니다.
    // 예: PAID("주문 완료")가 선언될 때, 이 생성자가 호출되어 description 필드에 "주문 완료"가 저장됩니다.
    OrderStatus(String description) {
        this.description = description;
    }

    // 각 상수가 가지고 있는 설명(description) 문자열을 반환하는 public 메소드입니다.
    public String getDescription() {
        return description;
    }
}
