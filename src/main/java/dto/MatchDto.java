package dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchDto {

    private long playerOneId;
    private long playerTwoId;
    private long winnerId;

    @Override
    public String toString() {
        return "MatchDto{" +
                "playerOneId=" + playerOneId +
                ", playerTwoId=" + playerTwoId +
                ", winnerId=" + winnerId +
                '}';
    }
}
