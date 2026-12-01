package zx1;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile a f75763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, zx1.a> f75764b = new ConcurrentHashMap<>();

    public static class a implements zx1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zx1.a f75765a;

        public a(zx1.a aVar) {
            this.f75765a = aVar;
        }

        @Override // zx1.a
        public final void onCommit(String str, HashMap<String, String> map) {
            this.f75765a.onCommit("TYPE_RESPONSE", map);
        }
    }
}
