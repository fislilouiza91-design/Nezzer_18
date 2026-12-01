package com.alibaba.aliexpresshd.home.splash;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h0 implements d61.b<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f8384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f8385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f8386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SplashScreen.Screen f8388e;

    public h0(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var, MainActivity mainActivity, SplashScreen.Screen screen) {
        this.f8384a = longRef;
        this.f8385b = longRef2;
        this.f8386c = a0Var;
        this.f8387d = mainActivity;
        this.f8388e = screen;
    }

    public static void c(long j10, a0 a0Var, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481288914")) {
            iSurgeon.surgeon$dispatch("-481288914", new Object[]{Long.valueOf(j10), a0Var, mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "loadScreenSingleImage end, showScreen, handler.post cost: " + (SystemClock.elapsedRealtime() - j10) + "ms", new Object[0]);
        a0Var.a0(mainActivity);
    }

    public final void a(@NotNull d61.a<Bitmap> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313205216")) {
            iSurgeon.surgeon$dispatch("313205216", new Object[]{this, aVar});
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(@NotNull d61.a<Bitmap> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319733355")) {
            iSurgeon.surgeon$dispatch("-319733355", new Object[]{this, aVar});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreenSingleImage end, step12Cost: " + this.f8385b.element + "ms, step23Cost: " + (SystemClock.elapsedRealtime() - this.f8384a.element) + "ms", new Object[0]);
        Bitmap bitmap = (Bitmap) aVar.get();
        if (!gg.a.b().h()) {
            this.f8386c.Y(this.f8387d, this.f8388e, bitmap);
            return;
        }
        this.f8386c.B = bitmap;
        if (this.f8386c.f8352z) {
            return;
        }
        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "loadScreenSingleImage end, showScreenWithBitmap false", new Object[0]);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final a0 a0Var = this.f8386c;
        Handler handler = a0Var.f8328b;
        final MainActivity mainActivity = this.f8387d;
        handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.splash.g0
            @Override // java.lang.Runnable
            public final void run() {
                h0.c(jElapsedRealtime, a0Var, mainActivity);
            }
        });
    }
}
