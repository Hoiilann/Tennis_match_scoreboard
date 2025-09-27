package dto;

import entities.Player;
import enums.Points;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchInfoDto {

    private Player player;
    private int sets;
    private int games;
    private Points points;

    @Override
    public String toString() {
        return "MatchInfoDto{" +
                "games=" + games +
                ", player=" + player +
                ", sets=" + sets +
                ", points=" + points +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        MatchInfoDto that = (MatchInfoDto) o;
        return sets == that.sets && games == that.games && Objects.equals(player, that.player) && points == that.points;
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(player);
        result = 31 * result + sets;
        result = 31 * result + games;
        result = 31 * result + Objects.hashCode(points);
        return result;
    }
}
