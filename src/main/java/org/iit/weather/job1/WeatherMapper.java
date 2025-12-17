package org.iit.weather.job1;

import org.iit.weather.cache.LocationCache;
import org.iit.weather.util.DateUtil;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.fs.Path;

import java.io.IOException;
import java.net.URI;

public class WeatherMapper extends Mapper<LongWritable, Text, Text, Text> {

    @Override
    protected void setup(Context context) throws IOException {
        URI[] cacheFiles = context.getCacheFiles();
        if (cacheFiles != null && cacheFiles.length > 0) {

            Path cachedFilePath = new Path(cacheFiles[0].getPath());
            String fileName = cachedFilePath.getName();   // "locationData.csv"

            LocationCache.load(new Path(fileName));
        }
    }

    @Override
    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();

        if (line.startsWith("location_id")) return;

        String[] fields = line.split(",");

        String locId = fields[0];
        String date = fields[1];
        String tempMean = fields[5];
        String precipHours = fields[13];

        String city = LocationCache.cityMap.get(locId);
        if (city == null) return;

        String yearMonth = DateUtil.extractYearMonth(date);

        Text outKey = new Text(city + "\t" + yearMonth);
        Text outVal = new Text(precipHours + "," + tempMean + ",1");

        context.write(outKey, outVal);
    }
}