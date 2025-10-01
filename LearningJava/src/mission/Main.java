package mission;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // 1. 고객(Customer) 객체들을 생성합니다.
        Customer customer1 = new Customer("John Doe", 30, Gender.MALE);
        Customer customer2 = new Customer("Jane Smith", 28, Gender.FEMALE);
        Customer customer3 = new Customer("Jane ho", 23, Gender.MALE);
        Customer customer4 = new Customer("Bob", 21, Gender.FEMALE);

        // 2. 주문 아이템(OrderItem) 객체들을 생성합니다.
        OrderItem item1 = new OrderItem(1, "Keyboard", 35.99, 2);
        OrderItem item2 = new OrderItem(2, "Mouse", 19.99, 3);
        OrderItem item3 = new OrderItem(3, "Monitor", 149.99, 1);

        // 3. 각 주문에 포함될 아이템 리스트를 생성합니다.
        List<OrderItem> orderItems1 = new ArrayList<>();
        orderItems1.add(item1);
        orderItems1.add(item2);
        orderItems1.add(item3);

        // 다른 주문에 사용될 또 다른 아이템 리스트를 생성합니다.
        List<OrderItem> orderItems2 = new ArrayList<>();
        orderItems2.add(item1);
        orderItems2.add(item3);

        // 4. 여러 개의 주문(Order) 객체를 담을 리스트를 생성하고, 주문들을 추가합니다.
        // 일부 주문에는 고객 정보(customer)나 주문 아이템(orderItems)이 null로 설정되어 있습니다.
        List<Order> orders= new ArrayList<>();
        orders.add(new Order(1001, customer1, LocalDate.of(2023, 11, 9), OrderStatus.PAID, orderItems1));
        orders.add(new Order(1002, null, LocalDate.of(2023, 11, 9), OrderStatus.SHIPPED, orderItems2));
        orders.add(new Order(1003, customer3, LocalDate.of(2023, 11, 9), OrderStatus.SHIPPED, orderItems2));
        orders.add(new Order(1004, customer2, LocalDate.of(2023, 11, 9), OrderStatus.ON_ORDER, null));
        orders.add(new Order(1005, customer4, LocalDate.of(2023, 11, 9),OrderStatus.NOT_PAID, null));
        orders.add(new Order(1006, customer1, LocalDate.of(2023, 11, 9), OrderStatus.SHIPPED, orderItems2));

        // 5. 오늘 주문을 정산하기 위한 변수들을 초기화합니다.
        // 총수익을 저장할 변수
        double totalRevenue = 0;
        // 처리된 총 주문 건수를 저장할 변수
        int totalOrderCount = 0;
        // 특정 주문 상태를 담기 위한 Set을 생성합니다.
        Set<OrderStatus> validStatus = new HashSet<>();
        validStatus.add(OrderStatus.DELIVERED);
        validStatus.add(OrderStatus.PAID);
        validStatus.add(OrderStatus.SHIPPED);

        // for-each 반복문을 사용하여 모든 주문을 하나씩 순회합니다.
        for(Order order: orders){
            // try-catch 블록을 사용하여 주문 처리 중 발생할 수 있는 예외를 처리합니다.
            try {
                // 1. 고객 정보 확인:
                // order.getCustomer()는 Optional<Customer>를 반환합니다.
                // 고객 정보가 없으면(null이면) orElseThrow가 실행되어 RuntimeException을 던집니다.
                Customer customer = order.getCustomer().orElseThrow( () -> { throw new RuntimeException("고객이 누락 되었습니다."); } );

                // 2. 주문 상태 확인:
                // 현재 주문의 상태(order.getStatus())가 위에서 정의한 validStatus Set에 포함되어 있는지 확인합니다.
                // 만약 포함되어 있다면(즉, PAID, SHIPPED, DELIVERED 상태라면) RuntimeException을 던집니다.
                // (주의: 이 로직은 이름과 달리 '유효한' 상태일 때 예외를 발생시키고 있습니다.)
                if (validStatus.contains(order.getStatus())) throw new RuntimeException(customer + "님의 주문이 아직 주문 처리 중입니다.");

                // 3. 주문 아이템 확인:
                // order.getOrderItems()는 Optional<List<OrderItem>>을 반환합니다.
                // 주문 아이템 리스트가 없으면(null이면) orElseThrow가 실행되어 RuntimeException을 던집니다.
                List<OrderItem> orderItems = order.getOrderItems().orElseThrow( () -> { throw new RuntimeException( customer + "님의 주문 아이템들이 누락 되었습니다."); } );

                // 위 예외 조건들을 모두 통과한 경우, 유효한 주문으로 간주하고 주문 건수를 1 증가시킵니다.
                totalOrderCount++;

                // 해당 주문에 포함된 모든 아이템을 순회합니다.
                for (OrderItem orderItem: orderItems){
                    // 각 아이템의 총 가격(가격 * 수량)을 전체 수익에 더합니다.
                    totalRevenue += orderItem.getTotalPrice();
                }

            // try 블록 안에서 RuntimeException이 발생하면 여기서 잡습니다.
            } catch (RuntimeException e){
                // 예외 메시지를 출력하고, 해당 주문은 건너뛴 후 다음 주문으로 넘어갑니다.
                System.out.println(e.getMessage() + " 문제로 해당 주문은 SKIP 합니다.");
            }
        }
        // 모든 주문 순회가 끝난 후, 최종 집계된 주문 건수와 총수익을 출력합니다.
        System.out.println("오늘 총 " + totalOrderCount + " 주문을 처리 하여 " + totalRevenue + " 수익을 올렸습니다.");
    }
}