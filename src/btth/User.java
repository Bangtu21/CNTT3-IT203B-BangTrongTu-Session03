package btth;

import java.time.LocalDate;

public class User {
    private String id;
    private String email;
    private String password;
    private boolean verifiel;
    private LocalDate createAt;

    public User(String id, String email, String password, boolean verifiel, LocalDate createAt) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.verifiel = verifiel;
        this.createAt = createAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isVerifiel() {
        return verifiel;
    }

    public void setVerifiel(boolean verifiel) {
        this.verifiel = verifiel;
    }

    public LocalDate getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDate createAt) {
        this.createAt = createAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", verifiel=" + verifiel +
                ", createAt=" + createAt +
                '}';
    }
}
