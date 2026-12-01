package com.aliexpress.android.aesearch.recommend.module.fallback;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.android.aesearch.recommend.page.b;
import com.aliexpress.framework.base.AEBasicFragment;
import dt.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import qy.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/fallback/FallbackPagerFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lqy/c;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FallbackPagerFloorHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int g = 0;

    @NotNull
    public final FrameLayout a;

    @NotNull
    public final AEBasicFragment b;

    @NotNull
    public final x0 c;

    @NotNull
    public final b d;
    public final int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackPagerFloorHolder(@NotNull FrameLayout frameLayout, @NotNull AEBasicFragment aEBasicFragment, @NotNull x0 x0Var) {
        super(frameLayout);
        i.f(aEBasicFragment, "hostFragment");
        i.f(x0Var, "aheEngineRouter");
        this.a = frameLayout;
        this.b = aEBasicFragment;
        this.c = x0Var;
        this.d = (b) new z0(aEBasicFragment).a(b.class);
        int iGenerateViewId = View.generateViewId();
        this.e = iGenerateViewId;
        frameLayout.setId(iGenerateViewId);
    }

    public final void S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289844724")) {
            iSurgeon.surgeon$dispatch("1289844724", new Object[]{this});
            return;
        }
        if (this.f) {
            return;
        }
        FragmentManager childFragmentManager = this.b.getChildFragmentManager();
        i.e(childFragmentManager, "hostFragment.childFragmentManager");
        if (childFragmentManager.M()) {
            return;
        }
        if (childFragmentManager.B("fallbackPagerFragment") != null) {
            this.f = true;
            return;
        }
        RcmdTabPageFragment rcmdTabPageFragmentA = RcmdTabPageFragment.l.a();
        rcmdTabPageFragmentA.e3(this.c);
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
        bVar.j(this.e, rcmdTabPageFragmentA, "fallbackPagerFragment");
        bVar.p();
        this.f = true;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197553320")) {
            iSurgeon.surgeon$dispatch("-1197553320", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        String strW0 = cVar.W0();
        b bVar = this.d;
        bVar.C1(strW0);
        bVar.E1(cVar.V0());
        bVar.B1(cVar.T0());
        bVar.G1(cVar.U0());
        bVar.D1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1127762651")) {
            iSurgeon2.surgeon$dispatch("1127762651", new Object[]{this});
            return;
        }
        if (this.f) {
            return;
        }
        FrameLayout frameLayout = this.a;
        if (frameLayout.isAttachedToWindow()) {
            S();
        } else {
            frameLayout.addOnAttachStateChangeListener(new qy.b(this));
        }
    }
}
