package com.aliexpress.android.moduleaidetail.ui.toolbar;

import android.animation.ValueAnimator;
import android.view.View;
import com.alibaba.aliexpresshd.home.ui.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", AbilitySpanImpl.INVOKE, "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIDetailToolbarHelper$doSearchHintAnime$1$1$2 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ ValueAnimator $collapseAnimator;
    final /* synthetic */ View $parent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailToolbarHelper$doSearchHintAnime$1$1$2(View view, ValueAnimator valueAnimator) {
        super(0);
        this.$parent = view;
        this.$collapseAnimator = valueAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m51invoke$lambda0(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801854152")) {
            iSurgeon.surgeon$dispatch("801854152", new Object[]{valueAnimator});
        } else {
            valueAnimator.start();
        }
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ l invoke() {
        invoke2();
        return l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778952656")) {
            iSurgeon.surgeon$dispatch("778952656", new Object[]{this});
        } else {
            this.$parent.postDelayed(new p(this.$collapseAnimator, 2), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }
}
