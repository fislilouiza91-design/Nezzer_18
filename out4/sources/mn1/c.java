package mn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import mn1.a.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ d c;
    public final /* synthetic */ a d;

    public c(a aVar, String str, Map map, d dVar) {
        this.d = aVar;
        this.a = str;
        this.b = map;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016637886")) {
            iSurgeon.surgeon$dispatch("1016637886", new Object[]{this});
        } else {
            a aVar = this.d;
            aVar.e.a(aVar.new f(this.a, this.b, this.c));
        }
    }
}
