package mission;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// '주문'이라는 객체를 표현하기 위한 클래스입니다.
public class Order {
    // --- 필드 (Fields) 또는 멤버 변수 ---
    private int id;
    // 고객 정보. Optional로 감싸서 고객 정보가 null일 수 있음을 명시적으로 표현합니다. (Null-safety)
    private Optional<Customer> customer;
    private LocalDate orderDate;
    private OrderStatus status;
    // 주문 아이템 리스트. Optional로 감싸서 주문에 아이템이 없을 수 있음을 표현합니다.
    private Optional<List<OrderItem>> orderItems;

    // --- 생성자 (Constructor) ---
    // Order 객체를 생성할 때 호출됩니다.
    public Order(int id, Customer customer, LocalDate orderDate, OrderStatus status, List<OrderItem> orderItems) {
        this.id = id;
        // Optional.ofNullable()은 파라미터로 받은 customer가 null일 수도 있고 아닐 수도 있을 때 사용합니다.
        // 만약 customer가 null이면, this.customer는 비어있는 Optional 객체(Optional.empty())가 됩니다.
        // null이 아니면, customer 객체를 감싼 Optional 객체가 됩니다.
        this.customer = Optional.ofNullable(customer);
        this.orderDate = orderDate;
        this.status = status;
        // orderItems 리스트도 customer와 마찬가지로 null일 수 있으므로 Optional로 감싸줍니다.
        this.orderItems = Optional.ofNullable(orderItems);
    }

    // --- Getter 메소드 ---
    // 주문 상태(status)를 반환합니다.
    public OrderStatus getStatus() {
        return status;
    }

    // 고객 정보(customer)를 Optional<Customer> 타입으로 반환합니다.
    // 이 메소드를 호출하는 쪽에서는 Optional 객체를 통해 값이 있는지 없는지 확인하고 처리해야 합니다.
    public Optional<Customer> getCustomer() {
        return customer;
    }

    // 주문 아이템 리스트(orderItems)를 Optional<List<OrderItem>> 타입으로 반환합니다.
    // 고객 정보와 마찬가지로, 호출하는 쪽에서 값이 없는 경우를 안전하게 처리할 수 있습니다.
    public Optional<List<OrderItem>> getOrderItems() {
        return orderItems;
    }
}