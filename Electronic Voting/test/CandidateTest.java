import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CandidateTest {

    @Test
    void candidateHasNameTest() {
        Candidate candidate = new Candidate("John", PoliticalParty.APC, 1);
        assertEquals("John", candidate.getName());
    }

    @Test
    void candidateIdIsReturnedCorrectly() {
        Candidate candidate = new Candidate("John", PoliticalParty.APC, 23);
        assertEquals(23, candidate.getCandidateId());
    }

    @Test
    void candidateGetPoliticalPartyTest() {
        Candidate candidate = new Candidate("John", PoliticalParty.APC, 10);
        assertEquals(PoliticalParty.APC, candidate.getParty());
    }

    @Test
    void addVoteIncrementsVoteCount() {
        Candidate candidate = new Candidate("John", PoliticalParty.APC, 1);
        candidate.addVote();
        assertEquals(1, candidate.getVoteCount());
    }

    @Test
    void multipleVotesAccumulateCorrectly() {
        Candidate candidate = new Candidate("John", PoliticalParty.APC, 1);
        candidate.addVote();
        candidate.addVote();
        candidate.addVote();
        assertEquals(3, candidate.getVoteCount());
    }
}
