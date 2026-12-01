package t40;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import tg0.k;
import tg0.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187344461")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("187344461", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (ib0.a.c().a("pref_key_isHomeZipCodeClick", false) || tg0.b.c().a() != null || k.a().b() != null || !TextUtils.isEmpty(p.a().b())) {
            return false;
        }
        int iF = ib0.a.c().f("pref_key_homeZipCodeShowCount", 0);
        long jI = ib0.a.c().i("pref_key_homeZipCodeLastShowTime", 0L);
        if (iF > i) {
            return false;
        }
        if (System.currentTimeMillis() - jI > 86400000) {
            ib0.a.c().w("pref_key_homeZipCodeShowCount", iF + 1);
            ib0.a.c().x("pref_key_homeZipCodeLastShowTime", System.currentTimeMillis());
        }
        return true;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568878275")) {
            iSurgeon.surgeon$dispatch("-568878275", new Object[]{this});
        } else {
            ib0.a.c().u("pref_key_isHomeZipCodeClick", true);
        }
    }
}
