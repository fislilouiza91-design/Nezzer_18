package dy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<wx.a> a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196742489")) {
            return (List) iSurgeon.surgeon$dispatch("-196742489", new Object[]{this, Boolean.valueOf(z)});
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(new d());
        }
        for (int i = 0; i < 6; i++) {
            arrayList.add(new b());
        }
        return arrayList;
    }
}
