package entities;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;
import java.util.Objects;

@Setter
@Getter
@Entity
@Table(name = "PLAYERS")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private long id;
    @Column(name = "NAME")
    private String name;
    @OneToMany(
            cascade = {CascadeType.DETACH,
                       CascadeType.MERGE,
                       CascadeType.PERSIST,
                       CascadeType.REFRESH},
            mappedBy = "playerOne",
            fetch = FetchType.LAZY
    )
    private List<Match> matchesWithPlayersOne;
    @OneToMany(
            cascade = {CascadeType.DETACH,
                    CascadeType.MERGE,
                    CascadeType.PERSIST,
                    CascadeType.REFRESH},
            mappedBy = "playerTwo",
            fetch = FetchType.LAZY
    )
    private List<Match> matchesWithPlayersTwo;
    @OneToMany(
            cascade = {CascadeType.DETACH,
                    CascadeType.MERGE,
                    CascadeType.PERSIST,
                    CascadeType.REFRESH},
            mappedBy = "winner",
            fetch = FetchType.LAZY
    )
    private List<Match> matchesWithWinners;

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public Player() {
    }

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Player player = (Player) o;
        return id == player.id && Objects.equals(name, player.name) && Objects.equals(matchesWithPlayersOne, player.matchesWithPlayersOne) && Objects.equals(matchesWithPlayersTwo, player.matchesWithPlayersTwo) && Objects.equals(matchesWithWinners, player.matchesWithWinners);
    }

    @Override
    public int hashCode() {
        int result = Long.hashCode(id);
        result = 31 * result + Objects.hashCode(name);
        result = 31 * result + Objects.hashCode(matchesWithPlayersOne);
        result = 31 * result + Objects.hashCode(matchesWithPlayersTwo);
        result = 31 * result + Objects.hashCode(matchesWithWinners);
        return result;
    }
}
