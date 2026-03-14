import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class Driver {
    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();

        // Job 1: Compute Average Revenue
        Job job1 = Job.getInstance(conf, "Average Revenue");
        job1.setJarByClass(Driver.class);
        job1.setMapperClass(RevenueMapper.class);
        job1.setReducerClass(AverageReducer.class);
        job1.setOutputKeyClass(Text.class);
        job1.setOutputValueClass(DoubleWritable.class);
        FileInputFormat.addInputPath(job1, new Path(args[0]));
        FileOutputFormat.setOutputPath(job1, new Path(args[1]));
        job1.waitForCompletion(true);

        // Job 2: Top 5 Cities per Category
        Job job2 = Job.getInstance(conf, "Top 5 Cities");
        job2.setJarByClass(Driver.class);
        job2.setMapperClass(CategoryMapper.class);
        job2.setReducerClass(TopCitiesReducer.class);
        job2.setOutputKeyClass(Text.class);
        job2.setOutputValueClass(Text.class);
        FileInputFormat.addInputPath(job2, new Path(args[1]));
        FileOutputFormat.setOutputPath(job2, new Path(args[2]));
        System.exit(job2.waitForCompletion(true) ? 0 : 1);
    }
}
