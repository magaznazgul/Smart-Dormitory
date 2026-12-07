package com.smartdormitory.infra;

import com.smartdormitory.domain.Visitor;
import com.smartdormitory.domain.VisitorRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SqliteVisitorRepository implements VisitorRepository {

    private final String url;

    public SqliteVisitorRepository() {
        this("jdbc:sqlite:smart_dormitory.db");
    }

    public SqliteVisitorRepository(String url) {
        this.url = url;
        createTable();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createTable() {

        String sql = """
                CREATE TABLE IF NOT EXISTS visitors (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    visitor_name TEXT NOT NULL,
                    resident_name TEXT NOT NULL,
                    room_number TEXT NOT NULL,
                    visit_time TEXT NOT NULL
                )
                """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Келушілер кестесін құру мүмкін болмады!", e
            );
        }
    }

    @Override
    public void save(Visitor visitor) {

        String sql = """
                INSERT INTO visitors
                (visitor_name, resident_name, room_number, visit_time)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, visitor.getVisitorName());
            statement.setString(2, visitor.getResidentName());
            statement.setString(3, visitor.getRoomNumber());
            statement.setString(4, visitor.getVisitTime().toString());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Келушіні сақтау мүмкін болмады!", e
            );
        }
    }

    @Override
    public List<Visitor> findAll() {

        List<Visitor> visitors = new ArrayList<>();

        String sql = "SELECT * FROM visitors ORDER BY id";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {

                Visitor visitor = new Visitor(
                        result.getString("visitor_name"),
                        result.getString("resident_name"),
                        result.getString("room_number"),
                        LocalDateTime.parse(result.getString("visit_time"))
                );

                visitors.add(visitor);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Келушілерді оқу мүмкін болмады!", e
            );
        }

        return visitors;
    }

    @Override
    public void deleteByIndex(int index) {

        if (index < 0) {
            throw new IllegalArgumentException("Келуші табылмады!");
        }

        String sql = """
                DELETE FROM visitors
                WHERE id = (
                    SELECT id FROM visitors
                    ORDER BY id
                    LIMIT 1 OFFSET ?
                )
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, index);

            int deleted = statement.executeUpdate();

            if (deleted == 0) {
                throw new IllegalArgumentException("Келуші табылмады!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Келушіні жою мүмкін болмады!", e
            );
        }
    }
}