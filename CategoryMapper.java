import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class CategoryMapper extends Mapper<LongWritable, Text, Text, Text>{
    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException{
        String[] parts = value.toString().split("\t");
        String[] keyParts = parts[0].split("\\|");
        String category = keyParts[0];
        String city = keyParts[1];
        String avgRevenue = parts[1];
        context.write(new Text(category), new Text(city + ":" + avgRevenue));
    }
}
