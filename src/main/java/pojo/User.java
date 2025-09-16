package pojo;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

@Log
public class User {

    @Getter
    @Setter
    private int id;
    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String firstName;
    @Getter
    @Setter
    private String lastName;
    @Getter
    @Setter
    private String email;
    @Getter
    @Setter
    private String password;
    @Getter
    @Setter
    private String phone;
    @Getter
    @Setter
    private int userStatus = 0;


}
