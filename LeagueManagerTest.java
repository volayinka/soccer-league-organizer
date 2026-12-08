

import com.teamtreehouse.model.Player;
import com.teamtreehouse.model.Team;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LeagueManagerTest {


    @Test
    void playerAt35InchesIsInFirstRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "Kenny","Smith", 35, true);
        team.addPlayer(player);

        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("35-40 inches").contains(player));
    }

    @Test
    void playerAt40InchesIsInFirstRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "Mike","Evans", 40, true);
        team.addPlayer(player);

        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("35-40 inches").contains(player));
    }


    @Test
    void playerAt41InchesIsInSecondRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "Deebo","Samuel", 41, true);
        team.addPlayer(player);
        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("41-46 inches").contains(player));
    }

    @Test
    void playerAt47InchesIsInThirdRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "George","Kittle", 47, true);
        team.addPlayer(player);
        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("47-50 inches").contains(player));

    }

    @Test
    void playerAt50InchesIsInThirdRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "Kyle","Juszczyk", 50, true);
        team.addPlayer(player);
        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("47-50 inches").contains(player));
    }

    @Test
    void playerAt41InchesIsNotInFirstRange() {
        Team team = new Team( "49ers", "Coach");
        Player player = new Player( "Trent","Williams", 41, false);
        team.addPlayer(player);
        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertFalse(ranges.get("35-40 inches").contains(player));
    }
}

