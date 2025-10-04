package alvitogamestore.reflection.data;

public enum Gender {
    Male("Male"),
    Female("Female");

    private final String description;

    Gender(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
