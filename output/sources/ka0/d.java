package ka0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends ha0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f57629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f57630b;

        public a(String str) {
            this.f57629a = str;
        }

        public final void a(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1053535165")) {
                return;
            }
            if (this.f57630b == null) {
                this.f57630b = new HashMap(5);
            }
            this.f57630b.put(str, str2);
        }

        public final void b(Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1389643229")) {
                return;
            }
            if (this.f57630b == null) {
                this.f57630b = new HashMap(5);
            }
            this.f57630b.putAll(map);
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1697733758")) {
            }
        }
    }

    public d(a aVar) {
        super(aVar.f57629a);
        this.f54495f = aVar.f57630b;
    }

    @Override // ha0.b
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1972640348") ? (Map) iSurgeon.surgeon$dispatch("1972640348", new Object[]{this}) : this.f54495f;
    }

    @Override // ha0.b
    public final boolean h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1268055209") ? ((Boolean) iSurgeon.surgeon$dispatch("-1268055209", new Object[]{this, str})).booleanValue() : "0".equals(str);
    }
}
