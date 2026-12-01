package ld0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;

    public c(d dVar, int i) {
        this.b = dVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21021766")) {
            iSurgeon.surgeon$dispatch("21021766", new Object[]{this, view});
            return;
        }
        d dVar = this.b;
        com.aliexpress.component.photopickerv2.activity.multi.b bVar = dVar.d;
        if (bVar != null) {
            int i = this.a;
            bVar.a(dVar.p(i), i);
        }
    }
}
