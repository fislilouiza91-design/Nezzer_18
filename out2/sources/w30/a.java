package w30;

import android.content.SharedPreferences;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Calendar;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720591161")) {
            return (String) iSurgeon.surgeon$dispatch("-720591161", new Object[]{this});
        }
        try {
            Calendar calendar = Calendar.getInstance();
            i.e(calendar, "getInstance()");
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i = calendar.get(1);
            int i2 = calendar.get(2) + 1;
            int i3 = calendar.get(5);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append('-');
            sb.append(i2);
            sb.append('-');
            sb.append(i3);
            return sb.toString();
        } catch (Exception e) {
            l.a("calculateCurrentDay", e);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378451872")) {
            iSurgeon.surgeon$dispatch("378451872", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                SharedPreferences sharedPreferencesD = a.d();
                if (sharedPreferencesD == null) {
                } else {
                    sharedPreferencesD.edit().clear().apply();
                }
            } catch (Exception e) {
                l.a("clearPopCounts", e);
                f.h("SearchImageResultTriggerPopCountsManager clearPopCounts error.", e);
                kotlin.l lVar = kotlin.l.a;
            }
        }
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999350829")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1999350829", new Object[]{this, 0})).intValue();
        }
        synchronized (this) {
            try {
                a aVar = a;
                String strA = aVar.a();
                SharedPreferences sharedPreferencesD = aVar.d();
                if (sharedPreferencesD == null) {
                    return 0;
                }
                i.l(strA, "getPopCountsFor search_img_trigger_pop_count");
                return sharedPreferencesD.getInt(i.l(strA, "search_img_trigger_pop_count"), 0);
            } catch (Throwable th) {
                f.h("PopCountManager getPopCountsFor error.", th);
                return 0;
            }
        }
    }

    public final SharedPreferences d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998586847")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("998586847", new Object[]{this});
        }
        if (PopLayer.m() == null || PopLayer.m().c() == null) {
            return null;
        }
        return PopLayer.m().c().getSharedPreferences("sp_global_houyi_search_img_trigger_pop_count", 0);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1356825302")) {
            iSurgeon.surgeon$dispatch("1356825302", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                a aVar = a;
                String strA = aVar.a();
                SharedPreferences sharedPreferencesD = aVar.d();
                if (sharedPreferencesD == null) {
                    return;
                }
                int i = sharedPreferencesD.getInt(i.l(strA, "search_img_trigger_pop_count"), 0);
                i.l(strA, "increasePopCountsByDay search_img_trigger_pop_count");
                sharedPreferencesD.edit().putInt(i.l(strA, "search_img_trigger_pop_count"), i + 1).apply();
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                f.h("PopCountManager increasePopCounts error.", th);
            }
        }
    }
}
