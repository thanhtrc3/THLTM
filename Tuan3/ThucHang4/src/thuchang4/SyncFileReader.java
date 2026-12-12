package thuchang4;

public class SyncFileReader extends Thread {
    private SharedFile sharedFile;
    private boolean useSync;

    public SyncFileReader(SharedFile sharedFile, boolean useSync) {
        this.sharedFile = sharedFile;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            sharedFile.readDataSync();
        } else {
            sharedFile.readDataNoSync();
        }
    }
}