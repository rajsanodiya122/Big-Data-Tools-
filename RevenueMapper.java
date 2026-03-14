import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class RevenueMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {

    private Text outKey = new Text();
    private DoubleWritable outValue = new DoubleWritable();

    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        // Skip empty lines
        if (line.isEmpty()) return;

        // Skip header
        if (line.startsWith("TransactionID")) return;

        // Split on comma
        String[] fields = line.split(",", -1); // keep empty fields

        // Check if we have enough columns
        if (fields.length < 7) {
            System.err.println("Skipping invalid line: " + line);
            return;
        }

        try {
            String category = fields[3].trim();
            String city = fields[4].trim();
            int quantity = Integer.parseInt(fields[5].trim());
            double price = Double.parseDouble(fields[6].trim());
            double revenue = quantity * price;

            outKey.set(category + "|" + city);
            outValue.set(revenue);
            context.write(outKey, outValue);

        } catch (NumberFormatException e) {
            System.err.println("Skipping line due to number format: " + line);
        }
    }
}
