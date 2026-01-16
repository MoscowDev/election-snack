import java.util.ArrayList;
import java.util.List;

public class Election {

    private String electionName;
    private ElectionLevel electionLevel;
    private boolean isActive;
    private List<Candidate> candidates;
    private List<Voter> registeredVoters;

    public Election(String electionName, ElectionLevel electionLevel) {
        this.electionName = electionName;
        this.electionLevel = electionLevel;
        this.isActive = false;
        this.candidates = new ArrayList<>();
        this.registeredVoters = new ArrayList<>();
    }

    public String getElectionName() {
        return electionName;
    }

    public void setElectionName(String electionName) {
        this.electionName = electionName;
    }

    public ElectionLevel getElectionLevel() {
        return electionLevel;
    }

    public void setElectionLevel(ElectionLevel electionLevel) {
        this.electionLevel = electionLevel;
    }

    public boolean isActive() {
        return isActive;
    }

    public List<Candidate> getCandidates() {
        return candidates;
    }

    public List<Voter> getRegisteredVoters() {
        return registeredVoters;
    }

    public void addCandidate(Candidate candidate) {
        if (!isActive) {
            candidates.add(candidate);
        }
    }

    public void registerVoter(Voter voter) {
        registeredVoters.add(voter);
    }

    public void startElection() {
        if (!isActive && !candidates.isEmpty()) {
            isActive = true;
        }
    }

    public void endElection() {
        isActive = false;
    }

    public Candidate getWinner() {
        Candidate winner = null;
        int highestVotes = 0;

        for (Candidate candidate : candidates) {
            if (candidate.getVoteCount() > highestVotes) {
                highestVotes = candidate.getVoteCount();
                winner = candidate;
            }
        }
        return winner;
    }

    public void displayResults() {
        for (Candidate candidate : candidates) {
            System.out.println(candidate.getCandidateInfo());
        }
    }

    public int getTotalParticipants() {
        return registeredVoters.size();
    }

    public int getNumberOfCandidates() {
        return candidates.size();
    }

}
