import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class User {

    private String username;
    private String password;

    public void GetUserName(String username) {
        this.username = username;
    }
    public void GetPassword(String password) {
        this.password = password;
    }

}


