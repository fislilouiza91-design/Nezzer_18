package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final r a = new r();

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.bottombar.r$a$a, reason: collision with other inner class name */
        public static final class C0062a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public C0062a(@NotNull String str) {
                kotlin.jvm.internal.i.f(str, "target");
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1031223901") ? (String) iSurgeon.surgeon$dispatch("1031223901", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-829384191")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-829384191", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0062a) && kotlin.jvm.internal.i.a(this.a, ((C0062a) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-949309512") ? ((Integer) iSurgeon.surgeon$dispatch("-949309512", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1170570060") ? (String) iSurgeon.surgeon$dispatch("1170570060", new Object[]{this}) : aa0.z0.b(new StringBuilder("NavRoute(target="), this.a, ')');
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b a = new b();
        }
    }

    public final int a(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044874744")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2044874744", new Object[]{this, aVar})).intValue();
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        return aVar.k() ? 1 : 0;
    }

    @NotNull
    public final a b(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618167104")) {
            return (a) iSurgeon.surgeon$dispatch("1618167104", new Object[]{this, aVar});
        }
        String strB = aVar.b();
        return (strB == null || strB.length() == 0) ? a.b.a : new a.C0062a(strB);
    }

    public final boolean c(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179043912")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1179043912", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "buyNow");
        return aVar.q() && aVar.j();
    }
}
