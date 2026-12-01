package au1;

import android.util.LruCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static final c b;
    public LruCache<String, String> a;

    static {
        int iMin = (int) Math.min(1048576, Runtime.getRuntime().maxMemory() / 50);
        c cVar = new c();
        cVar.a = new LruCache<>(iMin);
        b = cVar;
    }
}
