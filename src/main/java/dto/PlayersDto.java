package dto;

import entities.Player;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class PlayersDto {

    private String message;
    private Player playerOne;
    private Player playerTwo;

    @Override
    public String toString() {
        return "PlayersDto{" +
                "message='" + message + '\'' +
                ", playerOne=" + playerOne +
                ", playerTwo=" + playerTwo +
                '}';
    }
}
