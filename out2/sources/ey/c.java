package ey;

import android.view.View;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.page.CategoryFragment;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final CategoryFragment b;

    @Nullable
    public final x0 c;

    @NotNull
    public final SearchEventBus d;

    public c(@NotNull View view, @NotNull CategoryFragment categoryFragment, @Nullable x0 x0Var, @NotNull SearchEventBus searchEventBus) {
        i.f(searchEventBus, "eventBus");
        this.a = view;
        this.b = categoryFragment;
        this.c = x0Var;
        this.d = searchEventBus;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-614365595") ? (x0) iSurgeon.surgeon$dispatch("-614365595", new Object[]{this}) : this.c;
    }

    @NotNull
    public final SearchEventBus b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "471075297") ? (SearchEventBus) iSurgeon.surgeon$dispatch("471075297", new Object[]{this}) : this.d;
    }

    @NotNull
    public final AEBasicFragment c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2098908654") ? (AEBasicFragment) iSurgeon.surgeon$dispatch("2098908654", new Object[]{this}) : this.b;
    }

    @NotNull
    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-411449820") ? (View) iSurgeon.surgeon$dispatch("-411449820", new Object[]{this}) : this.a;
    }
}
