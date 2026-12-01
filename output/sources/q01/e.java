package q01;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f66125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f66126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f66127c;

    public e(d.a aVar, int i12, d dVar) {
        this.f66125a = aVar;
        this.f66126b = i12;
        this.f66127c = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425511850")) {
            iSurgeon.surgeon$dispatch("-1425511850", new Object[]{this, view});
            return;
        }
        d dVar = this.f66127c;
        d.b bVarE = dVar.e();
        if (bVarE != null) {
            bVarE.a(this.f66126b, this.f66125a);
        }
        dVar.b();
    }
}
