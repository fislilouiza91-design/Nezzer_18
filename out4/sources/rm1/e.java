package rm1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public e(f fVar, int i) {
        this.b = fVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735243236")) {
            iSurgeon.surgeon$dispatch("735243236", new Object[]{this, view});
            return;
        }
        f fVar = this.b;
        c cVar = fVar.c;
        if (cVar != null) {
            cVar.a((String) fVar.a.get(this.a));
        }
    }
}
