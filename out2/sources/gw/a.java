package gw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a = C0124a.a;

    /* JADX INFO: renamed from: gw.a$a, reason: collision with other inner class name */
    public static final class C0124a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final C0124a a = new C0124a();

        @Override // gw.a.b
        public final void a(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "217589821")) {
                iSurgeon.surgeon$dispatch("217589821", new Object[]{this, str, map});
            }
        }
    }

    public interface b {
        void a(@NotNull String str, @NotNull Map<String, ? extends Object> map);
    }

    @JvmOverloads
    public final void a(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027184013")) {
            iSurgeon.surgeon$dispatch("1027184013", new Object[]{this, str, map});
        } else {
            this.a.a(str, map);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111171166")) {
            iSurgeon.surgeon$dispatch("111171166", new Object[]{this, "Page_Home"});
        } else {
            a("searchbar_initStart", h0.b(new Pair("pageName", "Page_Home")));
        }
    }
}
