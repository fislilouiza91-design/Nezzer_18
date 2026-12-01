package es;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends cs.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseSystemWebview f;

    @NotNull
    public final k0.g g = new k0.g();
    public boolean h;

    public i(@NotNull BaseSystemWebview baseSystemWebview) {
        this.f = baseSystemWebview;
    }

    @NotNull
    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064736037")) {
            return (Context) iSurgeon.surgeon$dispatch("-1064736037", new Object[]{this});
        }
        Context context = this.f.getContext();
        if (!(context instanceof MutableContextWrapper)) {
            kotlin.jvm.internal.i.e(context, "context");
            return context;
        }
        Context baseContext = ((MutableContextWrapper) context).getBaseContext();
        kotlin.jvm.internal.i.e(baseContext, "context.baseContext");
        return baseContext;
    }

    @Override // as.i
    public final int getCoreScrollY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1535144532") ? ((Integer) iSurgeon.surgeon$dispatch("1535144532", new Object[]{this})).intValue() : this.f.getScrollY();
    }

    @Override // as.i
    @NotNull
    public final View getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1281449225") ? (View) iSurgeon.surgeon$dispatch("-1281449225", new Object[]{this}) : this.f;
    }

    @Override // as.i
    @NotNull
    public final k0.g getWvPerformance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-545922940") ? (k0.g) iSurgeon.surgeon$dispatch("-545922940", new Object[]{this}) : this.g;
    }

    @Override // as.i
    public final boolean isDestroied() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "659577431") ? ((Boolean) iSurgeon.surgeon$dispatch("659577431", new Object[]{this})).booleanValue() : this.h;
    }

    @Override // as.i
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151427831")) {
            iSurgeon.surgeon$dispatch("151427831", new Object[]{this});
        } else {
            this.h = true;
        }
    }

    @Override // as.i
    public final void setWebChromeClient(@Nullable as.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475276918")) {
            iSurgeon.surgeon$dispatch("1475276918", new Object[]{this, dVar});
        } else {
            if (dVar == null) {
                return;
            }
            BaseSystemWebview baseSystemWebview = this.f;
            if (g0.b(baseSystemWebview)) {
                baseSystemWebview.setWebChromeClient(new g(dVar, baseSystemWebview));
            }
        }
    }

    @Override // as.i
    public final void setWebViewClient(@Nullable as.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545592352")) {
            iSurgeon.surgeon$dispatch("-545592352", new Object[]{this, hVar});
        } else {
            if (hVar == null) {
                return;
            }
            BaseSystemWebview baseSystemWebview = this.f;
            if (g0.b(baseSystemWebview)) {
                baseSystemWebview.setWebViewClient(new h(b(), hVar, baseSystemWebview));
            }
        }
    }
}
