package com.aliexpress.turtle.perf.pojo;

import a50.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ApplicationOnceTime extends OnceTime {
    public ApplicationOnceTime(String str) {
        super(OnceTime.Component.Application, str, false, OnceTime.DEFAULT_TIME);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.component);
        sb2.append(" ");
        sb2.append(this.componentName);
        sb2.append(" ");
        sb2.append(this.timeFrame);
        sb2.append("{hasSet:");
        sb2.append(this.hasSet);
        sb2.append(",time:");
        return a.d(sb2, this.time, "}");
    }
}
