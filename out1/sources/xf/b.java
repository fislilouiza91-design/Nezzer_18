package xf;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import th.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static SharedPreferences f16894a;

    public static final class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1270059386")) {
                iSurgeon.surgeon$dispatch("1270059386", new Object[]{this, sharedPreferences, str});
                return;
            }
            StringBuilder sbA = androidx.appcompat.view.a.a("onMultiSPChanged: ", str, "=");
            sbA.append(b.e(str, CodeInputView.EMPTY_TEXT));
            sf.a.a("SharedPreferences", sbA.toString());
        }
    }

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560534609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("560534609", new Object[]{str, Boolean.FALSE})).booleanValue();
        }
        try {
            return d().getBoolean(str, false);
        } catch (Throwable th2) {
            i.b("PushMultiSp_getBooleanValue", th2);
            th2.printStackTrace();
            return false;
        }
    }

    public static int b(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912854072")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-912854072", new Object[]{str, Integer.valueOf(i10)})).intValue();
        }
        try {
            return d().getInt(str, i10);
        } catch (Throwable th2) {
            i.b("PushMultiSp_getIntValue", th2);
            th2.printStackTrace();
            return i10;
        }
    }

    public static long c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289670305")) {
            return ((Long) iSurgeon.surgeon$dispatch("-289670305", new Object[]{str, 0L})).longValue();
        }
        try {
            return d().getLong(str, 0L);
        } catch (Throwable th2) {
            i.b("PushMultiSp_getLongValue", th2);
            th2.printStackTrace();
            return 0L;
        }
    }

    public static SharedPreferences d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522288294")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-1522288294", new Object[0]);
        }
        SharedPreferences sharedPreferences = f16894a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        th.b bVar = (th.b) c.a(com.aidc.immortal.a.f6247a, "sp_file_name_push_config", false);
        bVar.registerOnSharedPreferenceChangeListener(new a());
        f16894a = bVar;
        return bVar;
    }

    public static String e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694677320")) {
            return (String) iSurgeon.surgeon$dispatch("1694677320", new Object[]{str, str2});
        }
        try {
            return d().getString(str, str2);
        } catch (Throwable th2) {
            i.b("PushMultiSp_getStringValue", th2);
            th2.printStackTrace();
            return str2;
        }
    }

    public static void f(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222756441")) {
            iSurgeon.surgeon$dispatch("222756441", new Object[]{str, Boolean.valueOf(z10)});
            return;
        }
        try {
            d().edit().putBoolean(str, z10).apply();
        } catch (Throwable th2) {
            i.b("PushMultiSp_setBooleanValue", th2);
            th2.printStackTrace();
        }
    }

    public static void g(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347173407")) {
            iSurgeon.surgeon$dispatch("-1347173407", new Object[]{str, Integer.valueOf(i10)});
            return;
        }
        try {
            d().edit().putInt(str, i10).apply();
        } catch (Throwable th2) {
            i.b("PushMultiSp_setIntValue", th2);
            th2.printStackTrace();
        }
    }

    public static void h(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868668193")) {
            iSurgeon.surgeon$dispatch("-868668193", new Object[]{str, Long.valueOf(j10)});
            return;
        }
        try {
            d().edit().putLong(str, j10).apply();
        } catch (Throwable th2) {
            i.b("PushMultiSp_setLongValue", th2);
            th2.printStackTrace();
        }
    }

    public static void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237321828")) {
            iSurgeon.surgeon$dispatch("1237321828", new Object[]{str, str2});
            return;
        }
        try {
            d().edit().putString(str, str2).apply();
        } catch (Throwable th2) {
            i.b("PushMultiSp_setStringValue", th2);
            th2.printStackTrace();
        }
    }
}
