public class Candidate {

    private final String name;
    private final PoliticalParty party;
    private final int candidateId;
    private int voteCount;

    public Candidate(String name, PoliticalParty party, int candidateId) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");
        if (party == null) throw new IllegalArgumentException("Party required");

        this.name = name;
        this.party = party;
        this.candidateId = candidateId;
        this.voteCount = 0;
    }

    public String getName() {
        return name;
    }

    public PoliticalParty getParty() {
        return party;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void addVote() {
        voteCount++;
    }

    public String getCandidateInfo() {
        return "Candidate ID: " + candidateId +
                ", Name: " + name +
                ", Party: " + party +
                ", Votes: " + voteCount;
    }
}
