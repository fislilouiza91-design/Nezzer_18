package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f2857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2859d;

    public c() {
        if (Utf8.f2855a == null) {
            Utf8.f2855a = new Utf8Safe();
        }
    }

    public final int a(int i12) {
        if (i12 < this.f2859d) {
            return this.f2857b.getShort(this.f2858c + i12);
        }
        return 0;
    }
}
