package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f63883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Boolean f63884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f63885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f63886d = new ArrayList();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f63887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public TimeTracer.TimeRecord f63888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f63889c;

        public a(@NotNull String stage) {
            kotlin.jvm.internal.i.f(stage, "stage");
            this.f63887a = stage;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2136913063") ? (String) iSurgeon.surgeon$dispatch("-2136913063", new Object[]{this}) : this.f63889c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-550206170") ? (String) iSurgeon.surgeon$dispatch("-550206170", new Object[]{this}) : this.f63887a;
        }

        @Nullable
        public final TimeTracer.TimeRecord c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2034012496") ? (TimeTracer.TimeRecord) iSurgeon.surgeon$dispatch("-2034012496", new Object[]{this}) : this.f63888b;
        }

        public final void d(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702123355")) {
                iSurgeon.surgeon$dispatch("-1702123355", new Object[]{this, str});
            } else {
                this.f63889c = str;
            }
        }

        public final void e(@Nullable TimeTracer.TimeRecord timeRecord) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "795587960")) {
                iSurgeon.surgeon$dispatch("795587960", new Object[]{this, timeRecord});
            } else {
                this.f63888b = timeRecord;
            }
        }
    }

    public p(@NotNull String str) {
        this.f63883a = str;
    }

    @NotNull
    public final List<a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-980672886") ? (List) iSurgeon.surgeon$dispatch("-980672886", new Object[]{this}) : this.f63886d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "221029476") ? (String) iSurgeon.surgeon$dispatch("221029476", new Object[]{this}) : this.f63883a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-354018055") ? (String) iSurgeon.surgeon$dispatch("-354018055", new Object[]{this}) : this.f63885c;
    }

    @Nullable
    public final Boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264389339")) {
            return (Boolean) iSurgeon.surgeon$dispatch("264389339", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final Boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1336120928") ? (Boolean) iSurgeon.surgeon$dispatch("1336120928", new Object[]{this}) : this.f63884b;
    }

    public final void f(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673345780")) {
            iSurgeon.surgeon$dispatch("-1673345780", new Object[]{this, l12});
        }
    }

    public final void g(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269187138")) {
            iSurgeon.surgeon$dispatch("-1269187138", new Object[]{this, bool});
        } else {
            this.f63884b = bool;
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617585413")) {
            iSurgeon.surgeon$dispatch("1617585413", new Object[]{this, str});
        } else {
            this.f63885c = str;
        }
    }
}
