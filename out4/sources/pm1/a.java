package pm1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.cache.ForeverMemoryCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static a a;
    public static ForeverMemoryCache<String, String> b;

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030034605")) {
            return (a) iSurgeon.surgeon$dispatch("2030034605", new Object[0]);
        }
        if (a == null) {
            synchronized (a.class) {
                try {
                    a = new a();
                    if (b == null) {
                        b = new ForeverMemoryCache<>();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final String b(String str) {
        ForeverMemoryCache<String, String> foreverMemoryCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848808477")) {
            return (String) iSurgeon.surgeon$dispatch("848808477", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || (foreverMemoryCache = b) == null) {
            return null;
        }
        return (String) foreverMemoryCache.get(str);
    }

    public final void c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259595177")) {
            iSurgeon.surgeon$dispatch("-1259595177", new Object[]{this, str, str2});
            return;
        }
        ForeverMemoryCache<String, String> foreverMemoryCache = b;
        if (foreverMemoryCache == null) {
            return;
        }
        foreverMemoryCache.put(str, str2);
    }
}
