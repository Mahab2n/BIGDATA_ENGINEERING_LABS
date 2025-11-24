package ma.ismagi.hadoop.hdfslab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.out.println("Usage: ReadHDFS <file_path>");
            System.exit(1);
        }

        String filePath = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path nomcomplet = new Path(filePath);
        
        if (!fs.exists(nomcomplet)) {
            System.out.println("File does not exist: " + filePath);
            System.exit(1);
        }
        
        FSDataInputStream inStream = fs.open(nomcomplet);
        InputStreamReader isr = new InputStreamReader(inStream);
        BufferedReader br = new BufferedReader(isr);
        
        String line = null;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        
        br.close();
        isr.close();
        inStream.close();
        fs.close();
    }
}