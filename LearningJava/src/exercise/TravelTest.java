package exercise;

import java.util.ArrayList;
import java.util.List;

public class TravelTest {

    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args){
        // TravelCustomer 객체를 담을 수 있는 ArrayList를 생성합니다.
        List<TravelCustomer> customers = new ArrayList<>();
        // 리스트에 새로운 고객 정보를 추가합니다.
        customers.add(new TravelCustomer("아이유", 29, 200000));
        customers.add(new TravelCustomer("박보검", 28, 180000));
        customers.add(new TravelCustomer("송중기", 36, 250000));
        customers.add(new TravelCustomer("김태리", 32, 220000));
        customers.add(new TravelCustomer("전정국", 24, 190000));


        // --- 1. 고객 명단 이름, 추가된 순서로 출력 ---
        // customers 리스트를 스트림으로 변환합니다.
        customers.stream()
                // map: 스트림의 각 요소(TravelCustomer 객체)를 다른 형태로 변환합니다.
                // 여기서는 고객 객체를 고객의 이름(String)으로 변환합니다.
                .map( (customer) -> customer.getName() )
                // forEach: 스트림의 각 요소를 순회하며 주어진 동작을 수행하는 최종 연산입니다.
                // 여기서는 변환된 이름(name)을 각각 콘솔에 출력합니다.
                .forEach( (name) -> System.out.println(name) );

        // --- 2. 총 고객들의 여행 비용 계산 ---
        // customers 리스트에서 새로운 스트림을 생성하고, 최종 결과를 long 타입 변수 total에 저장합니다.
        long total = customers.stream()
                // map: 각 고객 객체를 여행 비용(Integer)으로 변환하여 Stream<Integer>를 생성합니다.
                .map( (customer) -> customer.getPrice() )
                // mapToInt: Stream<Integer>를 숫자 연산에 최적화된 IntStream으로 변환합니다.
                // 'i -> i'는 각 Integer 객체를 기본 타입(primitive type)인 int로 변환(unboxing)하는 과정입니다.
                .mapToInt( i -> i )
                // sum: IntStream의 모든 요소의 합계를 계산하는 최종 연산입니다.
                .sum();
        // 계산된 총비용을 콘솔에 출력합니다.
        System.out.println("total 비용: "+ total);
    }
}
