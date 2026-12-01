package i01;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f55507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zz0.c f55508b;

    public d(e eVar, zz0.c cVar) {
        this.f55507a = eVar;
        this.f55508b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94628346")) {
            iSurgeon.surgeon$dispatch("94628346", new Object[]{this, view});
        } else {
            this.f55507a.f55510b.a(this.f55508b);
        }
    }
}
