package xf;

import android.content.SharedPreferences;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604443087")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1604443087", new Object[]{str, 0})).intValue();
        }
        try {
            return c().getInt(str, 0);
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_getInt", th2);
            th2.printStackTrace();
            return 0;
        }
    }

    public static long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374937802")) {
            return ((Long) iSurgeon.surgeon$dispatch("1374937802", new Object[]{"push_xfw_last_show_time", 0L})).longValue();
        }
        try {
            return c().getLong("push_xfw_last_show_time", 0L);
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_getLong", th2);
            th2.printStackTrace();
            return 0L;
        }
    }

    public static SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "389755412") ? (SharedPreferences) iSurgeon.surgeon$dispatch("389755412", new Object[0]) : com.aidc.immortal.a.f6247a.getSharedPreferences("ae_push_channel_sp", 0);
    }

    public static String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762121469")) {
            return (String) iSurgeon.surgeon$dispatch("762121469", new Object[]{str, CodeInputView.EMPTY_TEXT});
        }
        try {
            return c().getString(str, CodeInputView.EMPTY_TEXT);
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_getString", th2);
            th2.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static void e(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396149595")) {
            iSurgeon.surgeon$dispatch("-1396149595", new Object[]{str, Integer.valueOf(i10)});
            return;
        }
        try {
            c().edit().putInt(str, i10).apply();
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_putInt", th2);
            th2.printStackTrace();
        }
    }

    public static void f(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757898929")) {
            iSurgeon.surgeon$dispatch("-757898929", new Object[]{"push_xfw_last_show_time", Long.valueOf(j10)});
            return;
        }
        try {
            c().edit().putLong("push_xfw_last_show_time", j10).apply();
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_putLong", th2);
            th2.printStackTrace();
        }
    }

    public static void g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959079146")) {
            iSurgeon.surgeon$dispatch("959079146", new Object[]{str, str2});
            return;
        }
        try {
            c().edit().putString(str, str2).apply();
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_putString", th2);
            th2.printStackTrace();
        }
    }

    public static void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811245178")) {
            iSurgeon.surgeon$dispatch("1811245178", new Object[]{"push_xfw_user_continue_cancel_count"});
            return;
        }
        try {
            c().edit().remove("push_xfw_user_continue_cancel_count").apply();
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_remove", th2);
            th2.printStackTrace();
        }
    }
}
