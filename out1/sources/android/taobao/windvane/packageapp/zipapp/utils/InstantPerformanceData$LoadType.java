package android.taobao.windvane.packageapp.zipapp.utils;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum InstantPerformanceData$LoadType {
    LOAD_OTHER_ERROR("-2", "OTHER_ERROR"),
    LOAD_FOR_FILE_NOT_FOUND("-1", "LOAD_FOR_FILE_NOT_FOUND"),
    LOAD_NORMAL(SplashScreen.track.spmD, "ZCache-D"),
    LOAD_LOCAL("1", "ZCache"),
    LOAD_ERROR_VALIDITY("2", "LOAD_ERROR_VALIDITY"),
    LOAD_BAD_RESOURCE(Log.DEFAULT_PRIORITY, "LOAD_BAD_RESOURCE");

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
