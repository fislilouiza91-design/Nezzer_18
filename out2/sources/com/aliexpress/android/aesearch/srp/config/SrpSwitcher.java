package com.aliexpress.android.aesearch.srp.config;

import ab0.b;
import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SrpSwitcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile boolean c;

    @NotNull
    public static final SrpSwitcher a = new SrpSwitcher();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public static final e d = f.b(new a<ab0.a>() { // from class: com.aliexpress.android.aesearch.srp.config.SrpSwitcher$kvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.a m471invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1314858667") ? (ab0.a) iSurgeon.surgeon$dispatch("-1314858667", new Object[]{this}) : b.a(com.aidc.immortal.a.a, "searchx_switcher_");
        }
    });

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742812801")) {
            iSurgeon.surgeon$dispatch("-742812801", new Object[]{str, map});
            return;
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                boolean zEquals = "true".equals((String) entry.getValue());
                Boolean boolValueOf = Boolean.valueOf(zEquals);
                LinkedHashMap linkedHashMap = b;
                i.e(str2, "key");
                linkedHashMap.put(str2, boolValueOf);
                a.d(str2, zEquals);
            }
        }
    }

    public final boolean b(@NotNull String str, boolean z) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197287731")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1197287731", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        Boolean bool = (Boolean) b.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1057439351")) {
            config = (String) iSurgeon2.surgeon$dispatch("1057439351", new Object[]{this, str});
        } else {
            synchronized (this) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1443769215")) {
                    iSurgeon3.surgeon$dispatch("1443769215", new Object[]{this});
                } else if (!c) {
                    c = true;
                    try {
                        zg0.a.c("ae_searchx_switcher", new c());
                    } catch (Exception unused) {
                    }
                }
            }
            config = null;
            try {
                config = OrangeConfig.getInstance().getConfig("ae_searchx_switcher", str, (String) null);
            } catch (Exception unused2) {
            }
        }
        if (config != null) {
            boolean zEquals = "true".equals(config);
            b.put(str, Boolean.valueOf(zEquals));
            d(str, zEquals);
            return zEquals;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1218910764")) {
            z = ((Boolean) iSurgeon4.surgeon$dispatch("1218910764", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        } else {
            try {
                z = c().getBoolean(str, z);
            } catch (Exception unused3) {
            }
        }
        b.put(str, Boolean.valueOf(z));
        return z;
    }

    public final ab0.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885153597")) {
            return (ab0.a) iSurgeon.surgeon$dispatch("1885153597", new Object[]{this});
        }
        Object value = d.getValue();
        i.e(value, "<get-kvCache>(...)");
        return (ab0.a) value;
    }

    public final void d(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518572633")) {
            iSurgeon.surgeon$dispatch("-1518572633", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            try {
                c().putBoolean(str, z);
            } catch (Exception unused) {
            }
        }
    }
}
