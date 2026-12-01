package ib0;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static a b;
    public b a = new b();

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704068596")) {
            return (a) iSurgeon.surgeon$dispatch("-704068596", new Object[0]);
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static a d(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390234732")) {
            return (a) iSurgeon.surgeon$dispatch("-1390234732", new Object[]{context});
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        a aVar = new a();
                        b bVar = new b();
                        bVar.b = context;
                        bVar.h();
                        aVar.a = bVar;
                        b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static a e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190160726")) {
            return (a) iSurgeon.surgeon$dispatch("190160726", new Object[]{str});
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        a aVar = new a();
                        aVar.a = new b(str);
                        b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final void A(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71141919")) {
            iSurgeon.surgeon$dispatch("71141919", new Object[]{this, str, str2});
        } else {
            this.a.o(str, str2);
        }
    }

    public final void B(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285851685")) {
            iSurgeon.surgeon$dispatch("1285851685", new Object[]{this, str});
        } else {
            this.a.p(str);
        }
    }

    public final void C(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144937488")) {
            iSurgeon.surgeon$dispatch("144937488", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.o("needLoadHomeData", z ? "true" : "false");
        }
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021266297")) {
            iSurgeon.surgeon$dispatch("2021266297", new Object[]{this, Boolean.TRUE});
        } else {
            this.a.j("requestPermissionDialog", true);
        }
    }

    public final void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499615753")) {
            iSurgeon.surgeon$dispatch("499615753", new Object[]{this, Boolean.TRUE});
        } else {
            this.a.j("newShippingAddressSelectNotice", true);
        }
    }

    public final void F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904778335")) {
            iSurgeon.surgeon$dispatch("1904778335", new Object[]{this, 1});
        } else {
            this.a.l("strongWishListThreshold", 1);
        }
    }

    public final void G(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877113502")) {
            iSurgeon.surgeon$dispatch("877113502", new Object[]{this, str});
        } else {
            this.a.o("preferencesData", str);
        }
    }

    public final boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550258566") ? ((Boolean) iSurgeon.surgeon$dispatch("550258566", new Object[]{this})).booleanValue() : this.a.a("requestPermissionDialog", false);
    }

    public final void I(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189411773")) {
            iSurgeon.surgeon$dispatch("-189411773", new Object[]{this, application});
            return;
        }
        b bVar = this.a;
        if (bVar == null || application == null) {
            return;
        }
        bVar.q(application);
    }

    public final boolean a(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1663318849") ? ((Boolean) iSurgeon.surgeon$dispatch("1663318849", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue() : this.a.a(str, z);
    }

    public final float b(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-254091443") ? ((Float) iSurgeon.surgeon$dispatch("-254091443", new Object[]{this, str, Float.valueOf(f)})).floatValue() : this.a.c(str, f);
    }

    public final int f(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-711772186") ? ((Integer) iSurgeon.surgeon$dispatch("-711772186", new Object[]{this, str, Integer.valueOf(i)})).intValue() : this.a.d(str, i);
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421930177") ? ((Boolean) iSurgeon.surgeon$dispatch("-1421930177", new Object[]{this})).booleanValue() : this.a.a("IS_ENABLE_WHITE_LIST", true);
    }

    public final ArrayList h() {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443998636")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("443998636", new Object[]{this, "CACHE_RECENTLY_ORDER_SEARCH", 5});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Map<String, String>> arrayListJ = c().j("CACHE_RECENTLY_ORDER_SEARCH");
        if (arrayListJ != null && arrayListJ.size() > 0) {
            for (int i = 0; i < arrayListJ.size(); i++) {
                if (i < 5 && (map = arrayListJ.get(i)) != null && map.keySet().size() > 0) {
                    Iterator<String> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
            }
        }
        return arrayList;
    }

    public final long i(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1017035339") ? ((Long) iSurgeon.surgeon$dispatch("-1017035339", new Object[]{this, str, Long.valueOf(j)})).longValue() : this.a.e(str, j);
    }

    public final ArrayList<Map<String, String>> j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1069805281") ? (ArrayList) iSurgeon.surgeon$dispatch("-1069805281", new Object[]{this, str}) : this.a.f(str);
    }

    @Deprecated
    public final boolean k(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803857864")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1803857864", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            return com.aidc.immortal.a.a.getSharedPreferences("com.alibaba.aliexpresshd", 4).getBoolean(str, z);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            return false;
        }
    }

    public final b l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "904224783") ? (b) iSurgeon.surgeon$dispatch("904224783", new Object[]{this}) : this.a;
    }

    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "555749545") ? (String) iSurgeon.surgeon$dispatch("555749545", new Object[]{this}) : this.a.g("searchbarkeyword", null);
    }

    public final String n(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1986041448") ? (String) iSurgeon.surgeon$dispatch("1986041448", new Object[]{this, str, str2}) : this.a.g(str, str2);
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-23988258") ? ((Integer) iSurgeon.surgeon$dispatch("-23988258", new Object[]{this, 1})).intValue() : this.a.d("strongWishListThreshold", 1);
    }

    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1958865880") ? (String) iSurgeon.surgeon$dispatch("1958865880", new Object[]{this}) : this.a.g("preferencesData", InitSecurityBridge.BLANK_STRING);
    }

    public final ArrayList q(int i, String str) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438880322")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-438880322", new Object[]{this, str, Integer.valueOf(i)});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Map<String, String>> arrayListJ = c().j(str);
        if (arrayListJ != null && arrayListJ.size() > 0) {
            for (int i2 = 0; i2 < arrayListJ.size(); i2++) {
                if (i2 < i && (map = arrayListJ.get(i2)) != null && map.keySet().size() > 0) {
                    Iterator<String> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(map.get(it.next()));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734771604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("734771604", new Object[]{this})).booleanValue();
        }
        String strG = this.a.g("needLoadHomeData", InitSecurityBridge.BLANK_STRING);
        return !TextUtils.isEmpty(strG) && "true".equals(strG);
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "288274112") ? ((Boolean) iSurgeon.surgeon$dispatch("288274112", new Object[]{this})).booleanValue() : !this.a.a("newShippingAddressSelectNotice", false);
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435159005")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1435159005", new Object[]{this})).booleanValue();
        }
        b bVar = this.a;
        return bVar != null && bVar.i();
    }

    public final void u(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2070085156")) {
            iSurgeon.surgeon$dispatch("2070085156", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            this.a.j(str, z);
        }
    }

    public final void v(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947521020")) {
            iSurgeon.surgeon$dispatch("-1947521020", new Object[]{this, str, Float.valueOf(f)});
        } else {
            this.a.k(str, f);
        }
    }

    public final void w(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503478694")) {
            iSurgeon.surgeon$dispatch("-503478694", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            this.a.l(str, i);
        }
    }

    public final void x(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145095226")) {
            iSurgeon.surgeon$dispatch("1145095226", new Object[]{this, str, Long.valueOf(j)});
        } else {
            this.a.m(str, j);
        }
    }

    public final void y(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746056661")) {
            iSurgeon.surgeon$dispatch("-1746056661", new Object[]{this, str, map, 50, str2});
        } else {
            this.a.n(str, str2, map);
        }
    }

    @Deprecated
    public final void z(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616815421")) {
            iSurgeon.surgeon$dispatch("1616815421", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        try {
            com.aidc.immortal.a.a.getSharedPreferences("com.alibaba.aliexpresshd", 4).edit().putBoolean(str, z).apply();
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }
}
