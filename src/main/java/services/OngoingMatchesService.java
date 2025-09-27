package services;

import dto.MatchInfoDto;
import dto.PlayersDto;
import enums.Points;

import java.util.*;

public class OngoingMatchesService {

    private static OngoingMatchesService ongoingMatchesService;
    private final Map<UUID, List<MatchInfoDto>> matches;

    public OngoingMatchesService() {
        matches = new HashMap<>();
    }

    public static OngoingMatchesService getInstance() {
        if (ongoingMatchesService == null) {
            ongoingMatchesService = new OngoingMatchesService();
        }
        return ongoingMatchesService;
    }

    public UUID generateNewMatch(PlayersDto playersDto) {
        UUID newUUID = UUID.randomUUID();
        List<MatchInfoDto>  newMatchInfoDto= new ArrayList<>();
        newMatchInfoDto.add(MatchInfoDto.builder()
                                        .player(playersDto.getPlayerOne())
                                        .sets(0)
                                        .games(0)
                                        .points(Points.POINT_0)
                                        .build());
        newMatchInfoDto.add(MatchInfoDto.builder()
                                        .player(playersDto.getPlayerTwo())
                                        .sets(0)
                                        .games(0)
                                        .points(Points.POINT_0)
                                        .build());
        matches.put(newUUID, newMatchInfoDto);
        return newUUID;
    }

    public List<MatchInfoDto> getMatchByUUID (UUID newUUID){
        return matches.get(newUUID);
    }

    public void deleteMatchByUUID (UUID newUUID) {matches.remove(newUUID);}
}
