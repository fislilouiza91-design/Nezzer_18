package e5;

import android.content.Context;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f51918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f51919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f51920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f51921d;

    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "230167653") ? (Context) iSurgeon.surgeon$dispatch("230167653", new Object[]{this}) : this.f51919b;
    }

    public final h b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "77273490") ? (h) iSurgeon.surgeon$dispatch("77273490", new Object[]{this}) : this.f51921d;
    }

    public final k c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-687802717") ? (k) iSurgeon.surgeon$dispatch("-687802717", new Object[]{this}) : this.f51918a;
    }

    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1253488885") ? (View) iSurgeon.surgeon$dispatch("-1253488885", new Object[]{this}) : this.f51920c;
    }

    public final void e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705452689")) {
            iSurgeon.surgeon$dispatch("-1705452689", new Object[]{this, context});
        } else {
            this.f51919b = context;
        }
    }

    public final void f(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312171808")) {
            iSurgeon.surgeon$dispatch("1312171808", new Object[]{this, dVar});
        } else {
            this.f51921d = dVar;
        }
    }

    public final void g(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630987467")) {
            iSurgeon.surgeon$dispatch("-630987467", new Object[]{this, eVar});
        } else {
            this.f51918a = eVar;
        }
    }

    public final void h(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711839541")) {
            iSurgeon.surgeon$dispatch("1711839541", new Object[]{this, view});
        } else {
            this.f51920c = view;
        }
    }
}
