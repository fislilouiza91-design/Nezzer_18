package com.aliexpress.android.moduleaidetail.ui.toolbar;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", AbilitySpanImpl.INVOKE, "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIDetailToolbarHelper$doSearchHintAnime$1$resetView$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Drawable $iconBG;
    final /* synthetic */ View $iconBgView;
    final /* synthetic */ View $parent;
    final /* synthetic */ TextView $textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailToolbarHelper$doSearchHintAnime$1$resetView$1(View view, TextView textView, View view2, Drawable drawable) {
        super(0);
        this.$parent = view;
        this.$textView = textView;
        this.$iconBgView = view2;
        this.$iconBG = drawable;
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ l invoke() {
        invoke2();
        return l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586140690")) {
            iSurgeon.surgeon$dispatch("-586140690", new Object[]{this});
            return;
        }
        this.$parent.setBackgroundResource(0);
        this.$textView.setVisibility(8);
        this.$iconBgView.setBackground(this.$iconBG);
    }
}
