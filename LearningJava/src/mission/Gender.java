package mission;

// 'Gender'라는 이름의 열거형(enum)을 정의합니다.
// 열거형은 서로 관련 있는 상수들의 집합을 정의할 때 사용합니다.
// 여기서는 '성별'이라는 고정된 값(MALE, FEMALE)을 나타내기 위해 사용됩니다.
public enum Gender {
    // 열거형의 상수(constant)들을 정의합니다.
    // MALE은 "male"이라는 문자열 값을, FEMALE은 "female"이라는 문자열 값을 내부적으로 가집니다.
    MALE("male"),
    FEMALE("female");

    // 각 열거형 상수가 가지는 문자열 값을 저장하기 위한 private 필드입니다.
    private String genderName;

    // 열거형의 생성자입니다. 열거형 상수가 생성될 때 자동으로 호출됩니다.
    // MALE("male")이 선언될 때, 이 생성자가 호출되어 genderName 필드에 "male"이 저장됩니다.
    Gender(String genderName) {
        this.genderName = genderName;
    }
}