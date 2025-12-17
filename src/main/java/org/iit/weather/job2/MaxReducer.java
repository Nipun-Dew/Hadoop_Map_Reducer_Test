package org.iit.weather.job2;

import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;

public class MaxReducer extends Reducer<Text, DoubleWritable, Text, DoubleWritable> {

    private double maxValue = Double.MIN_VALUE;
    private String maxKey = "";

    @Override
    public void reduce(Text key, Iterable<DoubleWritable> values, Context ctx)
            throws IOException, InterruptedException {

        double sum = 0;
        for (DoubleWritable v : values) {
            sum += v.get();
        }

        if (sum > maxValue) {
            maxValue = sum;
            maxKey = key.toString();
        }
    }

    @Override
    protected void cleanup(Context ctx) throws IOException, InterruptedException {
        ctx.write(new Text(maxKey), new DoubleWritable(maxValue));
    }
}
