package com.smartdormitory.infra;

import com.smartdormitory.domain.Announcement;
import com.smartdormitory.domain.AnnouncementRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SqliteAnnouncementRepository
        implements AnnouncementRepository {

    private final String url;

    public SqliteAnnouncementRepository() {
        this("jdbc:sqlite:smart_dormitory.db");
    }

    public SqliteAnnouncementRepository(String url) {
        this.url = url;
        createTable();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createTable() {

        String sql = """
                CREATE TABLE IF NOT EXISTS announcements (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    message TEXT NOT NULL,
                    created_at TEXT NOT NULL
                )
                """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Хабарландырулар кестесін құру мүмкін болмады!", e
            );
        }
    }

    @Override
    public void save(Announcement announcement) {

        String sql = """
                INSERT INTO announcements
                (title, message, created_at)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, announcement.getTitle());
            statement.setString(2, announcement.getMessage());
            statement.setString(3, announcement.getCreatedAt().toString());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Хабарландыруды сақтау мүмкін болмады!", e
            );
        }
    }

    @Override
    public List<Announcement> findAll() {

        List<Announcement> announcements = new ArrayList<>();

        String sql = "SELECT * FROM announcements ORDER BY id";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {

                Announcement announcement = new Announcement(
                        result.getString("title"),
                        result.getString("message"),
                        LocalDateTime.parse(result.getString("created_at"))
                );

                announcements.add(announcement);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Хабарландыруларды оқу мүмкін болмады!", e
            );
        }

        return announcements;
    }

    @Override
    public void deleteByIndex(int index) {

        if (index < 0) {
            throw new IllegalArgumentException(
                    "Хабарландыру табылмады!"
            );
        }

        String sql = """
                DELETE FROM announcements
                WHERE id = (
                    SELECT id FROM announcements
                    ORDER BY id
                    LIMIT 1 OFFSET ?
                )
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, index);

            int deleted = statement.executeUpdate();

            if (deleted == 0) {
                throw new IllegalArgumentException(
                        "Хабарландыру табылмады!"
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Хабарландыруды жою мүмкін болмады!", e
            );
        }
    }
}