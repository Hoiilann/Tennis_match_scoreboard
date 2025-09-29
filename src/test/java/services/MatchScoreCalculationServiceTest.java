package services;

import dto.MatchInfoDto;
import entities.Player;
import enums.Points;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import services.score.MatchScoreCalculationService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class MatchScoreCalculationServiceTest {

    private final MatchScoreCalculationService matchScoreCalculationService = new MatchScoreCalculationService();



    @ParameterizedTest
    @MethodSource("getPropertyArguments")
    void checkPoints (List<MatchInfoDto> argument, int playerWins, List<MatchInfoDto> expectedValue) {
        List<MatchInfoDto> actualResult = matchScoreCalculationService.calculateMatchScore(argument,playerWins);

        assertEquals(expectedValue,actualResult);
    }


    static Stream<Arguments> getPropertyArguments () {
        return Stream.of(
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_15),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_30),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_40))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_DEUCE),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_DEUCE))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_40),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,1,Points.POINT_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,0,Points.POINT_ADVANTAGE),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_DISADVANTAGE))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,1,Points.POINT_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,5,Points.POINT_40),
                                        new MatchInfoDto(new Player(2,"Player2"),0,6,Points.POINT_0))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,6,Points.POINT_TIE_BREAK_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,6,Points.POINT_TIE_BREAK_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,6,Points.POINT_TIE_BREAK_5),
                                        new MatchInfoDto(new Player(2,"Player2"),0,6,Points.POINT_TIE_BREAK_6))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,6,Points.POINT_TIE_BREAK_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,6,Points.POINT_TIE_BREAK_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,6,Points.POINT_TIE_BREAK_6),
                                        new MatchInfoDto(new Player(2,"Player2"),0,6,Points.POINT_TIE_BREAK_5))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),1,0,Points.POINT_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))
                                )
                ),
                Arguments.of(new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),0,6,Points.POINT_40),
                                        new MatchInfoDto(new Player(2,"Player2"),0,5,Points.POINT_0))),
                        0,new ArrayList<>
                                (List.of(
                                        new MatchInfoDto(new Player(1,"Player1"),1,0,Points.POINT_0),
                                        new MatchInfoDto(new Player(2,"Player2"),0,0,Points.POINT_0))
                                )
                )
        );
    }

}