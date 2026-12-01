package com.taobao.metrickit.collector.opt;

import android.text.TextUtils;
import com.taobao.metrickit.context.Switcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TypedOperation {
    private final String pageName;
    private final long scrollDuration;
    private final String type;

    public TypedOperation(String str, String str2, long j12) {
        this.type = str;
        this.pageName = str2;
        this.scrollDuration = j12;
    }

    public String getPageName() {
        return this.pageName;
    }

    public long getScrollDuration() {
        return this.scrollDuration;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSkippedScroll(long j12) {
        return !TextUtils.isEmpty(this.type) && this.type.contains("Slide") && (((double) this.scrollDuration) * 1.0d) / ((double) j12) < ((double) (((float) Switcher.getLong(Switcher.CONFIG_OPERATION_SCROLL_JUDGE_RATE, 70L)) / 100.0f));
    }
}
