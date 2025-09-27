package services;

import dto.MatchInfoDto;
import enums.Points;

import java.util.ArrayList;
import java.util.List;

public class MatchScoreCalculationService {

    private static final int LAST_SET = 3;
    private static final int LAST_GAME_IN_SET = 7;
    private static final int GAME_STARTING_TIE_BREAK = 6;
    private static final int LAST_POINT_TIE_BREAK_WINNER = 7;
    private static final int LAST_POINT_TIE_BREAK_LOSER = 5;

    private static final String FIRST_STAGE = "firstStage";
    private static final String SECOND_STAGE = "secondStage";
    private static final String TAI_BREAK = "tai-break";

    private static final String WINNER = "Winner";
    private static final String LOSER = "Loser";

    public List<MatchInfoDto> calculateMatchScore (List<MatchInfoDto> matchInfoDto, int playerWins){
        int playerLoser = findLoser(playerWins);
        String stage = findOutPoint(matchInfoDto.get(playerWins).getPoints());
        return switch (stage) {
            case FIRST_STAGE -> calculateFirstStage(matchInfoDto, playerWins, playerLoser);
            case SECOND_STAGE -> calculateSecondStage(matchInfoDto, playerWins, playerLoser);
            case TAI_BREAK -> calculateTaiBreak(matchInfoDto, playerWins, playerLoser);
            default -> matchInfoDto;
        };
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

    private List<MatchInfoDto> calculateFirstStage (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        if(matchInfoDto.get(playerWins).getPoints() == Points.POINT_40) {
            matchInfoDto = setNewGameOrNewSet(matchInfoDto,playerWins,playerLoser);
        } else if (matchInfoDto.get(playerWins).getPoints() == Points.POINT_30 && matchInfoDto.get(playerLoser).getPoints() == Points.POINT_40) {
                matchInfoDto.get(playerWins).setPoints(Points.POINT_DEUCE);
                matchInfoDto.get(playerLoser).setPoints(Points.POINT_DEUCE);
            } else {
                matchInfoDto.get(playerWins).setPoints(setNewPointFirstStage(matchInfoDto.get(playerWins).getPoints()));
            }

        return matchInfoDto;
    }

    private List<MatchInfoDto> calculateSecondStage (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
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

    private List<MatchInfoDto> calculateTaiBreak (List<MatchInfoDto> matchInfoDto, int playerWins, int playerLoser) {
        if (Integer.parseInt(matchInfoDto.get(playerWins).getPoints().getPoint())+1 == LAST_POINT_TIE_BREAK_WINNER
         && Integer.parseInt(matchInfoDto.get(playerLoser).getPoints().getPoint()) <= LAST_POINT_TIE_BREAK_LOSER) {
            matchInfoDto = setNewGameOrNewSet(matchInfoDto,playerWins,playerLoser);
        } else if (matchInfoDto.get(playerWins).getPoints() == Points.POINT_TIE_BREAK_5
                && matchInfoDto.get(playerLoser).getPoints() == Points.POINT_TIE_BREAK_6) {
            matchInfoDto.get(playerWins).setPoints(Points.POINT_TIE_BREAK_0);
            matchInfoDto.get(playerLoser).setPoints(Points.POINT_TIE_BREAK_0);
        } else {
            matchInfoDto.get(playerWins).setPoints(setNewPointTaiBreak(matchInfoDto.get(playerWins).getPoints()));
        }
        return matchInfoDto;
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

    private Points setNewPointFirstStage(Points point) {
        return switch (point) {
            case POINT_0 -> Points.POINT_15;
            case POINT_15 -> Points.POINT_30;
            case POINT_30 -> Points.POINT_40;
            default -> point;
        };
    }

    private Points setNewPointTaiBreak (Points point) {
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

    private List<MatchInfoDto> setNewGameOrNewSet (List<MatchInfoDto> matchInfoDto,int playerWins, int playerLoser) {
        if(matchInfoDto.get(playerWins).getGames()+1 != LAST_GAME_IN_SET) {
            matchInfoDto = setNewGame(matchInfoDto,playerWins,playerLoser);
        } else {
            return updateSetOrCreateTaiBreak(matchInfoDto,playerWins,playerLoser,
                                   matchInfoDto.get(playerWins).getSets()+1,0,Points.POINT_0,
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

    private int findLoser(int playerWins) {
        if (playerWins == 0) {
            return 1;
        } else {
            return 0;
        }
    }
}
