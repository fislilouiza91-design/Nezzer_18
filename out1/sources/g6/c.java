package g6;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements f6.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f13479a;

    public c(g gVar) {
        this.f13479a = gVar;
    }

    @Override // f6.b
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397814237")) {
            iSurgeon.surgeon$dispatch("397814237", new Object[]{this, view});
        } else {
            g gVar = this.f13479a;
            gVar.f13502t.a(gVar.f13500r);
        }
    }
}
