package yn0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class v implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f74744a;

    public v(r rVar) {
        this.f74744a = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358327186")) {
            iSurgeon.surgeon$dispatch("-1358327186", new Object[]{this, view});
            return;
        }
        r rVar = this.f74744a;
        rVar.G.setVisibility(8);
        rVar.H.setVisibility(0);
    }
}
