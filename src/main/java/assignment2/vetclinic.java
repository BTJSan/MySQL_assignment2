package assignment2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class vetclinic {

    static final String url = "jdbc:mysql://localhost:3306/vetclinic";

    static void main() {
        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            String sql = "select * from pet";

            try (Statement statement = conn.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)) {

                while (resultSet.next()) {
                    IO.println(resultSet.getInt(1) + ": "
                            + resultSet.getString(2) + " "
                            + resultSet.getString(3) + " "
                            + resultSet.getInt(4));
                }
            }




        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String petName = IO.readln("Ange namn på husdjuret: ");
        IO.println(findPetsByName(petName));
    }

    private static List<Pet> findPetsByName (String name) {
        List<Pet> pets = new ArrayList<>();
        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            String sql = "select pet_id, pet_name, species, owner_id from pet where pet_name = ?";

            try (PreparedStatement statement = conn.prepareStatement(sql)) {
                statement.setString(1, name);
                try (var result = statement.executeQuery()) {

                    while (result.next()) {
                        var pet = new Pet(result.getInt("pet_id"),
                                result.getString("pet_name"),
                                result.getString("species"),
                                result.getInt("owner_id"));
                        pets.add(pet);
                    }
                }
            }

        }

        catch (SQLException e) {
            IO.println("Error: " + e.getMessage());
        }
        return pets;
    }

}

record Pet(int id, String name, String species, int ownerId) {
}
