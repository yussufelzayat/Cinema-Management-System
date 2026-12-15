package model;

public class Admin extends Employee {

    public Admin(int userID, String name, String email, String password,
                 double salary, String hireDate) {

        super(userID, name, email, password, salary, hireDate);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    public void addMovie() {

    }

    public void updateMovie() {

    }

    public void deleteMovie() {

    }

    public void manageShows() {

    }
}