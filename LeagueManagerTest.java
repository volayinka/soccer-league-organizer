

import com.teamtreehouse.model.Player;
import com.teamtreehouse.model.Team;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LeagueManagerTest {


    @Test
    void playerAt35InchesIsInFirstRange()
    {
        Team team = new Team( "49ers", "Coach Viola");
        Player player = new Player( "Kenny","Smith", 35, true);
        team.addPlayer(player);

        Map<String, List<Player>> ranges = LeagueManager.groupPlayersByHeight(team);
        assertTrue(ranges.get("35-40 inches").contains(player));
    }
}
