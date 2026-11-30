package com.smartdormitory.infra;

import com.smartdormitory.domain.*;
import com.smartdormitory.service.RequestObserver;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SqliteRequestRepository implements RequestRepository, RequestObserver {

    private final String url;

    public SqliteRequestRepository() {
        this("jdbc:sqlite:smart_dormitory.db");
    }

    public SqliteRequestRepository(String url) {
        this.url = url;
        createTable();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS requests (
                    id INTEGER PRIMARY KEY,
                    resident_name TEXT NOT NULL,
                    room_number TEXT NOT NULL,
                    description TEXT NOT NULL,
                    category TEXT NOT NULL,
                    status TEXT NOT NULL
                )
                """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException("Қор кестесін құру мүмкін болмады!", e);
        }
    }

    @Override
    public void save(Request request) {
        String sql = """
                INSERT OR REPLACE INTO requests
                (id, resident_name, room_number, description, category, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, request.getId());
            statement.setString(2, request.getResidentName());
            statement.setString(3, request.getRoomNumber());
            statement.setString(4, request.getDescription());
            statement.setString(5, request.getCategory());
            statement.setString(6, request.getStatus().name());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Өтінімді сақтау мүмкін болмады!", e);
        }
    }

    @Override
    public List<Request> findAll() {
        List<Request> requests = new ArrayList<>();

        String sql = "SELECT * FROM requests";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                requests.add(mapRequest(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Өтінімдерді оқу мүмкін болмады!", e);
        }

        return requests;
    }

    @Override
    public Optional<Request> findById(int id) {
        String sql = "SELECT * FROM requests WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapRequest(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Өтінімді іздеу мүмкін болмады!", e);
        }

        return Optional.empty();
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM requests WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Өтінімді жою мүмкін болмады!", e);
        }
    }

    @Override
    public void onStatusChanged(Request request) {
        save(request);
    }

    private Request mapRequest(ResultSet result) throws SQLException {
        Request request = new Request(
                result.getInt("id"),
                result.getString("resident_name"),
                result.getString("room_number"),
                result.getString("description"),
                result.getString("category")
        );

        RequestStatus status = RequestStatus.valueOf(
                result.getString("status")
        );

        switch (status) {
            case NEW -> {
            }
            case ACCEPTED -> request.accept();
            case IN_PROGRESS -> {
                request.accept();
                request.startProgress();
            }
            case COMPLETED -> {
                request.accept();
                request.startProgress();
                request.complete();
            }
            case REJECTED -> request.reject();
        }

        return request;
    }
}