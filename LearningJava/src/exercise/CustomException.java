package exercise;

// 'CustomException'이라는 이름의 새로운 예외 클래스를 정의합니다.
// 'RuntimeException'을 상속받아서 만듭니다.
// RuntimeException을 상속하면 'unchecked exception'이 되어,
// 코드를 작성할 때 try-catch로 감싸거나 throws로 예외를 던지는 것을 강제하지 않아도 됩니다.
class CustomException extends RuntimeException {
    // CustomException 객체를 생성할 때 호출되는 생성자입니다.
    // 예외 메시지를 문자열(String)로 받습니다.
    public CustomException(String message) {
        // super(message)는 부모 클래스인 RuntimeException의 생성자를 호출하는 코드입니다.
        // 이렇게 함으로써 우리가 전달한 예외 메시지가 RuntimeException 내부에 저장됩니다.
        // 나중에 이 예외 객체의 getMessage() 메소드를 호출하면 여기서 전달한 메시지를 얻을 수 있습니다.
        super(message);
    }
}