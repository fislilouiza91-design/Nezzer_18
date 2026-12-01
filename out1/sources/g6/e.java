package g6;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements f6.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f13481a;

    public e(g gVar) {
        this.f13481a = gVar;
    }

    @Override // f6.b
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672573851")) {
            iSurgeon.surgeon$dispatch("672573851", new Object[]{this, view});
        } else {
            this.f13481a.f13504v.a();
        }
    }
}
