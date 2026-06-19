package low_level_design_patterns.digitalWalletServices.entity;

import java.util.UUID;

public class User {
    private String userId;
    private String name;
    private String email;
    private String phone;

    public User(String name, String email, String phone) {
        this.userId = UUID.randomUUID().toString();
        this.name   = name;
        this.email  = email;
        this.phone  = phone;
    }

    public String getUserId() { return userId; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getPhone()  { return phone; }

}
