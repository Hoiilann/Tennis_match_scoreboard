package services.score.stages;

import dto.MatchInfoDto;
import enums.Points;

import java.util.List;

public abstract class Stage {

    static final int LAST_GAME_IN_SET = 7;
    static final int GAME_STARTING_TIE_BREAK = 6;
    static final int LAST_POINT_TIE_BREAK_WINNER = 7;
    static final int LAST_POINT_TIE_BREAK_LOSER = 5;

    public List<MatchInfoDto> calculateScore (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        return matchInfoDto;
    }

    public Points setNewPoint (Points point) {
        return point;
    };

    public List<MatchInfoDto> setNewGameOrNewSet (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        if(matchInfoDto.get(playerWins).getGames()+1 != LAST_GAME_IN_SET) {
            matchInfoDto = setNewGame(matchInfoDto,playerWins,playerLoser);
        } else {
            return updateSetOrCreateTaiBreak(matchInfoDto,playerWins,playerLoser,
                    matchInfoDto.get(playerWins).getSets()+1,0, Points.POINT_0,
                    matchInfoDto.get(playerLoser).getSets(),0,Points.POINT_0);
        }
        return matchInfoDto;
    }

    private List<MatchInfoDto> setNewGame(List<MatchInfoDto> matchInfoDto,int playerWins, int playerLoser) {
        matchInfoDto.get(playerWins).setGames(matchInfoDto.get(playerWins).getGames()+1);
        matchInfoDto.get(playerWins).setPoints(Points.POINT_0);
        matchInfoDto.get(playerLoser).setPoints(Points.POINT_0);
        if(matchInfoDto.get(playerWins).getGames() == GAME_STARTING_TIE_BREAK
                && matchInfoDto.get(playerLoser).getGames() == GAME_STARTING_TIE_BREAK) {
            return updateSetOrCreateTaiBreak(matchInfoDto,playerWins,playerLoser,
                    matchInfoDto.get(playerWins).getSets(),GAME_STARTING_TIE_BREAK,Points.POINT_TIE_BREAK_0,
                    matchInfoDto.get(playerLoser).getSets(),GAME_STARTING_TIE_BREAK,Points.POINT_TIE_BREAK_0);
        }
        return matchInfoDto;
    }

    private List<MatchInfoDto> updateSetOrCreateTaiBreak(List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser,
                                                         int setsWinner, int gamesWinner, Points pointsWinner,
                                                         int setsLoser, int gamesLoser, Points pointsLoser) {
        matchInfoDto.get(playerWins).setSets(setsWinner);
        matchInfoDto.get(playerWins).setGames(gamesWinner);
        matchInfoDto.get(playerWins).setPoints(pointsWinner);

        matchInfoDto.get(playerLoser).setSets(setsLoser);
        matchInfoDto.get(playerLoser).setGames(gamesLoser);
        matchInfoDto.get(playerLoser).setPoints(pointsLoser);
        return matchInfoDto;
    }
}
