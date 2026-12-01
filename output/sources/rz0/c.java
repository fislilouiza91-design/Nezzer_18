package rz0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.unit.IShareUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IShareUnit f67765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f67766c;

    public c(d dVar, int i12, IShareUnit iShareUnit) {
        this.f67766c = dVar;
        this.f67764a = i12;
        this.f67765b = iShareUnit;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308396884")) {
            iSurgeon.surgeon$dispatch("308396884", new Object[]{this, view});
            return;
        }
        d.a aVar = this.f67766c.f67768b;
        if (aVar != null) {
            aVar.b(this.f67764a, this.f67765b);
        }
    }
}
