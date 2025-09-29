package services.score.stages;

import dto.MatchInfoDto;
import enums.Points;
import services.score.ScoreStrategy;

import java.util.List;

public class TaiBreak extends Stage implements ScoreStrategy {
    @Override
    public List<MatchInfoDto> calculateScore(List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        if (Integer.parseInt(matchInfoDto.get(playerWins).getPoints().getPoint())+1 == LAST_POINT_TIE_BREAK_WINNER
                && Integer.parseInt(matchInfoDto.get(playerLoser).getPoints().getPoint()) <= LAST_POINT_TIE_BREAK_LOSER) {
            matchInfoDto = setNewGameOrNewSet(matchInfoDto,playerWins,playerLoser);
        } else if (matchInfoDto.get(playerWins).getPoints() == Points.POINT_TIE_BREAK_5
                && matchInfoDto.get(playerLoser).getPoints() == Points.POINT_TIE_BREAK_6) {
            matchInfoDto.get(playerWins).setPoints(Points.POINT_TIE_BREAK_0);
            matchInfoDto.get(playerLoser).setPoints(Points.POINT_TIE_BREAK_0);
        } else {
            matchInfoDto.get(playerWins).setPoints(setNewPoint(matchInfoDto.get(playerWins).getPoints()));
        }
        return matchInfoDto;
    }

    @Override
    public Points setNewPoint(Points point) {
        return switch (point) {
            case POINT_TIE_BREAK_0 -> Points.POINT_TIE_BREAK_1;
            case POINT_TIE_BREAK_1 -> Points.POINT_TIE_BREAK_2;
            case POINT_TIE_BREAK_2 -> Points.POINT_TIE_BREAK_3;
            case POINT_TIE_BREAK_3 -> Points.POINT_TIE_BREAK_4;
            case POINT_TIE_BREAK_4 -> Points.POINT_TIE_BREAK_5;
            case POINT_TIE_BREAK_5 -> Points.POINT_TIE_BREAK_6;
            default -> point;
        };
    }
}
