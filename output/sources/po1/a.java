package po1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f65896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f65897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f65899e;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-66753345") ? (String) iSurgeon.surgeon$dispatch("-66753345", new Object[]{this}) : this.f65895a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125628438") ? (String) iSurgeon.surgeon$dispatch("-2125628438", new Object[]{this}) : this.f65896b;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1543511605") ? (String) iSurgeon.surgeon$dispatch("1543511605", new Object[]{this}) : this.f65897c;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887662496") ? (String) iSurgeon.surgeon$dispatch("-887662496", new Object[]{this}) : this.f65898d;
    }

    public final List<LanguageBean> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-327556249") ? (List) iSurgeon.surgeon$dispatch("-327556249", new Object[]{this}) : this.f65899e;
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601615767")) {
            iSurgeon.surgeon$dispatch("601615767", new Object[]{this, str});
        } else {
            this.f65895a = str;
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934906932")) {
            iSurgeon.surgeon$dispatch("-1934906932", new Object[]{this, str});
        } else {
            this.f65896b = str;
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019778335")) {
            iSurgeon.surgeon$dispatch("-1019778335", new Object[]{this, str});
        } else {
            this.f65897c = str;
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082298902")) {
            iSurgeon.surgeon$dispatch("2082298902", new Object[]{this, str});
        } else {
            this.f65898d = str;
        }
    }

    public final void j(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336253661")) {
            iSurgeon.surgeon$dispatch("1336253661", new Object[]{this, arrayList});
        } else {
            this.f65899e = arrayList;
        }
    }
}
