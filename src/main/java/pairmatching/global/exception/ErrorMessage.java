package pairmatching.global.exception;

public enum ErrorMessage {

    INVALID_INPUT("[ERROR] " + "입력값이 올바르지 않습니다."),
    INVALID_COURSE("[ERROR] " + "잘못된 과정이름 입니다."),
    INVALID_LEVEL("[ERROR] " + "잘못된 레벨 입니다."),
    INVALID_MISSION("[ERROR] " + "잘못된 미션 입니다."),

    ID_SET_FAIL("[ERROR] " + "id 세팅 실패");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
