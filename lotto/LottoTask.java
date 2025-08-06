package lotto;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Set;

public class LottoTask implements Runnable {
    private int runNumber;
    private int min, max, count;
    private LottoGenerator generator;
    private String numbersString;

    public LottoTask(int runNumber, int min, int max, int count) {
        this.runNumber = runNumber;
        this.min = min;
        this.max = max;
        this.count = count;
        this.generator = new LottoGenerator();
    }

    @Override
    public void run() {
        Set<Integer> numbers = generator.generateNumbers(min, max, count);
        numbersString = numbers.toString();
        saveToDatabase(numbersString);
    }

    public String getNumbersString() {
        return numbersString;
    }

    private void saveToDatabase(String numbers) {
        String sql = "INSERT INTO lotto_results(run_number, numbers) VALUES(?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, runNumber);
            stmt.setString(2, numbers);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
