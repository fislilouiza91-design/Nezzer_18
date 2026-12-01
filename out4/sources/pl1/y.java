package pl1;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {
    public static final y e;
    public WeakReference<Context> a;
    public volatile boolean b;
    public volatile boolean c;
    public g0 d;

    static {
        y yVar = new y();
        yVar.b = false;
        yVar.c = false;
        e = yVar;
    }

    public final Context a() {
        return this.a.get();
    }
}
