package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.DomDetectAlgorithm$detect$1;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final StringBuilder a = new StringBuilder();

        @NotNull
        public String b = "SsrStreaming";

        @NotNull
        public final a a(@Nullable Object obj, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176142570")) {
                return (a) iSurgeon.surgeon$dispatch("1176142570", new Object[]{this, str, obj});
            }
            kotlin.jvm.internal.i.f(str, "key");
            StringBuilder sb = this.a;
            sb.append(str);
            sb.append(":");
            sb.append(obj != null ? obj.toString() : null);
            sb.append(",");
            return this;
        }

        @Nullable
        public a b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1140821505")) {
                return (a) iSurgeon.surgeon$dispatch("-1140821505", new Object[]{this, str});
            }
            this.a.append(android.taobao.windvane.extra.uc.i.b("[", str, "]:"));
            if (l.a.b()) {
                return this;
            }
            return null;
        }

        @NotNull
        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-461581482")) {
                return (a) iSurgeon.surgeon$dispatch("-461581482", new Object[]{this});
            }
            this.a.append("\n");
            return this;
        }

        public void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-434916326")) {
                iSurgeon.surgeon$dispatch("-434916326", new Object[]{this});
                return;
            }
            String str = this.b;
            String string = this.a.toString();
            kotlin.jvm.internal.i.e(string, "builder.toString()");
            l.a(str, string);
        }

        @NotNull
        public final void e(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-45367215")) {
            } else {
                this.b = str;
            }
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long c = System.currentTimeMillis();
        public final long d = System.currentTimeMillis();
        public boolean e;

        @Override // com.aliexpress.adc.utils.l.a
        public final /* bridge */ /* synthetic */ a b(String str) {
            throw null;
        }

        @Override // com.aliexpress.adc.utils.l.a
        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1774873423")) {
                iSurgeon.surgeon$dispatch("-1774873423", new Object[]{this});
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            a((System.currentTimeMillis() - this.d) + " ms", "costTime");
            super.d();
        }

        @Nullable
        public final b f(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1838265903")) {
                return (b) iSurgeon.surgeon$dispatch("-1838265903", new Object[]{this, str});
            }
            super.b(str);
            if (l.a.b()) {
                return this;
            }
            return null;
        }

        @NotNull
        public final b g(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-415247946")) {
                return (b) iSurgeon.surgeon$dispatch("-415247946", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "stage");
            a(a50.a.d(new StringBuilder(), System.currentTimeMillis() - this.c, " ms"), str);
            this.c = System.currentTimeMillis();
            return this;
        }

        @NotNull
        public final b h(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-275763343")) {
                return (b) iSurgeon.surgeon$dispatch("-275763343", new Object[]{this, str});
            }
            e(str);
            return this;
        }
    }

    public static final void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668831507")) {
            iSurgeon.surgeon$dispatch("1668831507", new Object[]{a, str, str2});
        } else {
            d.m(str, str2);
        }
    }

    @JvmStatic
    public static final void c(@NotNull DomDetectAlgorithm$detect$1 domDetectAlgorithm$detect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722598902")) {
            iSurgeon.surgeon$dispatch("722598902", new Object[]{"DomDetectAlgorithm", domDetectAlgorithm$detect$1});
            return;
        }
        Long lA = v.a();
        domDetectAlgorithm$detect$1.invoke();
        Long lA2 = v.a();
        StringBuilder sb = new StringBuilder("DomDetectAlgorithm cost: ");
        long jLongValue = lA2.longValue();
        kotlin.jvm.internal.i.e(lA, "startTime");
        sb.append(jLongValue - lA.longValue());
        sb.append(" ms");
        d.A(sb.toString());
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758925291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("758925291", new Object[]{this})).booleanValue();
        }
        return j.a.f();
    }
}
