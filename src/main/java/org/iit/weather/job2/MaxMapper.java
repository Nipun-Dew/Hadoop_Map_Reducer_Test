package org.iit.weather.job2;


import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class MaxMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {

    @Override
    public void map(LongWritable key, Text value, Context ctx)
            throws IOException, InterruptedException {

        String[] parts = value.toString().split("\t");

        String yearMonth = parts[1];
        double precip = Double.parseDouble(parts[2]);

        ctx.write(new Text(yearMonth), new DoubleWritable(precip));
    }
}