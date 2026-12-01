package wd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.f;
import kotlin.l;
import kotlin.text.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> implements f.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ni0.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public b(ni0.a aVar, String str, int i) {
        this.a = aVar;
        this.b = str;
        this.c = i;
    }

    public final Object run(f.b bVar) {
        String str;
        a.C0226a c0226aC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392291473")) {
            iSurgeon.surgeon$dispatch("-1392291473", new Object[]{this, bVar});
        } else {
            ni0.a aVar = this.a;
            if (t.t(this.b, "//", false)) {
                str = "https:" + this.b;
            } else if (t.t(this.b, "://", false)) {
                str = "https" + this.b;
            } else {
                str = this.b;
            }
            synchronized (this.a.a()) {
                c0226aC = this.a.c(this.c);
            }
            aVar.e(str, c0226aC);
        }
        return l.a;
    }
}
