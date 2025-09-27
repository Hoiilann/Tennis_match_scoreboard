package services;

import dao.TennisMatchDao;
import dto.MatchDto;
import dto.PlayersDto;
import entities.Match;

import java.util.List;

public class BaseConnectionService {

    private final TennisMatchDao tennisMatchDao = new TennisMatchDao();

    public PlayersDto createPlayers(String playerOne, String playerTwo) {
        if (playerOne.equals(playerTwo)){
            return PlayersDto.builder().message("Имена игроков одинаковы")
                                       .playerOne(null)
                                       .playerTwo(null)
                                       .build();
        } else {
            return PlayersDto.builder().message("Игроки нашлись/созданы")
                                       .playerOne(tennisMatchDao.createPlayer(playerOne))
                                       .playerTwo(tennisMatchDao.createPlayer(playerTwo))
                                       .build();
        }
    }

    public void insertFinishedMatch (MatchDto matchDto) {
        tennisMatchDao.insertFinishedMatch(matchDto);
    }

    public List<Match> getAllMatches (int page) {
        int idFrom = 5*(page - 1) + 1;
        int idTo = 5*page;
        return tennisMatchDao.getAllMatches(idFrom,idTo);
    }

    public List<Match> getAllMatchesByName (int page, String name) {
        int idFrom = 5*(page - 1) + 1;
        int idTo = 5*page;
        return tennisMatchDao.getAllMatchesByName(idFrom,idTo,name);
    }

}
