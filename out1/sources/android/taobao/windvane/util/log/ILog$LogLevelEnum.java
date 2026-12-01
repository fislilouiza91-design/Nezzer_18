package android.taobao.windvane.util.log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum ILog$LogLevelEnum {
    VERBOSE(0, "V"),
    DEBUG(1, "D"),
    INFO(2, "I"),
    WARNING(3, "W"),
    ERROR(4, "E");

    private int LogLevel;
    private String LogLevelName;

    ILog$LogLevelEnum(int i10, String str) {
        this.LogLevelName = str;
        this.LogLevel = i10;
    }

    public int getLogLevel() {
        return this.LogLevel;
    }

    public String getLogLevelName() {
        return this.LogLevelName;
    }
}
