package tg0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f69225b = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f69226a = null;

    public static p a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1480385814") ? (p) iSurgeon.surgeon$dispatch("-1480385814", new Object[0]) : f69225b;
    }

    public final synchronized String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188579021")) {
            return (String) iSurgeon.surgeon$dispatch("-188579021", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.f69226a)) {
            return this.f69226a;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String strN = InstrumentAPI.support(iSurgeon2, "-624834255") ? (String) iSurgeon2.surgeon$dispatch("-624834255", new Object[]{this}) : ib0.a.c().n("selected_address_zip_code_key", null);
        this.f69226a = strN;
        return strN;
    }

    public final synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258402758")) {
            iSurgeon.surgeon$dispatch("1258402758", new Object[]{this});
            return;
        }
        this.f69226a = "";
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2124178947")) {
            iSurgeon2.surgeon$dispatch("2124178947", new Object[]{this, ""});
        } else {
            ib0.a.c().A("selected_address_zip_code_key", "");
        }
    }

    public final synchronized void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489297694")) {
            iSurgeon.surgeon$dispatch("489297694", new Object[]{this, str});
            return;
        }
        this.f69226a = str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2124178947")) {
            iSurgeon2.surgeon$dispatch("2124178947", new Object[]{this, str});
        } else {
            ib0.a.c().A("selected_address_zip_code_key", str);
        }
    }
}
