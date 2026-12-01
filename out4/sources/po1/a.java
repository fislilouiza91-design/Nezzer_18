package po1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public String b;
    public String c;
    public String d;
    public ArrayList e;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-66753345") ? (String) iSurgeon.surgeon$dispatch("-66753345", new Object[]{this}) : this.a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125628438") ? (String) iSurgeon.surgeon$dispatch("-2125628438", new Object[]{this}) : this.b;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1543511605") ? (String) iSurgeon.surgeon$dispatch("1543511605", new Object[]{this}) : this.c;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887662496") ? (String) iSurgeon.surgeon$dispatch("-887662496", new Object[]{this}) : this.d;
    }

    public final List<LanguageBean> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-327556249") ? (List) iSurgeon.surgeon$dispatch("-327556249", new Object[]{this}) : this.e;
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601615767")) {
            iSurgeon.surgeon$dispatch("601615767", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934906932")) {
            iSurgeon.surgeon$dispatch("-1934906932", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019778335")) {
            iSurgeon.surgeon$dispatch("-1019778335", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082298902")) {
            iSurgeon.surgeon$dispatch("2082298902", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void j(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336253661")) {
            iSurgeon.surgeon$dispatch("1336253661", new Object[]{this, arrayList});
        } else {
            this.e = arrayList;
        }
    }
}
