import java.util.ArrayList;
import java.io.*;

public class BookingData {

    public static String event;
    public static int quantity;
    public static double total;
    public static String paymentMethod;
    public static int bookingID;

    public static ArrayList<String> bookingHistory = new ArrayList<>();

    // FILE NAME
    public static String FILE_NAME = "booking_history.txt";

    // SAVE booking into file
    public static void saveBooking(String data)
    {
        try
        {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(data);
            bw.newLine();

            bw.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // LOAD booking history from file
    public static void loadHistory()
    {
        bookingHistory.clear();

        try
        {
            File file = new File(FILE_NAME);

            if(!file.exists())
            {
                file.createNewFile();
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while((line = br.readLine()) != null)
            {
                bookingHistory.add(line);
            }

            br.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}