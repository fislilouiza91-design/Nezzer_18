package android.taobao.windvane.packageapp.zipapp.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum InstantPerformanceData$LoadType {
    LOAD_OTHER_ERROR("-2", "OTHER_ERROR"),
    LOAD_FOR_FILE_NOT_FOUND("-1", "LOAD_FOR_FILE_NOT_FOUND"),
    LOAD_NORMAL("0", "ZCache-D"),
    LOAD_LOCAL("1", "ZCache"),
    LOAD_ERROR_VALIDITY("2", "LOAD_ERROR_VALIDITY"),
    LOAD_BAD_RESOURCE("3", "LOAD_BAD_RESOURCE");

    private String code;
    private String msg;

    InstantPerformanceData$LoadType(String str, String str2) {
        this.code = str;
        this.msg = str2;
    }

    public String getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}
