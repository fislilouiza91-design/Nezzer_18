package m5;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14684a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f14685a = new h();
    }

    public h() {
        HashMap map = new HashMap();
        this.f14684a = map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917663156")) {
            iSurgeon.surgeon$dispatch("-917663156", new Object[]{this});
        } else {
            map.put("public_cache", new LruCache(100));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-184070722")) {
            iSurgeon2.surgeon$dispatch("-184070722", new Object[]{this});
            return;
        }
        Map<String, Integer> mapH = m4.a.h();
        if (mapH == null || mapH.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Integer> entry : mapH.entrySet()) {
            Integer value = entry.getValue();
            String key = entry.getKey();
            int iIntValue = value == null ? 20 : entry.getValue().intValue();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1488863881")) {
                iSurgeon3.surgeon$dispatch("1488863881", new Object[]{this, key, Integer.valueOf(iIntValue)});
            } else if (TextUtils.isEmpty(key)) {
                continue;
            } else {
                synchronized (this.f14684a) {
                    try {
                        if (!this.f14684a.containsKey(key)) {
                            this.f14684a.put(key, new LruCache(iIntValue));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public static h e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2098704943") ? (h) iSurgeon.surgeon$dispatch("2098704943", new Object[0]) : a.f14685a;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048887542")) {
            iSurgeon.surgeon$dispatch("-2048887542", new Object[]{this, str});
            return;
        }
        synchronized (this.f14684a) {
            try {
                LruCache lruCache = (LruCache) this.f14684a.get(str);
                if (lruCache != null) {
                    lruCache.evictAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String b(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391967130")) {
            return (String) iSurgeon.surgeon$dispatch("1391967130", new Object[]{this, str, aHETemplateItem});
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(aHETemplateItem.getIdentifier());
        sbA.append("_");
        sbA.append(o6.d.k(AHEngine.p()));
        return sbA.toString();
    }

    public final AHEWidgetNode c(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380797567")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1380797567", new Object[]{this, str, aHETemplateItem});
        }
        if (!r5.b.c(aHETemplateItem, str)) {
            return null;
        }
        synchronized (this.f14684a) {
            try {
                LruCache lruCache = (LruCache) this.f14684a.get(d(str));
                if (lruCache == null) {
                    return null;
                }
                return (AHEWidgetNode) lruCache.get(b(aHETemplateItem, str));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String d(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204365396")) {
            return (String) iSurgeon.surgeon$dispatch("1204365396", new Object[]{this, str});
        }
        return this.f14684a.get(str) != null ? str : "public_cache";
    }

    public final void f(String str, AHETemplateItem aHETemplateItem, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256679966")) {
            iSurgeon.surgeon$dispatch("-256679966", new Object[]{this, str, aHETemplateItem, aHEWidgetNode});
            return;
        }
        if (r5.b.c(aHETemplateItem, str)) {
            synchronized (this.f14684a) {
                try {
                    LruCache lruCache = (LruCache) this.f14684a.get(d(str));
                    if (lruCache != null) {
                        lruCache.put(b(aHETemplateItem, str), aHEWidgetNode);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
