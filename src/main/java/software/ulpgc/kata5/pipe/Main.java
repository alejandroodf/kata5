package software.ulpgc.kata5.pipe;

import software.ulpgc.kata5.application.*;

import java.io.File;
import java.sql.*;

public class Main {
    private static File database = new File("movies.db");

    public static void main(String[] args) throws SQLException {
        Connection connection = openConnection();
        importMoviesFromRemoteIfRequired(connection);
        Desktop.create(new DatabaseStore(connection))
                .display()
                .setVisible(true);
    }
    private static  void importMoviesFromRemoteIfRequired(Connection connection) throws SQLException {
        if(database.length() > 0) return;
        connection.createStatement().execute("CREATE TABLE IF NOT EXISTS movies (title TEXT, year INTEGER, duration INTEGER)");
        PreparedStatement statement = connection.prepareStatement("INSERT INTO movies (title, year, duration) VALUES (?, ?, ?)");

        DatabaseRecorder recorder = new DatabaseRecorder(connection, statement);
        RemoteStore remoteStore = new RemoteStore(s-> MovieDeserializer.fromTsv(s));
        recorder.record(remoteStore.movies());
    }

    private static Connection openConnection() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
        connection.setAutoCommit(false);
        return connection;
    }
}