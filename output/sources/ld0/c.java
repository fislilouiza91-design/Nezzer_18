package ld0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f60668b;

    public c(d dVar, int i12) {
        this.f60668b = dVar;
        this.f60667a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21021766")) {
            iSurgeon.surgeon$dispatch("21021766", new Object[]{this, view});
            return;
        }
        d dVar = this.f60668b;
        com.aliexpress.component.photopickerv2.activity.multi.b bVar = dVar.f60672d;
        if (bVar != null) {
            int i12 = this.f60667a;
            bVar.a(dVar.p(i12), i12);
        }
    }
}
