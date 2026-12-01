package com.aliexpress.turtle.perf.pojo;

import a50.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ApplicationOnceTime extends OnceTime {
    public ApplicationOnceTime(String str) {
        super(OnceTime.Component.Application, str, false, OnceTime.DEFAULT_TIME);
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
