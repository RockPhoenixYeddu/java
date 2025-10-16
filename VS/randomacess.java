import java.io.File;
import java.io.RandomAccessFile;
public class RandomAccessFileExample{
    public static void main(String[] args){
        String filePath ="randomAccessFileExample.txt";
        try{

            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(filePath), "rw");
            writeData(randomAccessFile, "Hello,World!");
            readData(randomAccessFile);
            randomAccessFile.seek(5);
            writeData(randomAccessFile, "Java");
            readData(randomAccessFile);
            randomAccessFile.close();
        }
                catch (Exception e){
                    e.printStackTrace();
                }
    }
    private static void readData(RandomAccessFile randomAccessFile) throws Exception{
        randomAccessFile.seek(0);
        byte[] buffer = new byte[(int) randomAccessFile.length()];
        randomAccessFile.read(buffer);
        String content = new String(buffer);
        System.out.println("File Content:" + content);
    }
}
        