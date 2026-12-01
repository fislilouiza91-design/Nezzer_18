package a11;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0001a f29a = new C0001a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f30b = {"mtop.ae.ld.querydetail.ultron", "mtop.ae.ld.querydetail.ultron", "1.0", "POST"};

    /* JADX INFO: renamed from: a11.a$a, reason: collision with other inner class name */
    public static final class C0001a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String[] a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-734927473") ? (String[]) iSurgeon.surgeon$dispatch("-734927473", new Object[]{this}) : a.f30b;
        }
    }
}
