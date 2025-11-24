package ma.ismagi.hadoop.hdfslab;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: HadoopFileStatus <file_path> <file_name> <new_file_name>");
            System.exit(1);
        }

        String filePath = args[0];
        String fileName = args[1];
        String newFileName = args[2];

        Configuration conf = new Configuration();
        FileSystem fs;
        try {
            fs = FileSystem.get(conf);
            Path filepath = new Path(filePath, fileName);
            FileStatus infos = fs.getFileStatus(filepath);
            
            if (!fs.exists(filepath)) {
                System.out.println("File does not exists");
                System.exit(1);
            }
            
            System.out.println(Long.toString(infos.getLen()) + " bytes");
            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + infos.getLen());
            System.out.println("File owner: " + infos.getOwner());
            System.out.println("File permission: " + infos.getPermission());
            System.out.println("File Replication: " + infos.getReplication());
            System.out.println("File Block Size: " + infos.getBlockSize());
            
            BlockLocation[] blockLocations = fs.getFileBlockLocations(infos, 0, infos.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }
            
            // Renommer le fichier
            Path newPath = new Path(filePath, newFileName);
            boolean renamed = fs.rename(filepath, newPath);
            if (renamed) {
                System.out.println("File renamed successfully to: " + newFileName);
            } else {
                System.out.println("Failed to rename file");
            }
            
            fs.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}