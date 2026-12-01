package com.aliexpress.android.moduleaidetail.ui;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AIProductDetailFragment$initAncContainer$4 extends FunctionReferenceImpl implements kv1.p<View, androidx.lifecycle.x, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AIProductDetailFragment$initAncContainer$4(Object obj) {
        super(2, obj, AIProductDetailFragment.class, "onBindFindSimilarChip", "onBindFindSimilarChip(Landroid/view/View;Landroidx/lifecycle/LifecycleOwner;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((View) obj, (androidx.lifecycle.x) obj2);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull View view, @NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271783265")) {
            iSurgeon.surgeon$dispatch("1271783265", new Object[]{this, view, xVar});
            return;
        }
        kotlin.jvm.internal.i.f(view, "p0");
        kotlin.jvm.internal.i.f(xVar, "p1");
        AIProductDetailFragment.q3((AIProductDetailFragment) ((CallableReference) this).receiver, view, xVar);
    }
}
