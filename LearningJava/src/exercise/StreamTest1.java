package exercise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamTest1 {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {

        // --- 스트림 생성 방법 1: Stream.of() ---
        // Stream.of() 메소드를 사용하여 주어진 요소들로 직접 스트림을 생성합니다.
        Stream<String> fruits = Stream.of("Apple", "banana", "Orange");
        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // --- 스트림 생성 방법 2: Arrays.stream() ---
        // Arrays.stream() 메소드를 사용하여 배열로부터 스트림을 생성합니다.
        Stream<String> fruits2 = Arrays.stream(new String[]{"Apple", "banana", "Orange"});
        Stream<Integer>  integerStream2 = Arrays.stream(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});

        // --- 스트림 생성 방법 3: Collection의 .stream() 메소드 ---
        // List, Set 등 Collection 인터페이스를 구현하는 객체들은 .stream() 메소드를 가지고 있습니다.
        // 가장 일반적으로 사용되는 스트림 생성 방법입니다.

        // 문자열을 담는 리스트를 생성하고 초기화합니다.
        List<String> fruitsList = new ArrayList<>();
        fruitsList.add("Apple");
        fruitsList.add("banana");
        fruitsList.add("Orange");
        fruitsList.add("Mango");
        fruitsList.add("Grapes");
        // 리스트로부터 스트림을 생성합니다.
        Stream<String> fruits3 = fruitsList.stream();

        // 정수를 담는 리스트를 생성하고 초기화합니다.
        List<Integer> integerList = new ArrayList<>();
        integerList.add(1);
        integerList.add(2);
        // ... (리스트에 3부터 10까지 추가)
        integerList.add(3);
        integerList.add(4);
        integerList.add(5);
        integerList.add(6);
        integerList.add(7);
        integerList.add(8);
        integerList.add(9);
        integerList.add(10);
        // 리스트로부터 스트림을 생성합니다.
        Stream<Integer> integerStream3 = integerList.stream();

        // --- 데이터 처리 방식 비교: For-loop vs Stream ---

        // (1) 기존의 for-each 반복문 방식
        // fruitsList의 모든 요소를 순회하며 대문자로 변환하여 출력합니다.
        for(String fruit: fruitsList) {
            System.out.println("for-loop로 fruit 산출 : " + fruit.toUpperCase());
        }

        // integerList의 모든 요소를 순회하며 짝수만 출력합니다.
        for(Integer integer: integerList) {
            // 숫자가 2로 나누어 떨어지면(짝수이면) 출력합니다.
            if(integer % 2 == 0 ) System.out.println("for-loop로 산출 : " + integer);
            // 홀수이면 아무것도 하지 않고 다음 반복으로 넘어갑니다. (continue는 사실 없어도 동일하게 동작합니다.)
            else continue;
        }

        // (2) 스트림(Stream) 방식
        // fruits3 스트림의 각 요소(fruit)에 대해 대문자로 변환하여 출력하는 동작을 수행합니다.
        // forEach는 '최종 연산'으로, 스트림의 요소를 소모합니다.
        fruits3.forEach((fruit) -> System.out.println("Stream ForEach로 fruit 산출 : " + fruit.toUpperCase()));

        // integerStream3 스트림에 여러 연산을 연결(chaining)합니다.
        // filter는 '중간 연산'으로, 조건에 맞는 요소만 남긴 새로운 스트림을 반환합니다.
        // 첫 번째 filter: 짝수(i % 2 == 0)만 남깁니다.
        integerStream3.filter((i) -> i % 2 == 0)
                // 두 번째 filter: 4보다 큰 수만 남깁니다.
                .filter((i) -> i > 4)
                // forEach 최종 연산: 필터링된 최종 결과(6, 8, 10)를 각각 출력합니다.
                .forEach(i -> System.out.println("Stream 으로 산출 : " + i));

        // --- 스트림의 중요 특징: 스트림은 일회용이다 ---
        // 아래 코드는 주석을 해제하면 'IllegalStateException: stream has already been operated upon or closed' 오류가 발생합니다.
        // 이유: 스트림은 한 번 최종 연산(forEach, collect, count 등)을 통해 소비되면 닫힙니다.
        // 위에서 integerStream3는 이미 .forEach() 최종 연산으로 소비되었기 때문에,
        // 같은 스트림을 다시 사용하려고 하면 예외가 발생합니다.
        // 스트림을 다시 사용하려면 컬렉션(integerList)으로부터 새로 생성해야 합니다.
        // integerStream3.forEach( i -> System.out.println("Stream 으로 산출 : " + i));    // 오류 발생

    }
}
