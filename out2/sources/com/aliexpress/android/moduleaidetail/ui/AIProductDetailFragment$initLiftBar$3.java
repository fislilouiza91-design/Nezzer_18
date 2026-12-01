package com.aliexpress.android.moduleaidetail.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "floorName", "Lkotlin/l;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIProductDetailFragment$initLiftBar$3 extends Lambda implements kv1.l<String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ ANCContainerView $ancContainer;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ AIProductDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProductDetailFragment$initLiftBar$3(AIProductDetailFragment aIProductDetailFragment, Context context, ANCContainerView aNCContainerView) {
        super(1);
        this.this$0 = aIProductDetailFragment;
        this.$ctx = context;
        this.$ancContainer = aNCContainerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m682invoke$lambda0(RecyclerView.LayoutManager layoutManager, int i, RecyclerView recyclerView, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475511699")) {
            iSurgeon.surgeon$dispatch("1475511699", new Object[]{layoutManager, Integer.valueOf(i), recyclerView, Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(layoutManager, "$layoutManager");
        kotlin.jvm.internal.i.f(recyclerView, "$recyclerView");
        View viewFindViewByPosition = layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            recyclerView.scrollBy(0, viewFindViewByPosition.getTop() + i2);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull String str) {
        final LinearLayoutManager layoutManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549815190")) {
            iSurgeon.surgeon$dispatch("-549815190", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "floorName");
        final int iA = this.this$0.l.a(str);
        if (iA >= 0) {
            final int iG = dh0.c0.g(this.$ctx) + AIProductDetailFragment.t3(this.this$0);
            final RecyclerView recyclerView = this.$ancContainer.getRecyclerView();
            if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                layoutManager.scrollToPositionWithOffset(iA, -iG);
            } else {
                recyclerView.scrollToPosition(iA);
                recyclerView.post(new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AIProductDetailFragment$initLiftBar$3.m682invoke$lambda0(layoutManager, iA, recyclerView, iG);
                    }
                });
            }
        }
    }
}
