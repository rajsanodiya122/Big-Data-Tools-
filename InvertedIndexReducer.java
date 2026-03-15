import java.io.IOException;
import java.util.HashSet;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class InvertedIndexReducer extends Reducer<Text, Text, Text, Text> {

    private Text result = new Text();

    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        HashSet<String> uniqueDocs = new HashSet<>();

        for (Text val : values) {
            uniqueDocs.add(val.toString());
        }

        // Join document IDs with comma
        StringBuilder sb = new StringBuilder();
        for (String doc : uniqueDocs) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(doc);
        }

        result.set(sb.toString());
        context.write(key, result);
    }
}
