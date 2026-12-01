package d41;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0485a f50818c = new C0485a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f50820b = "";

    /* JADX INFO: renamed from: d41.a$a, reason: collision with other inner class name */
    public static final class C0485a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a(@NotNull String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-852633205")) {
                return (a) iSurgeon.surgeon$dispatch("-852633205", new Object[]{this, message});
            }
            kotlin.jvm.internal.i.f(message, "message");
            a aVar = new a();
            aVar.f(3);
            aVar.d(message);
            return aVar;
        }

        @NotNull
        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1702871629")) {
                return (a) iSurgeon.surgeon$dispatch("1702871629", new Object[]{this});
            }
            a aVar = new a();
            aVar.f(1);
            return aVar;
        }

        @NotNull
        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "870914043")) {
                return (a) iSurgeon.surgeon$dispatch("870914043", new Object[]{this});
            }
            a aVar = new a();
            aVar.f(2);
            return aVar;
        }
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833834694") ? (String) iSurgeon.surgeon$dispatch("-833834694", new Object[]{this}) : this.f50820b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2061728435") ? ((Integer) iSurgeon.surgeon$dispatch("2061728435", new Object[]{this})).intValue() : this.f50819a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385719120")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1385719120", new Object[]{this})).booleanValue();
        }
        return this.f50819a == 3;
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307731902")) {
            iSurgeon.surgeon$dispatch("307731902", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
        }
    }

    public final void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044276612")) {
            iSurgeon.surgeon$dispatch("-2044276612", new Object[]{this, str});
        } else {
            this.f50820b = str;
        }
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038094519")) {
            iSurgeon.surgeon$dispatch("1038094519", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f50819a = i12;
        }
    }
}
