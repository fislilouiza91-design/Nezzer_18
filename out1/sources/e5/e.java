package e5;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13040a;

    public e(@NonNull c cVar) {
        this.f13040a = cVar;
    }

    public final void a(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913240464")) {
            iSurgeon.surgeon$dispatch("-1913240464", new Object[]{this, cVar});
            return;
        }
        AHEWidgetNode aHEWidgetNodeI = this.f13040a.i();
        if (aHEWidgetNodeI != null) {
            aHEWidgetNodeI.postEvent(cVar);
        }
    }
}
