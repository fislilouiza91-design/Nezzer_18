package ff0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0535a f52773a = new C0535a();

    /* JADX INFO: renamed from: ff0.a$a, reason: collision with other inner class name */
    public static final class C0535a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69222384")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-69222384", new Object[]{this})).booleanValue();
            }
            return t.f39303b;
        }
    }
}
