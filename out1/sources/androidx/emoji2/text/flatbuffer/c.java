package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f2329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2331d;

    public c() {
        if (Utf8.f2327a == null) {
            Utf8.f2327a = new Utf8Safe();
        }
    }

    public final int a(int i10) {
        if (i10 < this.f2331d) {
            return this.f2329b.getShort(this.f2330c + i10);
        }
        return 0;
    }
}
