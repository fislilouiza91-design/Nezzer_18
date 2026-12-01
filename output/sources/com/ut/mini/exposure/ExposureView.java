package com.ut.mini.exposure;

import android.text.TextUtils;
import android.view.View;
import com.taobao.analysis.v3.Constants;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExposureView {
    public static final int INITIAL = 0;
    public static final int SEEN = 1;
    public static final int UNSEEN = 2;
    public String block;
    public String tag;
    public View view;
    public Map<String, Object> viewData;
    public long beginTime = 0;
    public long endTime = 0;
    public long lastCalTime = 0;
    public int lastState = 0;
    public double area = 0.0d;

    public ExposureView(View view) {
        this.view = view;
    }

    private String getState(int i12) {
        if (i12 == 1) {
            return "可见";
        }
        return i12 == 2 ? "不可见" : "初始值";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ExposureView)) {
            return TextUtils.equals(this.tag, ((ExposureView) obj).tag);
        }
        return false;
    }

    public int hashCode() {
        return this.tag.hashCode();
    }

    public boolean isSatisfyTimeRequired() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.beginTime;
        ExpLogger.d(null, "tag", this.tag, "duration", Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis > ((long) ExposureConfigMgr.timeThreshold) && jCurrentTimeMillis < ((long) ExposureConfigMgr.maxTimeThreshold);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.view.getClass().getSimpleName());
        sb2.append(Constants.Symbol.COLON);
        sb2.append(this.tag);
        sb2.append(Constants.Symbol.COLON);
        sb2.append(TextUtils.isEmpty(this.view.getContentDescription()) ? "" : this.view.getContentDescription());
        sb2.append(Constants.Symbol.COLON);
        sb2.append(getState(this.lastState));
        return sb2.toString();
    }
}
