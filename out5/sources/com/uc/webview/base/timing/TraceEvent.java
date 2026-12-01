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

    public TraceEvent(int i, String str) {
        this.mKey = i;
        this.mName = str;
        if (TRACE) {
            doTrace(true);
        }
        if (STAT) {
            doStat(true);
        }
    }

    private void doStat(boolean z) {
        int i;
        if (STAT && -1 != (i = this.mKey)) {
            if (z) {
                a.a.mark(i);
            } else {
                a.a.markEnd(i);
            }
        }
    }

    private void doTrace(boolean z) {
        if (TRACE) {
            TextUtils.isEmpty(this.mName);
        }
    }

    public static TraceEvent scoped(int i) {
        if (STAT) {
            return new TraceEvent(i, StartupTimingKeys.Helper.desc(i));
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

    public static TraceEvent scoped(int i, boolean z) {
        if (STAT && z) {
            return scoped(i);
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
