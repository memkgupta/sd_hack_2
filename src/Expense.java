import java.sql.Timestamp;
import java.util.List;

public class Expense {
    private int id;
    private String userId; // paid by
    private double amount;
    private String description;
    private List<String> participants;
    private Timestamp createdAt;

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", participants=" + participants +
                ", createdAt=" + createdAt +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Expense other = (Expense) obj;
        return this.id == other.id; // compare only id
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
