public class Voter extends User {

    private int age;
    private int registrationNumber;
    private boolean hasVoted;

    public Voter(
            String name,
            String email,
            String password,
            String voterId,
            int age,
            int registrationNumber
    ) {
        super(name, email, password, voterId);

        if (age < 18) {
            throw new IllegalArgumentException("Voter must be at least 18 years old");
        }
        if (registrationNumber < 1) {
            throw new IllegalArgumentException("Registration number must be at least 1");
        }

        this.age = age;
        this.registrationNumber = registrationNumber;
        this.hasVoted = false;
    }

    public int getAge() {
        return age;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public boolean hasVoted() {
        return hasVoted;
    }

    public void markAsVoted() {
        this.hasVoted = true;
    }
}
