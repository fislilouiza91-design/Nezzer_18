package com.aliexpress.turtle.perf.pojo;

import a50.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivityOnceTime extends OnceTime {
    public ActivityOnceTime(String str) {
        super(OnceTime.Component.Activity, str, false, OnceTime.DEFAULT_TIME);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.component);
        sb.append(" ");
        sb.append(this.componentName);
        sb.append(" ");
        sb.append(this.timeFrame);
        sb.append("{hasSet:");
        sb.append(this.hasSet);
        sb.append(",time:");
        return a.d(sb, this.time, "}");
    }
}
