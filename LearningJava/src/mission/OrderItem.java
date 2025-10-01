package mission;

// '주문 아이템' 하나하나의 정보를 담는 데이터 객체(DTO) 클래스입니다.
public class OrderItem {
    // --- 필드 (Fields) 또는 멤버 변수 ---
    // private으로 선언하여 외부에서 직접 접근하는 것을 막고, 데이터의 일관성을 유지합니다. (캡슐화)
    private int itemId;
    private String itemName;
    private double price;
    private int quantity;

    // --- 생성자 (Constructor) ---
    // OrderItem 객체를 생성할 때 호출되며, 아이템 ID, 이름, 가격, 수량을 받아
    // 객체의 필드를 초기화합니다.
    public OrderItem(int itemId, String itemName, double price, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // --- 메소드 (Method) ---
    // 이 주문 아이템의 총가격(단가 * 수량)을 계산하여 반환합니다.
    // Main.java에서 하루 총수익을 계산할 때 이 메소드가 사용됩니다.
    public double getTotalPrice() {
        return price * quantity;
    }
}