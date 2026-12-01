package g6;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements f6.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f13480a;

    public d(g gVar) {
        this.f13480a = gVar;
    }

    @Override // f6.d
    public final boolean onLongClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133658148")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2133658148", new Object[]{this, view})).booleanValue();
        }
        g gVar = this.f13480a;
        return gVar.f13503u.a(gVar.f13501s);
    }
}
