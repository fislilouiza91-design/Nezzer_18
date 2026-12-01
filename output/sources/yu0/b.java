package yu0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579054833")) {
            iSurgeon.surgeon$dispatch("579054833", new Object[0]);
        } else {
            ib0.a.c().u("new_user_landing_need_show_new_user_kr_lawful", false);
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447370471") ? ((Boolean) iSurgeon.surgeon$dispatch("447370471", new Object[0])).booleanValue() : ib0.a.c().a("need_enter_cookie_to_landing", true);
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907337668") ? ((Boolean) iSurgeon.surgeon$dispatch("1907337668", new Object[0])).booleanValue() : ib0.a.c().a("new_user_landing_need_show_new_user_kr_lawful", true);
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867851155")) {
            iSurgeon.surgeon$dispatch("1867851155", new Object[0]);
        } else {
            ib0.a.c().u("need_enter_cookie_to_landing", false);
        }
    }
}
