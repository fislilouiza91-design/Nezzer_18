package com.aliexpress.android.moduleaidetail.ui.sku.base;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", AbilitySpanImpl.INVOKE, "(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1 extends Lambda implements p<View, MotionEvent, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1 INSTANCE = new BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1();

    public BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1() {
        super(2);
    }

    @Override // kv1.p
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Boolean mo0invoke(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-860927136") ? (Boolean) iSurgeon.surgeon$dispatch("-860927136", new Object[]{this, view, motionEvent}) : Boolean.TRUE;
    }
}
