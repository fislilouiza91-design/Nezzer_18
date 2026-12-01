package i71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;

        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-629038722") ? (b) iSurgeon.surgeon$dispatch("-629038722", new Object[]{this}) : new b(this);
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-716431337")) {
            } else {
                this.a = str;
            }
        }
    }

    public b(a aVar) {
        this.a = aVar.a;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1811855930") ? (String) iSurgeon.surgeon$dispatch("1811855930", new Object[]{this}) : this.a;
    }
}
