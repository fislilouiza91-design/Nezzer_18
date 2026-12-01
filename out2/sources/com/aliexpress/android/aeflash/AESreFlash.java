package com.aliexpress.android.aeflash;

import android.app.Application;
import com.alibaba.android.patronus.Patrons;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.ability.switcher.c;
import com.aliexpress.android.aeflash.config.AESreRuntimeConfigs;
import com.aliexpress.android.aeflash.error.ErrorLevel;
import com.aliexpress.android.aeflash.error.SreErrorType;
import com.aliexpress.module.launcher.BaseInitApplication;
import dh0.p;
import iv.d;
import iv.e;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AESreFlash {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final Object g = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<AESreFlash>() { // from class: com.aliexpress.android.aeflash.AESreFlash$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AESreFlash m147invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1988523428") ? (AESreFlash) iSurgeon.surgeon$dispatch("-1988523428", new Object[]{this}) : new AESreFlash();
        }
    });

    @Nullable
    public Application a;
    public boolean d;

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);
    public boolean c = true;

    @NotNull
    public final HashMap<SreErrorType, e> e = new HashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final AESreFlash a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1122598702") ? (AESreFlash) iSurgeon.surgeon$dispatch("-1122598702", new Object[]{this}) : (AESreFlash) AESreFlash.g.getValue();
        }

        @JvmStatic
        public final void b(@NotNull BaseInitApplication baseInitApplication) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1038173944")) {
                iSurgeon.surgeon$dispatch("-1038173944", new Object[]{this, baseInitApplication});
                return;
            }
            i.f(baseInitApplication, "application");
            try {
                Patrons.PatronsConfig patronsConfig = new Patrons.PatronsConfig();
                patronsConfig.recordInitResult = false;
                final int iInit = Patrons.init(baseInitApplication, patronsConfig);
                com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.AESreFlash$Companion$initPatrons$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m146invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m146invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1277254203")) {
                            iSurgeon2.surgeon$dispatch("1277254203", new Object[]{this});
                        } else {
                            com.aliexpress.android.aeflash.utils.e.a.e(i.l(Integer.valueOf(iInit), "init Patrons ret:"));
                        }
                    }
                });
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public BaseInitApplication a;

        @NotNull
        public final b a(@NotNull BaseInitApplication baseInitApplication) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1346195700")) {
                return (b) iSurgeon.surgeon$dispatch("1346195700", new Object[]{this, baseInitApplication});
            }
            i.f(baseInitApplication, "app");
            this.a = baseInitApplication;
            return this;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "303859055") ? (b) iSurgeon.surgeon$dispatch("303859055", new Object[]{this, Boolean.FALSE}) : this;
        }

        @Nullable
        public final Application c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-910463993") ? (Application) iSurgeon.surgeon$dispatch("-910463993", new Object[]{this}) : this.a;
        }

        @Nullable
        public final jv.a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "126176215")) {
                return (jv.a) iSurgeon.surgeon$dispatch("126176215", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final jv.a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1224107559")) {
                return (jv.a) iSurgeon.surgeon$dispatch("1224107559", new Object[]{this});
            }
            return null;
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1366625782")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1366625782", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Nullable
        public final jv.a g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1049526923")) {
                return (jv.a) iSurgeon.surgeon$dispatch("1049526923", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final jv.a h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1461886704")) {
                return (jv.a) iSurgeon.surgeon$dispatch("1461886704", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final jv.a i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1174336503")) {
                return (jv.a) iSurgeon.surgeon$dispatch("-1174336503", new Object[]{this});
            }
            return null;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012453828")) {
            iSurgeon.surgeon$dispatch("-1012453828", new Object[]{this});
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055924936")) {
            iSurgeon.surgeon$dispatch("-2055924936", new Object[]{this});
        }
    }

    public final void c(@NotNull cv.b bVar) {
        e eVar;
        ErrorLevel errorLevel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854089060")) {
            iSurgeon.surgeon$dispatch("1854089060", new Object[]{this, bVar});
            return;
        }
        if (this.b.get() && this.c && (eVar = this.e.get(bVar.d())) != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-547605320")) {
                errorLevel = (ErrorLevel) iSurgeon2.surgeon$dispatch("-547605320", new Object[]{this, bVar});
            } else if (bVar.b() > 3) {
                errorLevel = ErrorLevel.P1;
            } else if (bVar.b() == 3) {
                errorLevel = ErrorLevel.P2;
            } else if (bVar.b() == 2) {
                errorLevel = ErrorLevel.P3;
            } else {
                errorLevel = bVar.b() == 1 ? ErrorLevel.P4 : ErrorLevel.P4;
            }
            eVar.a(bVar, errorLevel);
        }
    }

    @Nullable
    public final Application d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1681041093") ? (Application) iSurgeon.surgeon$dispatch("-1681041093", new Object[]{this}) : this.a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808129578") ? ((Boolean) iSurgeon.surgeon$dispatch("808129578", new Object[]{this})).booleanValue() : this.d;
    }

    public final void f(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978370409")) {
            iSurgeon.surgeon$dispatch("-1978370409", new Object[]{this, bVar});
            return;
        }
        i.f(bVar, "initConfig");
        boolean z = bVar.f() || c.a.b();
        this.d = z;
        com.aliexpress.android.aeflash.utils.e eVar = com.aliexpress.android.aeflash.utils.e.a;
        eVar.g(z);
        if (this.d) {
            eVar.b("AESreFlash", "sreFlash debugMode is on");
        }
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.AESreFlash$init$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m148invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m148invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1837342185")) {
                    iSurgeon2.surgeon$dispatch("1837342185", new Object[]{this});
                } else {
                    com.aliexpress.android.aeflash.utils.e.a.a("AESreFlash", i.l(this.this$0.b, "init is Running and  hasInit is "));
                }
            }
        });
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.a = bVar.c();
        AESreRuntimeConfigs.a.b();
        boolean z2 = Boolean.parseBoolean(com.aliexpress.android.aeflash.ability.switcher.a.a.a("enableSREFlash", "true"));
        this.c = z2;
        if (z2 && c.a.d()) {
            this.c = false;
        }
        eVar.a("AESreFlash", i.l(Boolean.valueOf(this.c), "sreSwitcher is "));
        if (this.c) {
            Application application = this.a;
            if (application != null && !p.i()) {
                com.aliexpress.android.aeflash.monitor.a.a.a(application);
            }
            iv.c cVar = iv.c.a;
            cVar.b().add(zu.c.a);
            jv.a aVarD = bVar.d();
            if (aVarD == null) {
                aVarD = new iv.a();
            }
            e eVar2 = new e(aVarD);
            e eVarB = eVar2.b(iv.f.a);
            iv.g gVar = iv.g.a;
            eVarB.b(gVar).b(cVar);
            HashMap<SreErrorType, e> map = this.e;
            map.put(SreErrorType.CRASH, eVar2);
            l lVar = l.a;
            jv.a aVarI = bVar.i();
            if (aVarI == null) {
                aVarI = new iv.b();
            }
            e eVar3 = new e(aVarI);
            eVar3.b(gVar);
            map.put(SreErrorType.UI_ERROR, eVar3);
            jv.a aVarH = bVar.h();
            if (aVarH == null) {
                aVarH = new d();
            }
            e eVar4 = new e(aVarH);
            eVar4.b(gVar);
            map.put(SreErrorType.NETWORK_ERROR, eVar4);
            jv.a aVarG = bVar.g();
            if (aVarG == null) {
                aVarG = new d();
            }
            e eVar5 = new e(aVarG);
            eVar5.b(cVar).b(gVar);
            map.put(SreErrorType.IMAGE_ERROR, eVar5);
            jv.a aVarE = bVar.e();
            if (aVarE == null) {
                aVarE = new d();
            }
            e eVar6 = new e(aVarE);
            eVar6.b(gVar);
            map.put(SreErrorType.CUSTOM_ERROR, eVar6);
        }
    }
}
