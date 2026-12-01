package com.aliexpress.adc.utils;

import android.util.Log;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcLog.kt\ncom/aliexpress/adc/utils/AdcLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f15923a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f15924b = Log.isLoggable("AdcLog", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static mr.a f15925c;

    public static final class a implements mr.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // mr.a
        public final void loge(@NotNull String tag, @NotNull String msg) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1850471346")) {
                iSurgeon.surgeon$dispatch("-1850471346", new Object[]{this, tag, msg});
                return;
            }
            kotlin.jvm.internal.i.f(tag, "tag");
            kotlin.jvm.internal.i.f(msg, "msg");
            com.aliexpress.service.utils.l.c(tag, msg, new Object[0]);
        }

        @Override // mr.a
        public final void logi(@NotNull String tag, @NotNull String msg) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-299118646")) {
                iSurgeon.surgeon$dispatch("-299118646", new Object[]{this, tag, msg});
                return;
            }
            kotlin.jvm.internal.i.f(tag, "tag");
            kotlin.jvm.internal.i.f(msg, "msg");
            com.aliexpress.service.utils.l.e(tag, msg, new Object[0]);
        }
    }

    public static final class b implements mr.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // mr.a
        public final void loge(@NotNull String tag, @NotNull String msg) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1312494373")) {
                iSurgeon.surgeon$dispatch("1312494373", new Object[]{this, tag, msg});
                return;
            }
            kotlin.jvm.internal.i.f(tag, "tag");
            kotlin.jvm.internal.i.f(msg, "msg");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tag);
            System.out.println((Object) a0.b(sb2, AVFSCacheConstants.COMMA_SEP, msg));
        }

        @Override // mr.a
        public final void logi(@NotNull String tag, @NotNull String msg) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1431120223")) {
                iSurgeon.surgeon$dispatch("-1431120223", new Object[]{this, tag, msg});
                return;
            }
            kotlin.jvm.internal.i.f(tag, "tag");
            kotlin.jvm.internal.i.f(msg, "msg");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tag);
            System.out.println((Object) a0.b(sb2, AVFSCacheConstants.COMMA_SEP, msg));
        }
    }

    @JvmStatic
    public static final void A(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216681915")) {
            iSurgeon.surgeon$dispatch("-1216681915", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            z(msg);
        }
    }

    @JvmStatic
    public static final void B(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342225587")) {
            iSurgeon.surgeon$dispatch("-342225587", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c(PerformanceApi.NAME, msg);
        }
    }

    @JvmStatic
    public static final void c(@NotNull String str, @NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325602868")) {
            iSurgeon.surgeon$dispatch("325602868", new Object[]{str, msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            aVarA.logi("[adc] ".concat(str), msg);
        }
    }

    @JvmStatic
    public static final void d(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150647457")) {
            iSurgeon.surgeon$dispatch("150647457", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("bridge", msg);
        }
    }

    @JvmStatic
    public static final void e(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925537607")) {
            iSurgeon.surgeon$dispatch("1925537607", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("cdn", msg);
        }
    }

    @JvmStatic
    public static final void f(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655924192")) {
            iSurgeon.surgeon$dispatch("655924192", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("data", msg);
        }
    }

    @JvmStatic
    public static final void h(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042383695")) {
            iSurgeon.surgeon$dispatch("1042383695", new Object[]{msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            aVarA.loge("[adc] ", msg);
        }
    }

    @JvmStatic
    public static final void i(@NotNull String str, @NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109728935")) {
            iSurgeon.surgeon$dispatch("-2109728935", new Object[]{str, msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            aVarA.loge("[adc] ".concat(str), msg);
        }
    }

    @JvmStatic
    public static final void j(@NotNull String str, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746489744")) {
            iSurgeon.surgeon$dispatch("-746489744", new Object[]{str, th2});
            return;
        }
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            String strConcat = "[adc] ".concat(str);
            String string = th2.toString();
            if (string == null) {
                string = "";
            }
            aVarA.loge(strConcat, string);
        }
    }

    @JvmStatic
    public static final void k(@Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067964614")) {
            iSurgeon.surgeon$dispatch("-1067964614", new Object[]{th2});
            return;
        }
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            String string = th2.toString();
            if (string == null) {
                string = "";
            }
            aVarA.loge("[adc] ", string);
        }
    }

    @JvmStatic
    public static final void l(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281382874")) {
            iSurgeon.surgeon$dispatch("-281382874", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("err", "[fatal]:".concat(msg));
        }
    }

    @JvmStatic
    public static final void m(@NotNull String str, @NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558376235")) {
            iSurgeon.surgeon$dispatch("-558376235", new Object[]{str, msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            aVarA.logi("[adc] ".concat(str), msg);
        }
    }

    @JvmStatic
    public static final void n(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652466314")) {
            iSurgeon.surgeon$dispatch("652466314", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c(MonitorContants.IpcTypeLifeCycle, msg);
        }
    }

    @JvmStatic
    public static final void o(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800164613")) {
            iSurgeon.surgeon$dispatch("-800164613", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("manifest", msg);
        }
    }

    @JvmStatic
    public static final void p(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976560869")) {
            iSurgeon.surgeon$dispatch("-976560869", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("preRender", msg);
        }
    }

    @JvmStatic
    public static final void q(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692069816")) {
            iSurgeon.surgeon$dispatch("-692069816", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("reportData", msg);
        }
    }

    @JvmStatic
    public static final void r(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849126788")) {
            iSurgeon.surgeon$dispatch("-1849126788", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c(Constants.SEND_TYPE_RES, msg);
        }
    }

    @JvmStatic
    public static final void s(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884762911")) {
            iSurgeon.surgeon$dispatch("-884762911", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("router", msg);
        }
    }

    @JvmStatic
    public static final void t(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846847419")) {
            iSurgeon.surgeon$dispatch("1846847419", new Object[]{msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        mr.a aVarA = f15923a.a();
        if (aVarA != null) {
            aVarA.loge("[adc] system", msg);
        }
    }

    @JvmStatic
    public static final void v(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139367914")) {
            iSurgeon.surgeon$dispatch("-2139367914", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("ui", msg);
        }
    }

    @JvmStatic
    public static final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085569923")) {
            iSurgeon.surgeon$dispatch("-1085569923", new Object[]{str});
        } else if (j.f15930a.f()) {
            c("upr", String.valueOf(str));
        }
    }

    @JvmStatic
    public static final void x(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747394885")) {
            iSurgeon.surgeon$dispatch("747394885", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("url==process", msg);
        }
    }

    @JvmStatic
    public static final void y(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228144968")) {
            iSurgeon.surgeon$dispatch("-228144968", new Object[]{msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
        }
    }

    @JvmStatic
    public static final void z(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492369014")) {
            iSurgeon.surgeon$dispatch("-1492369014", new Object[]{msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        if (j.f15930a.f()) {
            c("debug", msg);
        }
    }

    @Nullable
    public final mr.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077661044")) {
            return (mr.a) iSurgeon.surgeon$dispatch("-1077661044", new Object[]{this});
        }
        mr.a aVar = f15925c;
        if (aVar != null) {
            return aVar;
        }
        if (f15924b) {
            b bVar = new b();
            f15925c = bVar;
            return bVar;
        }
        a aVar2 = new a();
        f15925c = aVar2;
        return aVar2;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1593312328") ? ((Boolean) iSurgeon.surgeon$dispatch("1593312328", new Object[]{this})).booleanValue() : f15924b;
    }

    public final void g(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961018937")) {
            iSurgeon.surgeon$dispatch("-961018937", new Object[]{this, msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("detect", msg);
        }
    }

    public final void u(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547014848")) {
            iSurgeon.surgeon$dispatch("1547014848", new Object[]{this, msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
            c("thread", msg);
        }
    }
}
