package nu1;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f63402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f63403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63405d;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProtocolData[");
        sb2.append(hashCode());
        sb2.append("] header==null:");
        sb2.append(this.f63402a == null);
        sb2.append(" offset:");
        sb2.append(this.f63404c);
        sb2.append(" length:");
        sb2.append(this.f63405d);
        return sb2.toString();
    }
}
