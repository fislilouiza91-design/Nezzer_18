package pu1;

import aq0.a0;
import hu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66001d;

    public a(String str, String str2, String str3, boolean z12) {
        this.f55303a = str;
        this.f55304b = str2;
        this.f55305c = str3;
        this.f66001d = z12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[retryable:");
        sb2.append(this.f66001d);
        sb2.append(" code:");
        sb2.append(this.f55303a);
        sb2.append(" subcode:");
        sb2.append(this.f55304b);
        sb2.append(" info:");
        return a0.b(sb2, this.f55305c, "]");
    }
}
