package scheduler;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import scheduler.model.Task;

public class SheetReader {

    private String apiKey;
    private String sheetid;
    private ArrayList<String> rowErrors;

    public SheetReader(String apiKey) {
        this.apiKey = apiKey;
        this.rowErrors = new ArrayList<String>();
    }

    public String extractId(String link) {
        int start = link.indexOf("/d/") + 3;
        int end = link.indexOf("/", start);
        if (end == -1) {
            end = link.length();
        }

        sheetid = link.substring(start, end);
        return sheetid;
    }

    public ArrayList<ArrayList<String>> readTab(String range) throws Exception {
        Sheets service = new Sheets.Builder(GoogleNetHttpTransport.newTrustedTransport(), GsonFactory.getDefaultInstance(), null).setApplicationName("Scheduler").build();

        ValueRange response = service.spreadsheets().values().get(sheetid, range).setKey(apiKey).execute();

        if (response.getValues() == null) {
            throw new Exception("That tab is empty");
        }

        ArrayList<ArrayList<String>> rows = new ArrayList<ArrayList<String>>();

        for (var googleRow : response.getValues()) {
            ArrayList<String> row = new ArrayList<String>();
            for (var value : googleRow) {
                row.add(value.toString().trim());
            }
            rows.add(row);
        }
        return rows;
    }

    private String cell(ArrayList<String> row, int col) {
        if (col < row.size()) {
            return row.get(col);
        }
        return "";
    }

    public ArrayList<Task> readAssignments() throws Exception {
        ArrayList<ArrayList<String>> rows = readTab("Assignments!A2:E");
        ArrayList<Task> tasks = new ArrayList<Task>();

        for (int i = 0; i < rows.size(); i++) {
            ArrayList<String> row = rows.get(i);
            String name = cell(row, 0);
            String course = cell(row, 1);
            String typeText = cell(row, 2);
            String dueText = cell(row, 3);
            String minutesText = cell(row, 4);

            int rowNumber = i + 2;

            if (name.equals("")) {
                continue; 
            }

            if (dueText.equals("") || minutesText.equals("")) {
                rowErrors.add("Skipped row " + rowNumber);
                continue; 
            }

            LocalDate dueDate; 
            int minutes;
            try { 
                dueDate = LocalDate.parse(dueText, DateTimeFormatter.ofPattern("M/d/yyyy"));
                minutes = Integer.parseInt(minutesText); 
            } catch (Exception e) {
                rowErrors.add("Skipped row" + rowNumber);
                continue;
            }

            if (minutes <= 0) {
                rowErrors.add("Skipped row" + rowNumber);
                continue;
            }
         }

        return tasks;
    }
}
