package pu1;

import aq0.a0;
import hu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends h {
    public final boolean d;

    public a(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[retryable:");
        sb.append(this.d);
        sb.append(" code:");
        sb.append(this.a);
        sb.append(" subcode:");
        sb.append(this.b);
        sb.append(" info:");
        return a0.b(sb, this.c, "]");
    }
}
