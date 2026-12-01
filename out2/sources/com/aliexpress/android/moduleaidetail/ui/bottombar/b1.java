package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b1 implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b1 a = new b1();

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void a(@NotNull z50.d dVar, @Nullable View view, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267009024")) {
            iSurgeon.surgeon$dispatch("1267009024", new Object[]{this, dVar, view, context});
        } else {
            kotlin.jvm.internal.i.f(context, "ctx");
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void b(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089056801")) {
            iSurgeon.surgeon$dispatch("2089056801", new Object[]{this, fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(fragmentActivity, "ctx");
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237724594")) {
            iSurgeon.surgeon$dispatch("237724594", new Object[]{this});
        }
    }
}
