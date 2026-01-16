import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InecAdminTest {

    private InecAdmin admin;
    private Election election;

    @BeforeEach
    void setUp() {
        admin = new InecAdmin(
                "Admin User",
                "admin@inec.ng",
                "password123",
                "ADMIN001"
        );

        election = admin.createElection(
                "Presidential Election",
                ElectionLevel.PRESIDENTIAL
        );
    }

    @Test
    void testAdminRole() {
        assertEquals("INEC_ADMIN", admin.getRole());
    }

    @Test
    void testCreateElection() {
        assertNotNull(election);
        assertEquals("Presidential Election", election.getElectionName());
        assertEquals(ElectionLevel.PRESIDENTIAL, election.getElectionLevel());
        assertTrue(admin.getElections().contains(election));
    }

    @Test
    void testAddCandidate() {
        Candidate candidate = new Candidate("John Doe", PoliticalParty.APC, 1);

        admin.addCandidate(election, candidate);

        assertEquals(1, election.getCandidates().size());
        assertEquals("John Doe", election.getCandidates().get(0).getName());
    }

    @Test
    void testRemoveCandidate() {
        Candidate candidate1 = new Candidate("Moses", PoliticalParty.APC, 1);
        Candidate candidate2 = new Candidate("Haliyah", PoliticalParty.PDP, 2);

        admin.addCandidate(election, candidate1);
        admin.addCandidate(election, candidate2);

        admin.removeCandidate(election, 1);

        assertEquals(1, election.getCandidates().size());
        assertEquals(2, election.getCandidates().get(0).getCandidateId());
    }

    @Test
    void testRegisterVoter() {
        Voter voter = new Voter("Nissi Voter", "nissi@email.com", "pass123", "VOTER001", 25, 1001);

        admin.registerVoter(election, voter);


        assertEquals(1, election.getRegisteredVoters().size());
        assertEquals("Nissi Voter", election.getRegisteredVoters().get(0).getName());
    }

    @Test
    void testViewResultsDoesNotThrowException() {
        Candidate candidate = new Candidate("John Doe", PoliticalParty.APC, 1);
        admin.addCandidate(election, candidate);

        assertDoesNotThrow(() -> admin.viewResults(election));
    }

    @Test
    void testAdminCanManageMultipleElections() {
        Election secondElection = admin.createElection("Gubernatorial Election", ElectionLevel.GUBERNATORIAL);

        assertEquals(2, admin.getElections().size());
        assertTrue(admin.getElections().contains(secondElection));
    }
}
