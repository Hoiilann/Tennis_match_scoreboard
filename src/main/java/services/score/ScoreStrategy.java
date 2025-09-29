package services.score;

import dto.MatchInfoDto;
import enums.Points;

import java.util.List;

public interface ScoreStrategy {

    List<MatchInfoDto> calculateScore (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser);

    Points setNewPoint (Points point);

}
