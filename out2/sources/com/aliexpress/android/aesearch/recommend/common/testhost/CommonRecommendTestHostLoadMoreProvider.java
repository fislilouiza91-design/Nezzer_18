package com.aliexpress.android.aesearch.recommend.common.testhost;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonRecommendTestHostLoadMoreProvider implements ut.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final CommonRecommendTestHostFragment$setupContainer$provider$1 b;

    @NotNull
    public LoadMoreState c = LoadMoreState.STATE_COMPLETE;

    @Nullable
    public iy.a d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.STATE_LOADING.ordinal()] = 1;
            iArr[LoadMoreState.STATE_FAILURE.ordinal()] = 2;
            iArr[LoadMoreState.STATE_NO_MORE.ordinal()] = 3;
            a = iArr;
        }
    }

    public CommonRecommendTestHostLoadMoreProvider(@NotNull Context context, @NotNull CommonRecommendTestHostFragment$setupContainer$provider$1 commonRecommendTestHostFragment$setupContainer$provider$1) {
        this.a = context;
        this.b = commonRecommendTestHostFragment$setupContainer$provider$1;
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346973583")) {
            return (View) iSurgeon.surgeon$dispatch("-346973583", new Object[]{this, viewGroup});
        }
        Context context = this.a;
        FrameLayout frameLayout = new FrameLayout(context);
        LayoutInflater.from(context).inflate(2131558978, (ViewGroup) frameLayout, true);
        iy.a aVar = new iy.a(frameLayout);
        this.d = aVar;
        aVar.p(2131362862, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.common.testhost.CommonRecommendTestHostLoadMoreProvider$getLoadMoreView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m415invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m415invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-987510291")) {
                    iSurgeon2.surgeon$dispatch("-987510291", new Object[]{this});
                } else {
                    this.this$0.b(LoadMoreState.STATE_LOADING, null);
                    this.this$0.b.invoke();
                }
            }
        });
        b(this.c, null);
        return frameLayout;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900153724")) {
            iSurgeon.surgeon$dispatch("-1900153724", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.c = loadMoreState;
        int i = a.a[loadMoreState.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-560364249")) {
                iSurgeon2.surgeon$dispatch("-560364249", new Object[]{this});
                return;
            }
            iy.a aVar = this.d;
            if (aVar == null) {
                return;
            }
            aVar.t(2131362858, true);
            aVar.t(2131362861, true);
            aVar.t(2131362859, false);
            aVar.t(2131362862, false);
            aVar.t(2131362860, false);
            return;
        }
        if (i == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "68135449")) {
                iSurgeon3.surgeon$dispatch("68135449", new Object[]{this});
                return;
            }
            iy.a aVar2 = this.d;
            if (aVar2 == null) {
                return;
            }
            aVar2.t(2131362858, true);
            aVar2.t(2131362861, false);
            aVar2.t(2131362859, true);
            aVar2.t(2131362862, true);
            aVar2.t(2131362860, false);
            return;
        }
        if (i != 3) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1580463486")) {
                iSurgeon4.surgeon$dispatch("-1580463486", new Object[]{this});
                return;
            }
            iy.a aVar3 = this.d;
            if (aVar3 != null) {
                aVar3.t(2131362858, false);
                return;
            }
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "276134097")) {
            iSurgeon5.surgeon$dispatch("276134097", new Object[]{this});
            return;
        }
        iy.a aVar4 = this.d;
        if (aVar4 == null) {
            return;
        }
        aVar4.t(2131362858, true);
        aVar4.t(2131362861, false);
        aVar4.t(2131362859, false);
        aVar4.t(2131362862, false);
        aVar4.t(2131362860, true);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-53849156") ? (LoadMoreState) iSurgeon.surgeon$dispatch("-53849156", new Object[]{this}) : this.c;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251425775")) {
            iSurgeon.surgeon$dispatch("251425775", new Object[]{this, aVar});
        }
    }
}
