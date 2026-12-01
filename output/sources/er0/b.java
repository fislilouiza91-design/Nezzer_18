package er0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pojo.RealtimeImageParams;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f52383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52384b;

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f52385c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String nodeType, @Nullable String str) {
            super(nodeType, false);
            i.f(nodeType, "nodeType");
            this.f52385c = str;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-192319629") ? (String) iSurgeon.surgeon$dispatch("-192319629", new Object[]{this}) : this.f52385c;
        }
    }

    /* JADX INFO: renamed from: er0.b$b, reason: collision with other inner class name */
    public static final class C0519b extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final RealtimeImageParams f52386c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0519b(@NotNull String nodeType, @Nullable RealtimeImageParams realtimeImageParams) {
            super(nodeType, true);
            i.f(nodeType, "nodeType");
            this.f52386c = realtimeImageParams;
        }

        @Nullable
        public final Object c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "74075466") ? iSurgeon.surgeon$dispatch("74075466", new Object[]{this}) : this.f52386c;
        }
    }

    public b(String str, boolean z12) {
        this.f52383a = str;
        this.f52384b = z12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1686565075") ? (String) iSurgeon.surgeon$dispatch("1686565075", new Object[]{this}) : this.f52383a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843433706") ? ((Boolean) iSurgeon.surgeon$dispatch("843433706", new Object[]{this})).booleanValue() : this.f52384b;
    }
}
