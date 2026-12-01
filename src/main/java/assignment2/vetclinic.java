package assignment2;

import java.sql.*;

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

    }

}

record Pet(int id, String name, String species, int ownerId) {
}
