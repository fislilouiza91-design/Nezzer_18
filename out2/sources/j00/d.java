package j00;

import android.view.View;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final SearchResultFragment b;

    @Nullable
    public final x0 c;

    @NotNull
    public final SearchEventBus d;

    public d(@NotNull View view, @NotNull SearchResultFragment searchResultFragment, @Nullable x0 x0Var, @NotNull SearchEventBus searchEventBus) {
        i.f(searchEventBus, "eventBus");
        this.a = view;
        this.b = searchResultFragment;
        this.c = x0Var;
        this.d = searchEventBus;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046271033") ? (x0) iSurgeon.surgeon$dispatch("-2046271033", new Object[]{this}) : this.c;
    }

    @NotNull
    public final SearchEventBus b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1678826687") ? (SearchEventBus) iSurgeon.surgeon$dispatch("1678826687", new Object[]{this}) : this.d;
    }

    @NotNull
    public final AEBasicFragment c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-892543668") ? (AEBasicFragment) iSurgeon.surgeon$dispatch("-892543668", new Object[]{this}) : this.b;
    }

    @NotNull
    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709052286") ? (View) iSurgeon.surgeon$dispatch("-1709052286", new Object[]{this}) : this.a;
    }
}
