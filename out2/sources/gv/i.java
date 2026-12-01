package gv;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public final androidx.credentials.playservices.a a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final k b;
    public boolean c;
    public final float d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @UiThread
        @NotNull
        public final i a(@NotNull Window window, @NotNull androidx.credentials.playservices.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-690210521") ? (i) iSurgeon.surgeon$dispatch("-690210521", new Object[]{this, window, aVar}) : new i(window, aVar);
        }
    }

    public i(Window window, androidx.credentials.playservices.a aVar) {
        this.a = aVar;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            throw new IllegalStateException("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
        }
        a0.f.a(viewPeekDecorView);
        int i = Build.VERSION.SDK_INT;
        k xVar = i >= 31 ? new x(this, viewPeekDecorView, window) : i >= 26 ? new w(this, viewPeekDecorView, window) : i >= 24 ? new u(this, viewPeekDecorView, window) : new k(this, viewPeekDecorView);
        this.b = xVar;
        xVar.h(true);
        this.c = true;
        this.d = 2.0f;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-135244393") ? ((Float) iSurgeon.surgeon$dispatch("-135244393", new Object[]{this})).floatValue() : this.d;
    }

    public final void b(@NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126997930")) {
            iSurgeon.surgeon$dispatch("126997930", new Object[]{this, fVar});
        } else {
            kotlin.jvm.internal.i.f(fVar, "volatileFrameData");
            com.aliexpress.android.aeflash.health.rendering.b.a((com.aliexpress.android.aeflash.health.rendering.b) this.a.b, fVar);
        }
    }

    @UiThread
    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844512500")) {
            iSurgeon.surgeon$dispatch("844512500", new Object[]{this, Boolean.valueOf(z)});
        } else if (z != this.c) {
            this.b.h(z);
            this.c = z;
        }
    }
}
