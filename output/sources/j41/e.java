package j41;

import android.widget.Switch;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Switch f56936a;

    public final void a(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864101633")) {
            iSurgeon.surgeon$dispatch("864101633", new Object[]{this, str, "ae-secret", "ae-secret", Boolean.valueOf(z12)});
            return;
        }
        f fVar = new f();
        fVar.f(str);
        fVar.c();
        fVar.d("ae-secret");
        fVar.e(z12);
        fVar.asyncRequest(new com.aliexpress.module.view.im.chatsetting.a(this, z12));
    }
}
