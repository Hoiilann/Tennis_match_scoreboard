package enums;

import lombok.Getter;

@Getter
public enum Points {

    POINT_0("0"),
    POINT_15("15"),
    POINT_30("30"),
    POINT_40("40"),
    POINT_DEUCE("deuce"),
    POINT_ADVANTAGE("advantage"),
    POINT_DISADVANTAGE(" "),
    POINT_TIE_BREAK_0("0"),
    POINT_TIE_BREAK_1("1"),
    POINT_TIE_BREAK_2("2"),
    POINT_TIE_BREAK_3("3"),
    POINT_TIE_BREAK_4("4"),
    POINT_TIE_BREAK_5("5"),
    POINT_TIE_BREAK_6("6");

    private final String point;

    Points(String point) {
        this.point = point;
    }


}
