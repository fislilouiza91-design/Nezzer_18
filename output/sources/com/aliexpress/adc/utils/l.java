package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.DomDetectAlgorithm$detect$1;
import com.taobao.analysis.v3.Constants;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f15931a = new l();

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final StringBuilder f15932a = new StringBuilder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public String f15933b = "SsrStreaming";

        @NotNull
        public final a a(@Nullable Object obj, @NotNull String key) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176142570")) {
                return (a) iSurgeon.surgeon$dispatch("1176142570", new Object[]{this, key, obj});
            }
            kotlin.jvm.internal.i.f(key, "key");
            StringBuilder sb2 = this.f15932a;
            sb2.append(key);
            sb2.append(Constants.Symbol.COLON);
            sb2.append(obj != null ? obj.toString() : null);
            sb2.append(",");
            return this;
        }

        @Nullable
        public a b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1140821505")) {
                return (a) iSurgeon.surgeon$dispatch("-1140821505", new Object[]{this, str});
            }
            this.f15932a.append(android.taobao.windvane.extra.uc.i.b("[", str, "]:"));
            if (l.f15931a.b()) {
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
            this.f15932a.append("\n");
            return this;
        }

        public void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-434916326")) {
                iSurgeon.surgeon$dispatch("-434916326", new Object[]{this});
                return;
            }
            String str = this.f15933b;
            String string = this.f15932a.toString();
            kotlin.jvm.internal.i.e(string, "builder.toString()");
            l.a(str, string);
        }

        @NotNull
        public final void e(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-45367215")) {
            } else {
                this.f15933b = str;
            }
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15934c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f15935d = System.currentTimeMillis();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15936e;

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
            if (this.f15936e) {
                return;
            }
            this.f15936e = true;
            a((System.currentTimeMillis() - this.f15935d) + " ms", "costTime");
            super.d();
        }

        @Nullable
        public final b f(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1838265903")) {
                return (b) iSurgeon.surgeon$dispatch("-1838265903", new Object[]{this, str});
            }
            super.b(str);
            if (l.f15931a.b()) {
                return this;
            }
            return null;
        }

        @NotNull
        public final b g(@NotNull String stage) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-415247946")) {
                return (b) iSurgeon.surgeon$dispatch("-415247946", new Object[]{this, stage});
            }
            kotlin.jvm.internal.i.f(stage, "stage");
            a(a50.a.d(new StringBuilder(), System.currentTimeMillis() - this.f15934c, " ms"), stage);
            this.f15934c = System.currentTimeMillis();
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
            iSurgeon.surgeon$dispatch("1668831507", new Object[]{f15931a, str, str2});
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
        Long startTime = v.a();
        domDetectAlgorithm$detect$1.invoke();
        Long lA = v.a();
        StringBuilder sb2 = new StringBuilder("DomDetectAlgorithm cost: ");
        long jLongValue = lA.longValue();
        kotlin.jvm.internal.i.e(startTime, "startTime");
        sb2.append(jLongValue - startTime.longValue());
        sb2.append(" ms");
        d.A(sb2.toString());
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758925291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("758925291", new Object[]{this})).booleanValue();
        }
        return j.f15930a.f();
    }
}
