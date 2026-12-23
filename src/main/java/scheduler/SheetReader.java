package scheduler;

import java.time.LocalDate;
import java.time.LocalTime;

import scheduler.model.FreeBlock; 

import java.util.Locale; 
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;

import scheduler.model.Task;
import scheduler.model.TaskType;

public class SheetReader {

    private String apiKey;
    private String sheetid;
    private ArrayList<String> rowErrors;

    public SheetReader(String apiKey, String sheetid) {
        this.apiKey = apiKey;
        this.sheetid = sheetid;
        this.rowErrors = new ArrayList<String>();
    }

    public static String extractId(String link) {
        int start = link.indexOf("/d/") + 3;
        int end = link.indexOf("/", start);
        if (end == -1) {
            end = link.length();
        }

        return link.substring(start, end);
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

            TaskType type;
            try {
                type = TaskType.valueOf(typeText.toUpperCase());
            } catch (Exception e) {
                type = TaskType.HOMEWORK;
            }

            Task task = new Task(name, course, type, dueDate, minutes);
            tasks.add(task);
        }

        return tasks;
    }

    public ArrayList<FreeBlock> readFrees() throws Exception { 
        ArrayList<ArrayList<String>> rows = readTab("Frees!A2:C");
        ArrayList<FreeBlock> blocks = new ArrayList<FreeBlock>(); 

        for (int i = 0; i < rows.size(); i++) {
            ArrayList<String> row = rows.get(i);
            String dateText = cell(row, 0);
            String startText = cell(row, 1);
            String endText = cell(row, 2);

            if (dateText.equals("") || startText.equals("") || endText.equals("")) {
                continue; 
            }

            LocalDate date; 
            LocalTime start; 
            LocalTime end; 
            try {
                date = LocalDate.parse(dateText, DateTimeFormatter.ofPattern("M/d/yyyy"));
                start = LocalTime.parse(startText, DateTimeFormatter.ofPattern("h:mm a", Locale.US));
                end = LocalTime.parse(endText, DateTimeFormatter.ofPattern("h:mm a", Locale.US));
            } catch (Exception e) {
                continue; 
            }

            if (!end.isAfter(start)) {
                continue; 
            }

            FreeBlock block = new FreeBlock(date, start, end);
            blocks.add(block); 
        }

        return blocks; 
    }

    public ArrayList<String> getRowErrors() {
        return rowErrors; 
    }
}
