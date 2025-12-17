package org.iit.weather.cache;

import java.io.*;
import java.util.*;
import org.apache.hadoop.fs.Path;

public class LocationCache {

    public static Map<String, String> cityMap = new HashMap<>();

    public static void load(Path path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path.toString()));
        String line;

        while ((line = br.readLine()) != null) {

            if (line.startsWith("location_id")) {
                continue;
            }

            String[] parts = line.split(",");

            // 0 = location_id, 7 = city_name
            cityMap.put(parts[0], parts[7]);
        }

        br.close();
    }
}
