import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ElectionTest {

    @Test
    void electionNameIsReturnedCorrectly() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);

        String actualName = election.getElectionName();

        assertEquals("2027 Presidential Election", actualName);
    }

    @Test
    void electionLevelIsReturnedCorrectly() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);

        ElectionLevel actualLevel = election.getElectionLevel();

        assertEquals(ElectionLevel.PRESIDENTIAL, actualLevel);
    }

    @Test
    void candidatesCanBeAddedBeforeElectionStarts() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("Moses", PoliticalParty.LP, 101);
        Candidate c2 = new Candidate("John", PoliticalParty.APC, 102);

        election.addCandidate(c1);
        election.addCandidate(c2);

        assertEquals(2, election.getNumberOfCandidates());
        assertTrue(election.getCandidates().contains(c1));
        assertTrue(election.getCandidates().contains(c2));
    }

    @Test
    void cannotAddCandidatesAfterElectionStarts() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("Moses", PoliticalParty.LP, 101);
        Candidate c2 = new Candidate("John", PoliticalParty.APC, 102);
        Candidate c3 = new Candidate("Peter", PoliticalParty.PDP, 103);

        election.addCandidate(c1);
        election.addCandidate(c2);
        election.startElection();

        election.addCandidate(c3);

        assertEquals(2, election.getNumberOfCandidates());
        assertFalse(election.getCandidates().contains(c3));
    }

    @Test
    void electionStatusChangesOnStartAndEnd() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("John", PoliticalParty.LP, 101);

        election.addCandidate(c1); ;
        assertFalse(election.isActive());

        election.startElection();
        assertTrue(election.isActive());

        election.endElection();
        assertFalse(election.isActive());
    }


    @Test
    void totalParticipantsIncrementsCorrectly() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);

        assertEquals(0, election.getTotalParticipants());

        Voter voter = new Voter("John", "john@example.com", "password", "VOTER-1", 25, 1001);
        election.registerVoter(voter);

        Voter voter2 = new Voter("John", "john@example.com", "password", "VOTER-1", 25, 1001);
        election.registerVoter(voter2);


        assertEquals(2, election.getTotalParticipants());
    }

    @Test
    void winnerIsCorrectAfterVotes() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("Moses", PoliticalParty.LP, 101);
        Candidate c2 = new Candidate("John", PoliticalParty.APC, 102);

        election.addCandidate(c1);
        election.addCandidate(c2);
        election.startElection();

        c1.addVote();
        c1.addVote();
        c2.addVote();

        election.endElection();

        assertEquals(c1, election.getWinner());
    }

    @Test
    void winnerIsNullIfNoVotes() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("Moses", PoliticalParty.LP, 101);
        Candidate c2 = new Candidate("John", PoliticalParty.APC, 102);

        election.addCandidate(c1);
        election.addCandidate(c2);
        election.startElection();
        election.endElection();

        assertNull(election.getWinner());
    }

    @Test
    void displayResultsDoesNotThrowException() {
        Election election = new Election("2027 Presidential Election", ElectionLevel.PRESIDENTIAL);
        Candidate c1 = new Candidate("Moses", PoliticalParty.LP, 101);
        Candidate c2 = new Candidate("John", PoliticalParty.APC, 102);

        election.addCandidate(c1);
        election.addCandidate(c2);

        assertDoesNotThrow(() -> election.displayResults());
    }
}
