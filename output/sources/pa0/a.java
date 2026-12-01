package pa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0847a f65570a = new C0847a();

    /* JADX INFO: renamed from: pa0.a$a, reason: collision with other inner class name */
    public static final class C0847a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-990642676")) {
                iSurgeon.surgeon$dispatch("-990642676", new Object[]{this, str});
            }
        }
    }
}
