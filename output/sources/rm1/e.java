package rm1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f67550b;

    public e(f fVar, int i12) {
        this.f67550b = fVar;
        this.f67549a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735243236")) {
            iSurgeon.surgeon$dispatch("735243236", new Object[]{this, view});
            return;
        }
        f fVar = this.f67550b;
        c cVar = fVar.f67553c;
        if (cVar != null) {
            cVar.a((String) fVar.f67551a.get(this.f67549a));
        }
    }
}
