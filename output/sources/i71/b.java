package i71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55844a;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f55845a;

        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-629038722") ? (b) iSurgeon.surgeon$dispatch("-629038722", new Object[]{this}) : new b(this);
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-716431337")) {
            } else {
                this.f55845a = str;
            }
        }
    }

    public b(a aVar) {
        this.f55844a = aVar.f55845a;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1811855930") ? (String) iSurgeon.surgeon$dispatch("1811855930", new Object[]{this}) : this.f55844a;
    }
}
