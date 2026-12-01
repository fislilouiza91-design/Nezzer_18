package yn0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f74675a;

    public j(e eVar) {
        this.f74675a = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891483047")) {
            iSurgeon.surgeon$dispatch("891483047", new Object[]{this, view});
            return;
        }
        e eVar = this.f74675a;
        eVar.D.setVisibility(8);
        eVar.E.setVisibility(0);
    }
}
