package i0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<i0.a> f55498a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55499b = new a();

    public static final class a implements i0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // i0.a
        public final int a(String str, bs.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-722920627")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-722920627", new Object[]{this, str, null, aVar})).intValue();
            }
            return 0;
        }

        @Override // i0.a
        public final int b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041555602")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2041555602", new Object[]{this, str, null})).intValue();
            }
            return 0;
        }
    }

    public static int a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403068287")) {
            return ((Integer) iSurgeon.surgeon$dispatch("403068287", new Object[]{str, null})).intValue();
        }
        i0.a aVar = f55498a.get();
        if (aVar == null) {
            aVar = f55499b;
        }
        return aVar.b(str);
    }

    public static int b(String str, bs.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432732922")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1432732922", new Object[]{str, null, aVar})).intValue();
        }
        i0.a aVar2 = f55498a.get();
        if (aVar2 == null) {
            aVar2 = f55499b;
        }
        return aVar2.a(str, aVar);
    }
}
