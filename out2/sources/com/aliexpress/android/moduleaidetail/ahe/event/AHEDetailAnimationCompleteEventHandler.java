package com.aliexpress.android.moduleaidetail.ahe.event;

import android.content.Context;
import android.content.SharedPreferences;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/event/AHEDetailAnimationCompleteEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lkotlin/Function0;", "onAnimationComplete", "Lkv1/a;", "getOnAnimationComplete", "()Lkv1/a;", "setOnAnimationComplete", "(Lkv1/a;)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDetailAnimationCompleteEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_DETAILANIMATIONCOMPLETE = -2122252590004103001L;

    @NotNull
    private static final String DETAIL_ANIMATION_SP_NAME = "pdp_animation_prefs";

    @NotNull
    private static final String KEY_PRICE_ANIMATION_COMPLETE_TIMES = "priceAnimationCompleteTimes";

    @NotNull
    private static final String KEY_PRICE_ANIMATION_TIME_STAMP = "priceAnimationTimeStamp";

    @Nullable
    private a<l> onAnimationComplete;

    @Nullable
    public final a<l> getOnAnimationComplete() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642356478") ? (a) iSurgeon.surgeon$dispatch("1642356478", new Object[]{this}) : this.onAnimationComplete;
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322775859")) {
            iSurgeon.surgeon$dispatch("1322775859", new Object[]{this, event, args, runtimeContext});
            return;
        }
        a<l> aVar = this.onAnimationComplete;
        if (aVar != null) {
            aVar.invoke();
        }
        Context contextQ = runtimeContext != null ? runtimeContext.q() : null;
        if (contextQ == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = contextQ.getSharedPreferences(DETAIL_ANIMATION_SP_NAME, 0);
            sharedPreferences.edit().putInt(KEY_PRICE_ANIMATION_COMPLETE_TIMES, sharedPreferences.getInt(KEY_PRICE_ANIMATION_COMPLETE_TIMES, 0) + 1).putLong(KEY_PRICE_ANIMATION_TIME_STAMP, System.currentTimeMillis()).apply();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void setOnAnimationComplete(@Nullable a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392581842")) {
            iSurgeon.surgeon$dispatch("1392581842", new Object[]{this, aVar});
        } else {
            this.onAnimationComplete = aVar;
        }
    }
}
