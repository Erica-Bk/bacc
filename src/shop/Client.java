package shop;

import java.sql.Date;

public class Client {
    int idClient;
    String email;
    String name;
    String forename;
    Date birthday;
    String password;
    Date recordDate;

    public Client() {}

    public Client(int idClient, String email, String name, String forename, Date birthday, String password, Date recordDate) {
        this.idClient = idClient;
        this.email = email;
        this.name = name;
        this.forename = forename;
        this.birthday = birthday;
        this.password = password;
        this.recordDate = recordDate;
    }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getForename() { return forename; }
    public void setForename(String forename) { this.forename = forename; }

    public Date getBirthday() { return birthday; }
    public void setBirthday(Date birthday) { this.birthday = birthday; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Date getRecordDate() { return recordDate; }
    public void setRecordDate(Date recordDate) { this.recordDate = recordDate; }
}
