import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VoterTest {

    @Test
    void voterPropertiesAreSetCorrectly() {
        Voter voter = new Voter("Alice", "alice@example.com", "password123", "VOTER-001", 25, 1001);

        assertEquals("Alice", voter.getName());
        assertEquals("alice@example.com", voter.getEmail());
        assertEquals("password123", voter.getPassword());
        assertEquals("VOTER-001", voter.getUserID());
        assertEquals(25, voter.getAge());
        assertEquals(1001, voter.getRegistrationNumber());
        assertFalse(voter.hasVoted());
    }

    @Test
    void voterCannotBeUnder18() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Voter("Bob", "bob@example.com", "pass123", "VOTER-002", 17, 1002));
        assertEquals("Voter must be at least 18 years old", exception.getMessage());
    }

    @Test
    void registrationNumberMustBeAtLeastOne() {
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                new Voter("Charlie", "charlie@example.com", "pass123", "VOTER-003", 20, 0)
        );
        assertEquals("Registration number must be at least 1", exception.getMessage());
    }

    @Test
    void markAsVotedSetsHasVotedTrue() {
        Voter voter = new Voter("Alice", "alice@example.com", "password123", "VOTER-001", 25, 1001);
        assertFalse(voter.hasVoted());
        voter.markAsVoted();

        assertTrue(voter.hasVoted());
    }
}
