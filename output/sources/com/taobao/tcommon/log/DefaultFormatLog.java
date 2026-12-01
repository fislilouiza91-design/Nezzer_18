package com.taobao.tcommon.log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultFormatLog extends FastFormatLog {
    private int mMinLevel = 5;

    @Override // com.taobao.tcommon.log.FormatLog
    public void d(String str, String str2, Object... objArr) {
        fastFormat(str2, objArr);
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public void e(String str, String str2, Object... objArr) {
        fastFormat(str2, objArr);
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public void i(String str, String str2, Object... objArr) {
        fastFormat(str2, objArr);
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public boolean isLoggable(int i12) {
        return i12 >= this.mMinLevel;
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public void setMinLevel(int i12) {
        this.mMinLevel = i12;
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public void v(String str, String str2, Object... objArr) {
        fastFormat(str2, objArr);
    }

    @Override // com.taobao.tcommon.log.FormatLog
    public void w(String str, String str2, Object... objArr) {
        fastFormat(str2, objArr);
    }
}
