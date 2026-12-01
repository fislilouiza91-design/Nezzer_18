package zx1;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static volatile a a;
    public static volatile ConcurrentHashMap<String, zx1.a> b = new ConcurrentHashMap<>();

    public static class a implements zx1.a {
        public final zx1.a a;

        public a(zx1.a aVar) {
            this.a = aVar;
        }

        @Override // zx1.a
        public final void onCommit(String str, HashMap<String, String> map) {
            this.a.onCommit("TYPE_RESPONSE", map);
        }
    }
}
