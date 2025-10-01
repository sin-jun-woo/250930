package exercise;

import java.util.ArrayList;
import java.util.List;

public class ScoreTest {
    // 자바 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args){
        // Student 객체를 담을 수 있는 ArrayList를 생성합니다.
        List<Student> students = new ArrayList<>();

        // 학생 데이터를 리스트에 추가합니다.
        students.add(new Student("아이유", "여자", 95));
        students.add(new Student("카리나", "여자", 100));
        students.add(new Student("박보검", "남자", 92));
        students.add(new Student("송중기", "남자", 90));
        students.add(new Student("김태리", "여자", 85));
        students.add(new Student("전정국", "남자", 88));
        students.add(new Student("방탄소년단", "남자", 70));
        students.add(new Student("이지은", "여자", 63));
        students.add(new Student("윤아", "여자", 68));
        students.add(new Student("하정우", "남자", 75));
        students.add(new Student("공유", "남자", 80));

        // --- 1. 90점 넘는 학생들의 이름 구하기 ---
        // students 리스트를 스트림으로 변환합니다.
        students.stream()
                // filter: 스트림의 각 요소(student)에 대해 조건을 검사합니다.
                // 여기서는 점수(getScore())가 90보다 큰 학생만 남깁니다.
                .filter((student -> student.getScore() > 90))
                // map: 스트림의 요소를 다른 형태로 변환합니다.
                // 여기서는 필터링된 Student 객체를 학생의 이름(String)으로 변환합니다.
                .map( (student -> student.getName()))
                // forEach: 스트림의 각 요소를 순회하며 주어진 동작을 수행합니다.
                // 여기서는 변환된 이름(name)을 각각 콘솔에 출력합니다.
                .forEach(name -> System.out.println(name));

        // --- 2. 점수의 중위값(median) 구하기 ---
        // 스트림의 count()를 사용하여 전체 학생 수를 구합니다.
        long size = students.stream().count();
        // 학생 리스트에서 새로운 스트림을 생성합니다.
        int medium = students.stream()
                // map: Student 객체를 점수(Integer)로 변환합니다.
                .map( student -> student.getScore() )
                // sorted: 점수를 오름차순으로 정렬합니다.
                .sorted()
                // skip: 정렬된 스트림에서 앞부분의 (size / 2)개 만큼의 요소를 건너뜁니다.
                // 이렇게 하면 중위값(또는 그에 근접한 값)이 스트림의 첫 번째 요소가 됩니다.
                .skip( size / 2 )
                // findFirst: 스트림의 첫 번째 요소를 Optional<Integer> 형태로 가져옵니다.
                .findFirst()
                // orElseGet: Optional이 비어있을 경우(스트림이 비어있었다면) 람다식이 제공하는 기본값(0)을 반환합니다.
                .orElseGet( () -> 0 );
        // 계산된 중위값을 출력합니다.
        System.out.println("medium: " + medium);
    }
}
