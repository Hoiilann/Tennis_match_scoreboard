package services.score.stages;

import dto.MatchInfoDto;
import enums.Points;
import services.score.ScoreStrategy;

import java.util.List;

public class SecondStage extends Stage implements ScoreStrategy {
    @Override
    public List<MatchInfoDto> calculateScore(List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        switch (matchInfoDto.get(playerWins).getPoints()) {
            case POINT_DEUCE:{
                matchInfoDto.get(playerWins).setPoints(Points.POINT_ADVANTAGE);
                matchInfoDto.get(playerLoser).setPoints(Points.POINT_DISADVANTAGE);
                break;
            }
            case POINT_DISADVANTAGE: {
                matchInfoDto.get(playerWins).setPoints(Points.POINT_DEUCE);
                matchInfoDto.get(playerLoser).setPoints(Points.POINT_DEUCE);
                break;
            }
            default: {
                matchInfoDto = setNewGameOrNewSet(matchInfoDto,playerWins,playerLoser);
                break;
            }
        }
        return matchInfoDto;
    }

    @Override
    public Points setNewPoint(Points point) {
        return null;
    }
}
