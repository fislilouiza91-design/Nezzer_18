package sh0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1067921491") ? (String) iSurgeon.surgeon$dispatch("1067921491", new Object[]{this}) : "ae_android_painter_networksdk_enable";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644257352")) {
            iSurgeon.surgeon$dispatch("644257352", new Object[]{this, str, map});
        }
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665009252")) {
            iSurgeon.surgeon$dispatch("-1665009252", new Object[]{this, application});
        }
    }
}
