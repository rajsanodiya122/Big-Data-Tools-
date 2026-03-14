import java.io.IOException;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class TopCitiesReducer extends Reducer<Text, Text, Text, Text>{
    public void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException{
        List<String[]> list = new ArrayList<>();
        for(Text val : values){
            String[] parts = val.toString().split(":");
            list.add(parts);
        }
        Collections.sort(list, new Comparator<String[]>(){
            public int compare(String[] a, String[] b){
                return Double.compare(Double.parseDouble(b[1]), Double.parseDouble(a[1]));
            }
        });
        int limit = Math.min(5, list.size());
        for(int i=0;i<limit;i++){
            context.write(key, new Text(list.get(i)[0] + " -> " + list.get(i)[1]));
        }
    }
}
