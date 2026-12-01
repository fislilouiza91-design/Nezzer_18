package com.aliexpress.android.moduleaidetail.ui.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import com.aliexpress.module.coinsdk.service.account.CoinEntryHandle;
import com.aliexpress.module.coinsdk.service.account.CoinEntryParams;
import com.aliexpress.module.coinsdk.service.account.CoinEntryViewType;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @Nullable
    public CoinEntryHandle b;

    public a(boolean z) {
        this.a = z;
    }

    public final void a(@Nullable Context context, @NotNull ToolbarState toolbarState) {
        CoinEntryHandle coinEntryHandle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771627630")) {
            iSurgeon.surgeon$dispatch("-771627630", new Object[]{this, context, toolbarState});
            return;
        }
        i.f(toolbarState, "state");
        if (this.a || (coinEntryHandle = this.b) == null || context == null) {
            return;
        }
        try {
            coinEntryHandle.updateBackgroundColor(d(context, toolbarState));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@NotNull FragmentActivity fragmentActivity, @NotNull ViewGroup viewGroup, @NotNull Lifecycle lifecycle, @NotNull ToolbarState toolbarState) {
        Object obj;
        View view;
        CoinEntryHandle coinEntryHandleCreateCoinEntry;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077927508")) {
            iSurgeon.surgeon$dispatch("2077927508", new Object[]{this, fragmentActivity, viewGroup, lifecycle, toolbarState});
            return;
        }
        i.f(fragmentActivity, "activity");
        if (this.b != null) {
            return;
        }
        try {
            ICoinAccountService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
            if (serviceInstance != null) {
                Context context = viewGroup.getContext();
                i.e(context, "container.context");
                coinEntryHandleCreateCoinEntry = serviceInstance.createCoinEntry(fragmentActivity, c(context, toolbarState), lifecycle);
            } else {
                coinEntryHandleCreateCoinEntry = null;
            }
            obj = Result.constructor-impl(coinEntryHandleCreateCoinEntry);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        CoinEntryHandle coinEntryHandle = (CoinEntryHandle) obj;
        if (coinEntryHandle == null || (view = coinEntryHandle.getView()) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view, new FrameLayout.LayoutParams(-2, -2, 17));
        viewGroup.setVisibility(0);
        this.b = coinEntryHandle;
        a(viewGroup.getContext(), toolbarState);
    }

    public final CoinEntryParams c(Context context, ToolbarState toolbarState) {
        int dimension;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525547498")) {
            return (CoinEntryParams) iSurgeon.surgeon$dispatch("1525547498", new Object[]{this, context, toolbarState});
        }
        boolean z = this.a;
        Integer numValueOf = z ? null : Integer.valueOf(d(context, toolbarState));
        CoinEntryViewType coinEntryViewType = CoinEntryViewType.ICON_ROLLING_NUMBER;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "517250851")) {
            dimension = ((Integer) iSurgeon2.surgeon$dispatch("517250851", new Object[]{this, context})).intValue();
        } else {
            int i = z ? 2131165367 : 2131165370;
            Resources resources = context.getResources();
            dimension = (int) (resources.getDimension(i) / resources.getDisplayMetrics().density);
        }
        return new CoinEntryParams("PDP", coinEntryViewType, numValueOf, Integer.valueOf(dimension));
    }

    public final int d(Context context, ToolbarState toolbarState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206608205")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1206608205", new Object[]{this, context, toolbarState})).intValue();
        }
        return ContextCompat.b(context, toolbarState == ToolbarState.NORMAL ? 2131099876 : 2131099875);
    }
}
