package exercise;

// '학생'이라는 객체를 표현하기 위한 클래스입니다.
public class Student {
    // --- 속성 (Fields) 또는 멤버 변수 ---

    // 속성 (1) 학교 정보: 학생의 학년, 반, 번호를 저장하는 변수들입니다.
    // private 키워드는 이 변수들이 클래스 외부에서 직접 접근할 수 없도록 막는 역할을 합니다.
    private int schoolYear; // 몇 학년
    private int classroomNumber; // 몇 반
    private int studentNumber; // 학번

    // 속성 (2) 학생 개인정보: 학생의 이름, 성별, 점수를 저장하는 변수들입니다.
    private String name; // 이름 // 단축키 Ctrl + 마우스
    private String gender; // 성별

    private int score;

    // --- 행위 (Methods) ---

    // 학생의 이름을 반환하는 메소드 (Getter)
    public String getName(){
        return this.name;
    }
    // 학생의 이름을 설정하는 메소드 (Setter)
    public void setName(String name) {
        this.name = name;
    }

    // 학생의 점수를 반환하는 메소드 (Getter)
    public int getScore() {
        return score;
    }

    // --- 생성자 (Constructors) ---
    // 생성자는 객체를 처음 만들 때 호출되며, 객체의 초기 상태를 설정하는 역할을 합니다.

    // 1. 기본 생성자 (파라미터 없음)
    // 아무 정보 없이 Student 객체를 생성할 때 호출됩니다.
    Student(){
        // this()는 다른 생성자를 호출하는 문법입니다.
        // 여기서는 아래에 있는 Student(String, String) 생성자를 "unknown", "unknown" 값으로 호출합니다.
        this("unknown", "unknown");
    }

    // 2. 이름과 성별만 받는 생성자
    Student(String name, String gender){
        // 이름과 성별을 받고, 나머지 정보(학년, 반, 번호, 점수)는 기본값으로 설정하여
        // 가장 아래에 있는 메인 생성자를 호출합니다.
        this(name, gender, 5, 10 , 0, 0);
    }

    // 3. 이름, 성별, 점수를 받는 생성자
    // ScoreTest.java에서 사용된 생성자입니다.
    Student(String name, String gender, int score){
        // 이름, 성별, 점수를 받고, 나머지 정보(학년, 반, 번호)는 기본값으로 설정하여
        // 가장 아래에 있는 메인 생성자를 호출합니다.
        this(name, gender, 5, 10 , 0, score);
    }

    // 4. 모든 정보를 받는 메인 생성자
    // 다른 생성자들이 최종적으로 호출하는 생성자입니다.
    // 파라미터로 받은 값들을 사용해 객체의 모든 멤버 변수를 초기화합니다.
    Student(String name, String gender, int schoolYear, int classroomNumber, int studentNumber, int score){
        // this.name은 이 객체의 멤버 변수 name을 의미하고,
        // 오른쪽의 name은 파라미터로 전달받은 name을 의미합니다.
        this.name = name;
        this.gender = gender;
        this.schoolYear = schoolYear;
        this.classroomNumber = classroomNumber;
        this.studentNumber = studentNumber;
        this.score = score;
    }
}
