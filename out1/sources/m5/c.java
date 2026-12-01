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
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14667a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14668a = new c();
    }

    public c() {
        HashMap map = new HashMap();
        this.f14667a = map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85516041")) {
            iSurgeon.surgeon$dispatch("85516041", new Object[]{this});
        } else {
            map.put("public_cache", new LruCache(100));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-607607365")) {
            iSurgeon2.surgeon$dispatch("-607607365", new Object[]{this});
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
            if (InstrumentAPI.support(iSurgeon3, "-1844549562")) {
                iSurgeon3.surgeon$dispatch("-1844549562", new Object[]{this, key, Integer.valueOf(iIntValue)});
            } else if (TextUtils.isEmpty(key)) {
                continue;
            } else {
                synchronized (this.f14667a) {
                    try {
                        if (!this.f14667a.containsKey(key)) {
                            this.f14667a.put(key, new LruCache(iIntValue));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public static c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "618174415") ? (c) iSurgeon.surgeon$dispatch("618174415", new Object[0]) : a.f14668a;
    }

    public final String a(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84133335")) {
            return (String) iSurgeon.surgeon$dispatch("84133335", new Object[]{this, str, aHETemplateItem});
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(aHETemplateItem.getIdentifier());
        sbA.append("_");
        sbA.append(o6.d.k(AHEngine.p()));
        return sbA.toString();
    }

    public final AHEWidgetNode b(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254719972")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("254719972", new Object[]{this, str, aHETemplateItem});
        }
        if (!r5.b.c(aHETemplateItem, str)) {
            return null;
        }
        synchronized (this.f14667a) {
            try {
                LruCache lruCache = (LruCache) this.f14667a.get(c(str));
                if (lruCache == null) {
                    return null;
                }
                return (AHEWidgetNode) lruCache.get(a(aHETemplateItem, str));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String c(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825459703")) {
            return (String) iSurgeon.surgeon$dispatch("825459703", new Object[]{this, str});
        }
        return this.f14667a.get(str) != null ? str : "public_cache";
    }

    public final void e(String str, AHETemplateItem aHETemplateItem, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095243809")) {
            iSurgeon.surgeon$dispatch("-1095243809", new Object[]{this, str, aHETemplateItem, aHEWidgetNode});
            return;
        }
        if (r5.b.c(aHETemplateItem, str)) {
            synchronized (this.f14667a) {
                try {
                    LruCache lruCache = (LruCache) this.f14667a.get(c(str));
                    if (lruCache != null) {
                        lruCache.put(a(aHETemplateItem, str), aHEWidgetNode);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
