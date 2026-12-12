package thuchang4;

public class SyncFileWriter extends Thread {
    private SharedFile sharedFile;
    private int count;
    private boolean useSync;

    public SyncFileWriter(SharedFile sharedFile, int count, boolean useSync) {
        this.sharedFile = sharedFile;
        this.count = count;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            sharedFile.writeDataSync(count);
        } else {
            sharedFile.writeDataNoSync(count);
        }
    }
}