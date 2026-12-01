package com.uc.webview.base.timing;

import android.text.TextUtils;
import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public final class TraceEvent implements AutoCloseable {
    private static final boolean STAT = true;
    private static final boolean TRACE = false;
    private final int mKey;
    private final String mName;

    public TraceEvent(int i12, String str) {
        this.mKey = i12;
        this.mName = str;
        if (TRACE) {
            doTrace(true);
        }
        if (STAT) {
            doStat(true);
        }
    }

    private void doStat(boolean z12) {
        int i12;
        if (STAT && -1 != (i12 = this.mKey)) {
            if (z12) {
                a.f49269a.mark(i12);
            } else {
                a.f49269a.markEnd(i12);
            }
        }
    }

    private void doTrace(boolean z12) {
        if (TRACE) {
            TextUtils.isEmpty(this.mName);
        }
    }

    public static TraceEvent scoped(int i12) {
        if (STAT) {
            return new TraceEvent(i12, StartupTimingKeys.Helper.desc(i12));
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (TRACE) {
            doTrace(false);
        }
        if (STAT) {
            doStat(false);
        }
    }

    public static TraceEvent scoped(int i12, boolean z12) {
        if (STAT && z12) {
            return scoped(i12);
        }
        return null;
    }

    public static TraceEvent scoped(String str) {
        if (TRACE) {
            return new TraceEvent(-1, str);
        }
        return null;
    }
}
