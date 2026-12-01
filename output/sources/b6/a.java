package b6;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f5613d;

    public a(b bVar, Object obj, Object obj2, String str) {
        this.f5613d = bVar;
        this.f5610a = obj;
        this.f5611b = obj2;
        this.f5612c = str;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756103000")) {
            iSurgeon.surgeon$dispatch("-756103000", new Object[]{this});
            return;
        }
        b bVar = this.f5613d;
        HashMap map = bVar.f5615b;
        Object obj = this.f5610a;
        map.remove(obj);
        Object obj2 = this.f5611b;
        String str = this.f5612c;
        if (bVar.r(obj, obj2, str)) {
            return;
        }
        if (!bVar.t(str, obj, obj2, b.j(bVar))) {
            bVar.f5616c.put((ExposeKey) obj, (b.a<ExposeData>) new b.a(obj2, str, this));
        } else {
            bVar.s(obj, obj2, str);
            bVar.u(obj, str);
        }
    }
}
