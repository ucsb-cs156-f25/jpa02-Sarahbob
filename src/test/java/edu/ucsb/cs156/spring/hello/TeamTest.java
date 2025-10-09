package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;
    Team team1;
    Team team2;
    Team team3;
    Team team4;
    Team t;
    int notTeam;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");
        team1 = new Team("team one");
        team2 = new Team("team two");
        team3 = new Team("team one");
        team4 = new Team("team two");
        t = new Team("t");

        team1.addMember("Alice");
        team1.addMember("Abigail");  
        team1.addMember("Annie");

        team2.addMember("Bob");
        team2.addMember("Billy");
        team2.addMember("Brian");

        team3.addMember("Alice");
        team3.addMember("Abigail");  
        team3.addMember("Annie");

        team4.addMember("Alice");
        team4.addMember("Abigail");  
        team4.addMember("Annie");

        notTeam = 2;
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_boolean() {
        assertTrue(team.equals(team));
        assertTrue(team1.equals(team3));
        assertFalse(team1.equals(team2));
        assertFalse(team1.equals(notTeam));
        assertFalse(team2.equals(team4));
    }

    @Test
    public void hashCode_correct() {
        int result = t.hashCode();
        int expectedResult = 117;
        assertEquals(expectedResult, result);
    }
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
