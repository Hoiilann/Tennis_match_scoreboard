package services.score;

import dto.MatchInfoDto;
import enums.Points;
import services.score.stages.FirstStage;
import services.score.stages.SecondStage;
import services.score.stages.TaiBreak;

import java.util.ArrayList;
import java.util.List;

public class MatchScoreCalculationService {

    private static final int LAST_SET = 3;

    private static final String FIRST_STAGE = "firstStage";
    private static final String SECOND_STAGE = "secondStage";
    private static final String TAI_BREAK = "tai-break";

    private static final String WINNER = "Winner";
    private static final String LOSER = "Loser";

    public List<MatchInfoDto> calculateMatchScore (List<MatchInfoDto> matchInfoDto, int playerWins){
        int playerLoser = findLoser(playerWins);
        String stage = findOutPoint(matchInfoDto.get(playerWins).getPoints());
        switch (stage) {
            case FIRST_STAGE -> {
                FirstStage firstStage = new FirstStage();
                return firstStage.calculateScore(matchInfoDto, playerWins, playerLoser);
            }
            case SECOND_STAGE -> {
                SecondStage secondStage = new SecondStage();
                return secondStage.calculateScore(matchInfoDto, playerWins, playerLoser);
            }
            case TAI_BREAK -> {
                TaiBreak taiBreak = new TaiBreak();
                return taiBreak.calculateScore(matchInfoDto, playerWins, playerLoser);
            }
            default -> {
                return matchInfoDto;
            }
        }
    }

    public List<String> defineWinner(List<MatchInfoDto> matchInfoDto){
        List<String> resultsOfMatch = new ArrayList<>();
        if(matchInfoDto.get(0).getSets() == LAST_SET){
            resultsOfMatch.add(WINNER);
            resultsOfMatch.add(LOSER);
        } else if(matchInfoDto.get(1).getSets() == LAST_SET) {
            resultsOfMatch.add(LOSER);
            resultsOfMatch.add(WINNER);
        }
        return resultsOfMatch;
    }

    private String findOutPoint(Points point) {
        return switch (point) {
            case POINT_0, POINT_15, POINT_30, POINT_40 -> FIRST_STAGE;
            case POINT_ADVANTAGE,POINT_DISADVANTAGE,POINT_DEUCE -> SECOND_STAGE;
            case POINT_TIE_BREAK_0,POINT_TIE_BREAK_1,
                 POINT_TIE_BREAK_2, POINT_TIE_BREAK_3,
                 POINT_TIE_BREAK_4,POINT_TIE_BREAK_5,
                 POINT_TIE_BREAK_6-> TAI_BREAK;
        };
    }

    private int findLoser(int playerWins) {
        if (playerWins == 0) {
            return 1;
        } else {
            return 0;
        }
    }
}
