package qu0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a.C0880a f66768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f66769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f66770c;

    public b(a.C0880a c0880a, int i12, a aVar) {
        this.f66768a = c0880a;
        this.f66769b = i12;
        this.f66770c = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307318808")) {
            iSurgeon.surgeon$dispatch("1307318808", new Object[]{this, view});
            return;
        }
        a aVar = this.f66770c;
        a.b bVarB = aVar.b();
        if (bVarB != null) {
            bVarB.a(this.f66769b, this.f66768a);
        }
        aVar.a();
    }
}
