package c40;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static int b = 0;
    public static int c = 0;
    public static int d = 0;
    public static int e = 0;

    public static void a(com.aliexpress.android.globalhouyi.trigger.k kVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970854750")) {
            iSurgeon.surgeon$dispatch("-1970854750", new Object[]{str, kVar});
            return;
        }
        synchronized (h.class) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    a.put(str, kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(int i, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870142340")) {
            iSurgeon.surgeon$dispatch("-1870142340", new Object[]{Integer.valueOf(i), str, str2});
            return;
        }
        synchronized (h.class) {
            if (i > 1) {
                try {
                    HashMap map = new HashMap();
                    map.put("popTrackTag", "true");
                    map.put("trackUuid", str2);
                    map.put("layerType", str);
                    map.put("count", String.valueOf(i));
                    aj1.j.d("PoplayerCount", "onViewAddedDuplicated", map);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static com.aliexpress.android.globalhouyi.trigger.k c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397939076")) {
            return (com.aliexpress.android.globalhouyi.trigger.k) iSurgeon.surgeon$dispatch("-397939076", new Object[]{str});
        }
        synchronized (h.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.aliexpress.android.globalhouyi.trigger.k) a.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean d() {
        BaseConfigItem baseConfigItemW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292978063")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1292978063", new Object[0])).booleanValue();
        }
        synchronized (h.class) {
            try {
                Set setKeySet = a.keySet();
                if (setKeySet.isEmpty()) {
                    return false;
                }
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    com.aliexpress.android.globalhouyi.trigger.k kVar = (com.aliexpress.android.globalhouyi.trigger.k) a.get((String) it.next());
                    if (kVar != null && (baseConfigItemW = kVar.w()) != null && "level4".equals(baseConfigItemW.layerType)) {
                        String strD = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
                        if (x.f(strD) && strD.contains("manual_web_pop")) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (Exception e2) {
                l.a("PoplayerLayerUtil_isManualPopShowing", e2);
                return false;
            }
        }
    }

    public static boolean e() {
        BaseConfigItem baseConfigItemW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456593730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("456593730", new Object[0])).booleanValue();
        }
        synchronized (h.class) {
            try {
                Set setKeySet = a.keySet();
                if (setKeySet.isEmpty()) {
                    return false;
                }
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    com.aliexpress.android.globalhouyi.trigger.k kVar = (com.aliexpress.android.globalhouyi.trigger.k) a.get((String) it.next());
                    if (kVar != null && (baseConfigItemW = kVar.w()) != null && "level4".equals(baseConfigItemW.layerType)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void f(String str, String str2) {
        byte b2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955816555")) {
            iSurgeon.surgeon$dispatch("955816555", new Object[]{str, str2});
            return;
        }
        synchronized (h.class) {
            try {
                if (x.c(str)) {
                    return;
                }
                switch (str.hashCode()) {
                    case -1106127571:
                        if (!str.equals("level1")) {
                            b2 = -1;
                        }
                        break;
                    case -1106127570:
                        if (!str.equals("level2")) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case -1106127569:
                        if (!str.equals("level3")) {
                            b2 = -1;
                        } else {
                            b2 = 2;
                        }
                        break;
                    case -1106127568:
                        if (!str.equals("level4")) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                if (b2 == 0) {
                    int i = b + 1;
                    b = i;
                    b(i, str, str2);
                } else if (b2 == 1) {
                    int i2 = c + 1;
                    c = i2;
                    b(i2, str, str2);
                } else if (b2 == 2) {
                    int i3 = d + 1;
                    d = i3;
                    b(i3, str, str2);
                } else if (b2 == 3) {
                    int i4 = e + 1;
                    e = i4;
                    b(i4, str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void g(String str, String str2) {
        byte b2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63800198")) {
            iSurgeon.surgeon$dispatch("-63800198", new Object[]{str, str2});
            return;
        }
        synchronized (h.class) {
            try {
                if (x.c(str)) {
                    return;
                }
                switch (str.hashCode()) {
                    case -1106127571:
                        if (!str.equals("level1")) {
                            b2 = -1;
                        }
                        break;
                    case -1106127570:
                        if (!str.equals("level2")) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case -1106127569:
                        if (!str.equals("level3")) {
                            b2 = -1;
                        } else {
                            b2 = 2;
                        }
                        break;
                    case -1106127568:
                        if (!str.equals("level4")) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                if (b2 == 0) {
                    b--;
                } else if (b2 == 1) {
                    c--;
                } else if (b2 == 2) {
                    d--;
                } else if (b2 == 3) {
                    e--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.aliexpress.android.globalhouyi.trigger.k h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088871354")) {
            return (com.aliexpress.android.globalhouyi.trigger.k) iSurgeon.surgeon$dispatch("-1088871354", new Object[]{str});
        }
        synchronized (h.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return (com.aliexpress.android.globalhouyi.trigger.k) a.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i() {
        BaseConfigItem baseConfigItemW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879311864")) {
            iSurgeon.surgeon$dispatch("-1879311864", new Object[0]);
            return;
        }
        try {
            synchronized (h.class) {
                try {
                    Set setKeySet = a.keySet();
                    setKeySet.iterator();
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        com.aliexpress.android.globalhouyi.trigger.k kVar = (com.aliexpress.android.globalhouyi.trigger.k) a.get((String) it.next());
                        if (kVar != null && (baseConfigItemW = kVar.w()) != null && "level4".equals(baseConfigItemW.layerType)) {
                            String strD = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
                            if (x.f(strD) && !strD.contains("manual_web_pop")) {
                                PopLayer.m().R(kVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            l.a("PoplayerLayerUtil_removeTopPoplayer", e2);
        }
    }
}
