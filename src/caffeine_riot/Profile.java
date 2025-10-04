/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caffeine_riot;

/**
 *
 * @author LENOVO
 */
public class Profile {
    private int id_user;
    private String username;
    private String password;
    private String nama_user;
    private String role_id;
    
public int getId() {
    return id_user;
}  
public void setId(int id) {
    this.id_user = id;
}            

public String getFullname() {
    return nama_user;
}

public void setFullname(String fullname) {
    this.nama_user = fullname;
}

public String getUsername() {
    return username;
}

public void setUsername(String username) {
    this.username = username;
}


public String getPassword() {
    return password;
}

public void setPassword(String password) {
    this.password = password;
}

public String getRole() {
    return role_id;
}

public void setRole(String role) {
    this.role_id = role;
}

  

    
}
