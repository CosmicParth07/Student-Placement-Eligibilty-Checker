import java.io.FileWriter;
import java.io.IOException;

// Report ko background thread me file me save karta hai
public class BackgroundTask implements Runnable {

    private String content;
    private String fileName;

    public BackgroundTask(String content, String fileName) {

        this.content = content;
        this.fileName = fileName;
    }

    @Override
    public void run() {

        System.out.println("\nSaving placement report to file...");

        try {

            Thread.sleep(1000);

        } catch (InterruptedException e) {

            System.out.println("Task interrupted!");

            Thread.currentThread().interrupt();

            return;
        }

        try (FileWriter fw = new FileWriter(fileName)) {

            fw.write(content);

            System.out.println("Report saved in " + fileName);

        } catch (IOException e) {

            System.out.println("Could not save report: " + e.getMessage());
        }

        System.out.println("Report generation completed!");
    }
}
