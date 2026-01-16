import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        InecAdmin admin = new InecAdmin(
                "INEC Admin",
                "admin@inec.ng",
                "admin123",
                "INEC-001"
        );

        System.out.print("Enter election name: ");
        String electionName = scanner.nextLine();

        System.out.println("""
                Select election level:
                1 - PRESIDENTIAL
                2 - GUBERNATORIAL
                3 - SENATORIAL
                4 - HOUSE_OF_REPRESENTATIVES
                5 - HOUSE_OF_ASSEMBLY
                """);

        int levelChoice = scanner.nextInt();
        scanner.nextLine();

        ElectionLevel electionLevel = switch (levelChoice) {
            case 1 -> ElectionLevel.PRESIDENTIAL;
            case 2 -> ElectionLevel.GUBERNATORIAL;
            case 3 -> ElectionLevel.SENATORIAL;
            case 4 -> ElectionLevel.HOUSE_OF_REPRESENTATIVES;
            case 5 -> ElectionLevel.HOUSE_OF_ASSEMBLY;
            default -> ElectionLevel.PRESIDENTIAL;
        };

        Election election = admin.createElection(electionName, electionLevel);

        System.out.print("Enter number of candidates: ");
        int numCandidates = scanner.nextInt();
        scanner.nextLine();

        for (int count = 1; count <= numCandidates; count++) {
            System.out.print("Enter candidate " + count + " name: ");
            String candidateName = scanner.nextLine();

            System.out.println("""
                    Select political party:
                    1 - APC
                    2 - PDP
                    3 - LP
                    4 - NNPP
                    5 - APGA
                    """);

            int partyChoice = scanner.nextInt();
            scanner.nextLine();

            PoliticalParty party = switch (partyChoice) {
                case 1 -> PoliticalParty.APC;
                case 2 -> PoliticalParty.PDP;
                case 3 -> PoliticalParty.LP;
                case 4 -> PoliticalParty.NNPP;
                case 5 -> PoliticalParty.APGA;
                default -> PoliticalParty.APC;
            };

            Candidate candidate = new Candidate(candidateName, party, 100 + count);
            admin.addCandidate(election, candidate);
        }

        System.out.print("Enter number of voters: ");
        int numVoters = scanner.nextInt();
        scanner.nextLine();

        List<Voter> voters = new ArrayList<>();

        for (int count = 1; count <= numVoters; count++) {
            System.out.print("Enter voter " + count + " name: ");
            String voterName = scanner.nextLine();

            System.out.print("Enter voter " + count + " email: ");
            String voterEmail = scanner.nextLine();

            System.out.print("Enter voter " + count + " age: ");
            int voterAge = scanner.nextInt();
            scanner.nextLine();

            Voter voter = new Voter(
                    voterName,
                    voterEmail,
                    "password" + count,
                    "VOTER-" + count,
                    voterAge,
                    1000 + count
            );

            voters.add(voter);
        }

        election.startElection();

        for (Voter voter : voters) {
            System.out.println("\n" + voter.getName() + ", select a candidate:");

            for (int count = 0; count < election.getCandidates().size(); count++) {
                Candidate c = election.getCandidates().get(count);
                System.out.println((count + 1) + ". " + c.getName() + " (" + c.getParty() + ")");
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice >= 1 && choice <= election.getCandidates().size()) {

                if (!voter.hasVoted()) {
                    Candidate selected = election.getCandidates().get(choice - 1);
                    selected.addVote();
                    voter.markAsVoted();
                    System.out.println(voter.getName() + " voted for " + selected.getName());
                } else {
                    System.out.println("You have already voted.");
                }

            } else {
                System.out.println("Invalid choice.");
            }
        }

        election.endElection();

        System.out.println("\n=== OFFICIAL RESULTS ===");
        admin.viewResults(election);

        Candidate winner = election.getWinner();
        if (winner != null) {
            System.out.println("\nWinner: " + winner.getName() + " (" + winner.getParty() + ")");
        } else {
            System.out.println("\nNo votes were cast.");
        }
    }
}
