package com.aliexpress.android.aesearch.category.module.content.loadmore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import cm0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ut.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryLoadMoreImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final c b;

    @NotNull
    public LoadMoreState c = LoadMoreState.STATE_COMPLETE;

    @Nullable
    public iy.a d;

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

    public CategoryLoadMoreImpl(@NotNull Context context, @Nullable c cVar) {
        this.a = context;
        this.b = cVar;
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959649694")) {
            return (View) iSurgeon.surgeon$dispatch("-959649694", new Object[]{this, viewGroup});
        }
        Context context = this.a;
        FrameLayout frameLayout = new FrameLayout(context);
        LayoutInflater.from(context).inflate(2131558873, (ViewGroup) frameLayout, true);
        final iy.a aVar = new iy.a(frameLayout);
        this.d = aVar;
        aVar.p(2131362646, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.category.module.content.loadmore.CategoryLoadMoreImpl$getLoadMoreView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m342invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m342invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "604108252")) {
                    iSurgeon2.surgeon$dispatch("604108252", new Object[]{this});
                } else {
                    this.this$0.b(LoadMoreState.STATE_LOADING, null);
                    this.this$0.b.onClick(aVar.b(2131362646));
                }
            }
        });
        b(this.c, null);
        return frameLayout;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736960179")) {
            iSurgeon.surgeon$dispatch("1736960179", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.c = loadMoreState;
        int i = a.a[loadMoreState.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-878584717")) {
                iSurgeon2.surgeon$dispatch("-878584717", new Object[]{this});
                return;
            }
            iy.a aVar = this.d;
            if (aVar == null) {
                return;
            }
            aVar.t(2131362665, true);
            aVar.t(2131362666, false);
            aVar.t(2131362676, false);
            aVar.t(2131362646, false);
            aVar.t(2131362677, true);
            return;
        }
        if (i == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1996909115")) {
                iSurgeon3.surgeon$dispatch("-1996909115", new Object[]{this});
                return;
            }
            iy.a aVar2 = this.d;
            if (aVar2 == null) {
                return;
            }
            aVar2.t(2131362665, true);
            aVar2.t(2131362666, true);
            aVar2.t(2131362676, false);
            aVar2.t(2131362646, false);
            aVar2.t(2131362677, false);
            return;
        }
        if (i == 3) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1368409417")) {
                iSurgeon4.surgeon$dispatch("-1368409417", new Object[]{this});
                return;
            }
            iy.a aVar3 = this.d;
            if (aVar3 == null) {
                return;
            }
            aVar3.t(2131362665, true);
            aVar3.t(2131362666, false);
            aVar3.t(2131362676, true);
            aVar3.t(2131362646, true);
            aVar3.t(2131362677, false);
            return;
        }
        if (i != 4) {
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "270984345")) {
            iSurgeon5.surgeon$dispatch("270984345", new Object[]{this});
            return;
        }
        iy.a aVar4 = this.d;
        if (aVar4 == null) {
            return;
        }
        aVar4.t(2131362665, false);
        aVar4.t(2131362666, false);
        aVar4.t(2131362676, false);
        aVar4.t(2131362646, false);
        aVar4.t(2131362677, false);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "998893549") ? (LoadMoreState) iSurgeon.surgeon$dispatch("998893549", new Object[]{this}) : this.c;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153518240")) {
            iSurgeon.surgeon$dispatch("1153518240", new Object[]{this, aVar});
        }
    }
}
