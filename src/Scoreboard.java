import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Scoreboard
{
    private int points1;
    private int points2;
    private String team1;
    private String team2;
    private String activeTeam;

    Scoreboard(String one, String two)
    {
        team1 = one;
        team2 = two;
        activeTeam = one;
    }

    public void recordPlay(int score)
    {
        if(team1.equals(activeTeam))
        {
            points1 += score;
        }
        if(team2.equals(activeTeam))
        {
            points2 += score;
        }
        if(score == 0)
        {
            if(activeTeam.equals(team1)) activeTeam = team2;
            else if(activeTeam.equals(team2)) activeTeam = team1;
        }
    }

    public String getScore()
    {
        return points1 + "-" + points2 + "-" + activeTeam;
    }

    public String win()
    {
        if (points1 > points2) return team1;
        if (points2 > points1) return team2;
        return "DRAW";
    }
}

