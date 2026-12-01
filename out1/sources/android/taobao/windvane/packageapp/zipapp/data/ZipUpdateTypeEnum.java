package android.taobao.windvane.packageapp.zipapp.data;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum ZipUpdateTypeEnum {
    ZIP_UPDATE_TYPE_PASSIVE(0),
    ZIP_APP_TYPE_FORCE(256),
    ZIP_APP_TYPE_ONLINE(512);

    private long value;

    ZipUpdateTypeEnum(long j10) {
        this.value = j10;
    }

    public long getValue() {
        return this.value;
    }

    public void setValue(long j10) {
        this.value = j10;
    }
}
