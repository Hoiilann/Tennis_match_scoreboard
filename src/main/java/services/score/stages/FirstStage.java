package services.score.stages;

import dto.MatchInfoDto;
import enums.Points;
import services.score.ScoreStrategy;

import java.util.List;

public class FirstStage extends Stage implements ScoreStrategy {

    @Override
    public List<MatchInfoDto> calculateScore(List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        if(matchInfoDto.get(playerWins).getPoints() == Points.POINT_40) {
            matchInfoDto = setNewGameOrNewSet(matchInfoDto,playerWins,playerLoser);
        } else if (matchInfoDto.get(playerWins).getPoints() == Points.POINT_30 && matchInfoDto.get(playerLoser).getPoints() == Points.POINT_40) {
            matchInfoDto.get(playerWins).setPoints(Points.POINT_DEUCE);
            matchInfoDto.get(playerLoser).setPoints(Points.POINT_DEUCE);
        } else {
            matchInfoDto.get(playerWins).setPoints(setNewPoint(matchInfoDto.get(playerWins).getPoints()));
        }

        return matchInfoDto;
    }

    @Override
    public Points setNewPoint(Points point) {
        return switch (point) {
            case POINT_0 -> Points.POINT_15;
            case POINT_15 -> Points.POINT_30;
            case POINT_30 -> Points.POINT_40;
            default -> point;
        };
    }
}
