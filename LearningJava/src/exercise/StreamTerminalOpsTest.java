package exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamTerminalOpsTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // 테스트에 사용할 문자열(과일 이름) 리스트를 생성하고 초기화합니다.
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");
        fruits.add("Watermelon");
        fruits.add("Pineapple");
        fruits.add("Strawberry");

        // --- 1. forEach(): 스트림의 각 요소를 순회하며 동작을 수행 ---
        // 스트림의 각 과일 이름(fruit)을 콘솔에 출력합니다. forEach는 반환 값이 없는 최종 연산입니다.
        fruits.stream().forEach((fruit) -> System.out.println("for-each 출력: " + fruit));

        // --- 2. collect(): 스트림의 요소들을 모아 컬렉션으로 변환 ---
        // Collectors.toSet()을 사용하여 스트림의 요소들을 Set으로 수집합니다.
        // Set은 중복을 허용하지 않으므로, "Apple"은 한 번만 저장됩니다.
        Set<String> fruitSet = fruits.stream().collect(Collectors.toSet());
        System.out.println("fruitSet: " + fruitSet);

        // --- 3. findFirst(): 스트림의 첫 번째 요소를 Optional로 반환 ---
        // 스트림의 첫 번째 요소("Apple")를 Optional<String> 객체로 감싸서 반환합니다.
        Optional<String> fruitOptional = fruits.stream().findFirst();
        // orElseGet()을 사용하여 Optional 객체에 값이 있으면 그 값을, 없으면 람다식이 제공하는 기본값을 사용합니다.
        // 여기서는 값이 있으므로 "Apple"이 출력됩니다.
        System.out.println("optional fruit: " + fruitOptional.orElseGet(() -> "기본 과일"));

        // 숫자 스트림 연산을 위한 정수 리스트를 생성합니다.
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);
        integers.add(3);
        integers.add(4);
        integers.add(5);

        // --- 4. sum(), average(): 숫자 스트림의 합계와 평균 계산 ---
        // mapToInt()는 Stream<Integer>를 IntStream으로 변환하는 중간 연산입니다.
        // IntStream은 sum(), average() 같은 숫자 전용 최종 연산을 제공합니다.
        // sum()은 모든 요소의 합계를 int로 반환합니다.
        System.out.println("sum 값은: " + integers.stream().mapToInt((i) -> i).sum());
        // average()는 모든 요소의 평균을 OptionalDouble로 반환합니다.
        System.out.println("Average 값은: " + integers.stream().mapToInt((i) -> i).average());

        // --- 5. count(), max(), min(): 요소 개수, 최댓값, 최솟값 계산 ---
        // count()는 스트림의 요소 개수를 long으로 반환합니다.
        System.out.println("Stream의 길이: " + integers.stream().count());
        // max()는 스트림의 최댓값을 OptionalInt로 반환합니다.
        System.out.println("Stream의 가장 Max 값: " + integers.stream().mapToInt((i) -> i).max());
        // min()은 스트림의 최솟값을 OptionalInt로 반환합니다.
        System.out.println("Stream의 가장 min 값: " + integers.stream().mapToInt((i) -> i).min());

        // --- 6. reduce(): 스트림의 모든 요소를 소모하여 하나의 결과값을 생성 ---
        // reduce는 두 개의 인자를 받습니다.
        // 첫 번째 인자(0)는 초기값(identity)입니다.
        // 두 번째 인자((int1, int2) -> int1 - int2)는 누적 연산을 수행하는 람다식(accumulator)입니다.
        // 연산 과정:
        // 1. (초기값 0) - (첫 요소 1) = -1
        // 2. (결과 -1) - (두 번째 요소 2) = -3
        // 3. (결과 -3) - (세 번째 요소 3) = -6
        // 4. (결과 -6) - (네 번째 요소 4) = -10
        // 5. (결과 -10) - (다섯 번째 요소 5) = -15
        int result = integers.stream().reduce(0, (int1, int2) -> int1 - int2);
        System.out.println("reduce로 구한 값: " + result);
    }
}
