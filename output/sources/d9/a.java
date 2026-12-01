package d9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0489a f51100a = new C0489a();

    /* JADX INFO: renamed from: d9.a$a, reason: collision with other inner class name */
    public static final class C0489a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-88714844") ? (String) iSurgeon.surgeon$dispatch("-88714844", new Object[]{this}) : "forbidden";
        }
    }
}
