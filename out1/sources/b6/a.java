package b6;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f4472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f4475d;

    public a(b bVar, Object obj, Object obj2, String str) {
        this.f4475d = bVar;
        this.f4472a = obj;
        this.f4473b = obj2;
        this.f4474c = str;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756103000")) {
            iSurgeon.surgeon$dispatch("-756103000", new Object[]{this});
            return;
        }
        b bVar = this.f4475d;
        HashMap map = bVar.f4477b;
        Object obj = this.f4472a;
        map.remove(obj);
        Object obj2 = this.f4473b;
        String str = this.f4474c;
        if (bVar.r(obj, obj2, str)) {
            return;
        }
        if (!bVar.t(str, obj, obj2, b.j(bVar))) {
            bVar.f4478c.put((ExposeKey) obj, (b.a<ExposeData>) new b.a(obj2, str, this));
        } else {
            bVar.s(obj, obj2, str);
            bVar.u(obj, str);
        }
    }
}
