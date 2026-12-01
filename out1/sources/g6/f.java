package g6;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements f6.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f13482a;

    public f(g gVar) {
        this.f13482a = gVar;
    }

    @Override // f6.d
    public final boolean onLongClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739291362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1739291362", new Object[]{this, view})).booleanValue();
        }
        this.f13482a.f13505w.a();
        return true;
    }
}
