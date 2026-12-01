package uw;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile boolean c;
    public static boolean e;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final boolean d = Log.isLoggable("DarkModeOrange", 2);

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586852513")) {
            iSurgeon.surgeon$dispatch("-586852513", new Object[]{str});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                a.c(str);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920613696")) {
            iSurgeon.surgeon$dispatch("-920613696", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1365939781")) {
            iSurgeon2.surgeon$dispatch("1365939781", new Object[]{a});
        } else {
            if (e) {
                return;
            }
            e = true;
            zg0.a.e(d ? "ae_android_home_ab_config" : "ae_android_home_dark_mode", new com.aliexpress.app.optimize.startup.abtest.c(1));
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315029559")) {
            iSurgeon.surgeon$dispatch("1315029559", new Object[]{this, str});
            return;
        }
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("darkModeBlackList", InitSecurityBridge.BLANK_STRING);
                i.e(strOptString, "darkModeBlackListStr");
                y4.a.a = g(strOptString);
                String strOptString2 = jSONObject.optString("contentDarkModeBlackList", InitSecurityBridge.BLANK_STRING);
                i.e(strOptString2, "contentDarkModeBlackListStr");
                y4.a.b = f(strOptString2);
                y4.a.c = e(jSONObject.optJSONArray("colorMapConfig"));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812397466")) {
            iSurgeon.surgeon$dispatch("-1812397466", new Object[]{this});
        } else {
            y4.a.a = r.g(new String[]{"ae_home_banner", "searchbar", "ae_home_new_big_sale_mixed_many_codes"});
            y4.a.b = q.b("ae_home_us_usp");
        }
    }

    public final HashMap<String, String> e(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338465464")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1338465464", new Object[]{this, jSONArray});
        }
        HashMap<String, String> map = new HashMap<>();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObject.getString(next);
                        i.e(next, "key");
                        i.e(string, "value");
                        map.put(next, string);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return map;
    }

    public final List<String> f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263169086")) {
            return (List) iSurgeon.surgeon$dispatch("-1263169086", new Object[]{this, str});
        }
        if (str.length() == 0) {
            return EmptyList.INSTANCE;
        }
        List listM = w.M(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(s.m(listM));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(w.X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<String> g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737308931")) {
            return (List) iSurgeon.surgeon$dispatch("-1737308931", new Object[]{this, str});
        }
        if (str.length() == 0) {
            return EmptyList.INSTANCE;
        }
        List listM = w.M(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(s.m(listM));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(w.X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565287044")) {
            iSurgeon.surgeon$dispatch("-565287044", new Object[]{this});
        } else {
            if (c) {
                return;
            }
            c = true;
            b.postDelayed(new com.aliexpress.app.optimize.startup.abtest.b(1), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }
}
