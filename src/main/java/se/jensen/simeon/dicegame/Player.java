package se.jensen.simeon.dicegame;

public class Player {
    //Attribut
    private String firstName;
    private String lastName;
    private int score = 0;

    //Setters & getters
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Förnamnet kan inte vara tomt tyvärr.");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Efternamnet kan inte vara tomt tyvärr.");
        }
        this.lastName = lastName;
    }

    public int score() {
        return score;
    }

    //Metoder:

    /*=====================
    Fullt namn
    ======================*/
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /*=====================
    Lägg till poäng
    ======================*/
    public void addToScore(int score) {
        this.score += score;
    }
}
