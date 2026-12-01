package com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import aw0.e;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$setupContainer$loadMore$2;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ut.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RcmdLoadMoreImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final e b;

    @NotNull
    public final RcmdTabPageFragment$setupContainer$loadMore$2 c;

    @NotNull
    public LoadMoreState d;

    @Nullable
    public FrameLayout e;

    @Nullable
    public iy.a f;

    @Nullable
    public FelinFooterView g;
    public boolean h;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass1 extends Lambda implements kv1.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m460invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2120672607")) {
                iSurgeon.surgeon$dispatch("-2120672607", new Object[]{this});
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m460invoke();
            return l.a;
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.STATE_NO_MORE.ordinal()] = 1;
            iArr[LoadMoreState.STATE_LOADING.ordinal()] = 2;
            iArr[LoadMoreState.STATE_FAILURE.ordinal()] = 3;
            iArr[LoadMoreState.STATE_DISABLE.ordinal()] = 4;
            a = iArr;
        }
    }

    public RcmdLoadMoreImpl(@NotNull Context context, @Nullable e eVar, @NotNull RcmdTabPageFragment$setupContainer$loadMore$2 rcmdTabPageFragment$setupContainer$loadMore$2) {
        i.f(rcmdTabPageFragment$setupContainer$loadMore$2, "failListener");
        this.a = context;
        this.b = eVar;
        this.c = rcmdTabPageFragment$setupContainer$loadMore$2;
        this.d = LoadMoreState.STATE_COMPLETE;
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379085521")) {
            return (View) iSurgeon.surgeon$dispatch("-379085521", new Object[]{this, viewGroup});
        }
        Context context = this.a;
        FrameLayout frameLayout = new FrameLayout(context);
        LayoutInflater.from(context).inflate(2131560589, (ViewGroup) frameLayout, true);
        this.e = frameLayout;
        final iy.a aVar = new iy.a(frameLayout);
        this.f = aVar;
        this.g = aVar.b(2131365737);
        aVar.p(2131365731, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl$getLoadMoreView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m461invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m461invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "160038767")) {
                    iSurgeon2.surgeon$dispatch("160038767", new Object[]{this});
                } else {
                    this.this$0.b(LoadMoreState.STATE_LOADING, null);
                    this.this$0.b.onClick(aVar.b(2131365731));
                }
            }
        });
        b(this.d, null);
        return frameLayout;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930889338")) {
            iSurgeon.surgeon$dispatch("-930889338", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.d = loadMoreState;
        if (this.h) {
            e();
            return;
        }
        int i = a.a[loadMoreState.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1611317248")) {
                iSurgeon2.surgeon$dispatch("1611317248", new Object[]{this});
                return;
            }
            iy.a aVar = this.f;
            if (aVar == null) {
                return;
            }
            aVar.t(2131365736, true);
            FelinFooterView felinFooterView = this.g;
            if (felinFooterView != null) {
                felinFooterView.setStatus(0);
            }
            aVar.t(2131365737, false);
            aVar.t(2131365743, false);
            aVar.t(2131365731, false);
            aVar.t(2131365744, true);
            return;
        }
        if (i == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2119359528")) {
                iSurgeon3.surgeon$dispatch("-2119359528", new Object[]{this});
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1317988051") ? ((Boolean) iSurgeon4.surgeon$dispatch("1317988051", new Object[]{this})).booleanValue() : this.h) {
                e();
                return;
            }
            iy.a aVar2 = this.f;
            if (aVar2 == null) {
                return;
            }
            aVar2.t(2131365736, true);
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FelinFooterView felinFooterView2 = this.g;
            if (felinFooterView2 != null) {
                felinFooterView2.setStatus(3);
            }
            aVar2.t(2131365737, true);
            aVar2.t(2131365743, false);
            aVar2.t(2131365731, false);
            aVar2.t(2131365744, false);
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "148533932")) {
                iSurgeon5.surgeon$dispatch("148533932", new Object[]{this});
                return;
            }
            iy.a aVar3 = this.f;
            if (aVar3 == null) {
                return;
            }
            aVar3.t(2131365736, false);
            FelinFooterView felinFooterView3 = this.g;
            if (felinFooterView3 != null) {
                felinFooterView3.setStatus(0);
            }
            aVar3.t(2131365737, false);
            aVar3.t(2131365743, false);
            aVar3.t(2131365731, false);
            aVar3.t(2131365744, false);
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1490859830")) {
            iSurgeon6.surgeon$dispatch("-1490859830", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1317988051") ? ((Boolean) iSurgeon7.surgeon$dispatch("1317988051", new Object[]{this})).booleanValue() : this.h) {
            this.c.invoke();
            return;
        }
        iy.a aVar4 = this.f;
        if (aVar4 == null) {
            return;
        }
        aVar4.t(2131365736, true);
        FelinFooterView felinFooterView4 = this.g;
        if (felinFooterView4 != null) {
            felinFooterView4.setStatus(4);
        }
        aVar4.t(2131365737, false);
        aVar4.t(2131365743, true);
        aVar4.t(2131365731, true);
        aVar4.t(2131365744, false);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68006394") ? (LoadMoreState) iSurgeon.surgeon$dispatch("68006394", new Object[]{this}) : this.d;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880616147")) {
            iSurgeon.surgeon$dispatch("-880616147", new Object[]{this, aVar});
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707987045")) {
            iSurgeon.surgeon$dispatch("707987045", new Object[]{this});
            return;
        }
        iy.a aVar = this.f;
        if (aVar == null) {
            return;
        }
        FelinFooterView felinFooterView = this.g;
        if (felinFooterView != null) {
            felinFooterView.setStatus(0);
        }
        aVar.t(2131365737, false);
        aVar.t(2131365743, false);
        aVar.t(2131365731, false);
        aVar.t(2131365744, false);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658012786")) {
            iSurgeon.surgeon$dispatch("1658012786", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }
}
