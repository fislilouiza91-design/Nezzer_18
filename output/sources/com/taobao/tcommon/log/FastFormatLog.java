package com.taobao.tcommon.log;

import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class FastFormatLog implements FormatLog {
    public static final int COMMON_TOTAL_LENGTH = 250;
    private final Object FORMAT_LOCK = new Object();
    private Formatter mFormatter;
    private StringBuilder mSB;

    public String fastFormat(String str, Object... objArr) {
        String strSubstring;
        synchronized (this.FORMAT_LOCK) {
            try {
                StringBuilder sb2 = this.mSB;
                if (sb2 == null) {
                    this.mSB = new StringBuilder(250);
                } else {
                    sb2.setLength(0);
                }
                if (this.mFormatter == null) {
                    this.mFormatter = new Formatter(this.mSB, Locale.getDefault());
                }
                this.mFormatter.format(str, objArr);
                strSubstring = this.mSB.substring(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strSubstring;
    }
}
