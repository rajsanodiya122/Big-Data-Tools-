import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class InvertedIndexMapper extends Mapper<Object, Text, Text, Text> {

    private Text wordText = new Text();
    private Text docID = new Text();

    @Override
    protected void map(Object key, Text value, Context context) throws IOException, InterruptedException {
        // Get the document ID (filename)
        String fileName = ((org.apache.hadoop.mapreduce.lib.input.FileSplit) context.getInputSplit()).getPath().getName();
        docID.set(fileName);

        // Convert line to lowercase
        String line = value.toString().toLowerCase();

        // Remove punctuation and special characters
        line = line.replaceAll("[^a-z0-9\\s]", " ");

        // Tokenize words
        String[] words = line.split("\\s+");

        for (String word : words) {
            if (word.length() > 0) {
                wordText.set(word);
                context.write(wordText, docID);
            }
        }
    }
}
