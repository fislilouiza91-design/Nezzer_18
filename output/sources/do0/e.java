package do0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f51425a;

    public e(f fVar) {
        this.f51425a = fVar;
    }

    public final void a() {
        f fVar = this.f51425a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622355199")) {
            iSurgeon.surgeon$dispatch("1622355199", new Object[]{this});
            return;
        }
        try {
            ke.i.F(fVar.f51427e.getPage(), "DetailFeedbackContentTranslate", fVar.f51427e.getKvMap());
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
    }
}
