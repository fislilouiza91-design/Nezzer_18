package jr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.base.AccsDataListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57162a = new ArrayList();

    public final synchronized void a(com.aliexpress.module.imsdk.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681972467")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1681972467", new Object[]{this, dVar})).getClass();
        } else {
            this.f57162a.add(dVar);
        }
    }

    public final List<AccsDataListener> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2044242541") ? (List) iSurgeon.surgeon$dispatch("2044242541", new Object[]{this}) : this.f57162a;
    }
}
