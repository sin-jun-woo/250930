package exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamIntermediaOpsTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // 테스트에 사용할 문자열(과일 이름) 리스트를 생성하고 초기화합니다.
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple");
        fruits.add("Watermelon");
        fruits.add("Mango");
        fruits.add("Grapes");
        fruits.add("Apple");
        fruits.add("Pineapple");
        fruits.add("Strawberry");

        // --- filter: 조건에 맞는 요소만 남기는 중간 연산 ---
        // 스트림의 각 요소(fruit)에 대해 이름의 길이가 6 이상인 것만 필터링합니다.
        fruits.stream()
                .filter( (fruit) -> fruit.length() >= 6 )
                // 필터링된 결과를 forEach 최종 연산을 통해 출력합니다.
                .forEach( (fruit) -> System.out.println("Filter 적용: " + fruit) );

        // --- distinct: 중복된 요소를 제거하는 중간 연산 ---
        // 스트림에서 중복된 요소("Apple")를 제거합니다.
        List<String> fruitList = fruits.stream()
                .distinct()
                // collect 최종 연산을 사용하여 결과를 새로운 List로 만듭니다.
                .collect(Collectors.toList());

        System.out.println("Distinct 적용 전:  " + fruits);
        System.out.println("Distinct 적용 후:  " + fruitList);


        // --- map: 각 요소를 다른 형태로 변환하는 중간 연산 ---
        // 1. 과일 이름을 모두 대문자로 변환합니다.
        List<String> fruitListMap = fruits.stream()
                .map((fruit) -> fruit.toUpperCase() )
                .collect(Collectors.toList());

        // 2. 과일 이름(String)을 그 이름의 길이(Integer)로 변환합니다.
        List<Integer> fruitListMap2 = fruits.stream()
                .map((fruit) -> fruit.length() )
                .collect(Collectors.toList());

        System.out.println("Map 이후: " + fruitListMap2);

        // --- limit: 스트림의 처음 n개 요소만 남기는 중간 연산 ---
        // 스트림에서 처음 3개의 요소만 잘라냅니다.
        List<String> fruitList3 = fruits.stream().limit(3).collect(Collectors.toList());
        System.out.println("limit 적용 후 : " + fruitList3);

        // --- skip: 스트림의 처음 n개 요소를 건너뛰는 중간 연산 ---
        // 스트림에서 처음 3개의 요소를 건너뛰고 나머지 요소들로 새로운 스트림을 만듭니다.
        List<String> fruitList4 = fruits.stream().skip(3).collect(Collectors.toList());
        System.out.println("Skip 적용 후 : " + fruitList4);

        // --- sorted: 요소를 정렬하는 중간 연산 ---
        // 1. 기본 정렬(자연 순서): String의 경우 알파벳 순서로 정렬됩니다.
        List<String> fruitList5 = fruits.stream().sorted().collect(Collectors.toList());
        System.out.println("알파벳순: "+ fruitList5);

        // 2. 사용자 정의 정렬: Comparator를 람다식으로 제공하여 정렬 기준을 직접 만듭니다.
        // 여기서는 두 과일 이름의 길이를 비교하여, 길이가 짧은 순서대로 정렬합니다.
        List<String> fruitList6 = fruits.stream().sorted( (fruit1, fruit2) -> fruit1.length() - fruit2.length() ).collect(Collectors.toList());
        System.out.println("String 길이 짧은 순: " +  fruitList6);

    }
}
