public class Driver {
    String fullName;
    int experience;

    public Driver(String fullName, int experience) {
        this.fullName = fullName;
        this.experience = experience;
    }

    @Override
    public String toString() {
        return fullName + " (стаж: " + experience + " лет)";
    }
}