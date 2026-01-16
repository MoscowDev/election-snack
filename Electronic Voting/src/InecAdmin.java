import java.util.ArrayList;
import java.util.List;

public class InecAdmin extends User {

    private final String role = "INEC_ADMIN";
    private List<Election> elections;

    public InecAdmin(String name, String email, String password, String userID) {
        super(name, email, password, userID);
        this.elections = new ArrayList<>();
    }

    public String getRole() {
        return role;
    }

    public Election createElection(String electionName, ElectionLevel level) {
        Election election = new Election(electionName, level);
        elections.add(election);
        return election;
    }

    public void addCandidate(Election election, Candidate candidate) {
        election.addCandidate(candidate);
    }

    public void removeCandidate(Election election, int candidateId) {
        election.getCandidates().removeIf(c -> c.getCandidateId() == candidateId);
    }

    public void registerVoter(Election election, Voter voter) {
        election.registerVoter(voter);
    }

    public void viewResults(Election election) {
        System.out.println("\n--- Election Results for " + election.getElectionName() + " ---");
        election.displayResults();
        Candidate winner = election.getWinner();
        if (winner != null) {
            System.out.println("\nWinner: " + winner.getName() + " (" + winner.getParty() + ")");
        } else {
            System.out.println("No votes cast yet.");
        }
    }

    public List<Election> getElections() {
        return elections;
    }
}
