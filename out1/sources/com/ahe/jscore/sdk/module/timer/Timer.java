package com.ahe.jscore.sdk.module.timer;

import android.util.SparseArray;
import androidx.room.RoomDatabase;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.jni.JSValue;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.ahe.jscore.sdk.module.Destroyable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R&\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/ahe/jscore/sdk/module/timer/Timer;", "Lcom/ahe/jscore/sdk/module/Destroyable;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "jsContext", CodeInputView.EMPTY_TEXT, "getContextRef", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)J", "context", "Lcom/ahe/jscore/jni/JSValue;", "callback", "interval", CodeInputView.EMPTY_TEXT, "setInterval", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Lcom/ahe/jscore/jni/JSValue;Ljava/lang/Long;)I", "key", "Lkotlin/l;", "clearInterval", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;I)V", "setTimeout", "clearTimeout", "onContextDestroy", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/util/SparseArray;", "Lcom/ahe/jscore/sdk/module/timer/SingleTimer;", "timerCaches", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.NORMAL, name = AHEJSConstants.MODULE_AHE, priority = RoomDatabase.MAX_BIND_PARAMETER_CNT)
public final class Timer extends BaseProperty implements Destroyable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static int timerIndex;

    @NotNull
    private final ConcurrentHashMap<Long, SparseArray<SingleTimer>> timerCaches = new ConcurrentHashMap<>();

    private final long getContextRef(AHEJSContext jsContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532134061")) {
            return ((Long) iSurgeon.surgeon$dispatch("1532134061", new Object[]{this, jsContext})).longValue();
        }
        if (jsContext == null) {
            return -1L;
        }
        return jsContext.getContextRef();
    }

    @JSExport
    public final void clearInterval(@NotNull AHEJSContext context, int key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598488210")) {
            iSurgeon.surgeon$dispatch("598488210", new Object[]{this, context, Integer.valueOf(key)});
            return;
        }
        i.f(context, "context");
        SparseArray<SingleTimer> sparseArray = this.timerCaches.get(Long.valueOf(getContextRef(context)));
        SingleTimer singleTimer = sparseArray == null ? null : sparseArray.get(key);
        if (singleTimer == null) {
            return;
        }
        singleTimer.cancel();
    }

    @JSExport
    public final void clearTimeout(@NotNull AHEJSContext context, int key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763924384")) {
            iSurgeon.surgeon$dispatch("-763924384", new Object[]{this, context, Integer.valueOf(key)});
            return;
        }
        i.f(context, "context");
        SparseArray<SingleTimer> sparseArray = this.timerCaches.get(Long.valueOf(getContextRef(context)));
        SingleTimer singleTimer = sparseArray == null ? null : sparseArray.get(key);
        if (singleTimer == null) {
            return;
        }
        singleTimer.cancel();
    }

    @Override // com.ahe.jscore.sdk.module.Destroyable
    public void onContextDestroy(@NotNull AHEJSContext context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220160327")) {
            iSurgeon.surgeon$dispatch("-220160327", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        long contextRef = getContextRef(context);
        SparseArray<SingleTimer> sparseArray = this.timerCaches.get(Long.valueOf(contextRef));
        if (sparseArray == null) {
            return;
        }
        sparseArray.clear();
        this.timerCaches.remove(Long.valueOf(contextRef));
    }

    @JSExport
    public final int setInterval(@NotNull AHEJSContext context, @NotNull JSValue callback, @Nullable Long interval) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848713007")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1848713007", new Object[]{this, context, callback, interval})).intValue();
        }
        i.f(context, "context");
        i.f(callback, "callback");
        long contextRef = getContextRef(context);
        if (this.timerCaches.get(Long.valueOf(contextRef)) == null) {
            this.timerCaches.put(Long.valueOf(contextRef), new SparseArray<>());
        }
        SparseArray<SingleTimer> sparseArray = this.timerCaches.get(Long.valueOf(contextRef));
        i.c(sparseArray);
        SingleTimer singleTimer = new SingleTimer();
        singleTimer.setInterval(callback, interval);
        int i10 = timerIndex + 1;
        timerIndex = i10;
        sparseArray.put(i10, singleTimer);
        return timerIndex;
    }

    @JSExport
    public final int setTimeout(@NotNull AHEJSContext context, @NotNull JSValue callback, @Nullable Long interval) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542439801")) {
            return ((Integer) iSurgeon.surgeon$dispatch("542439801", new Object[]{this, context, callback, interval})).intValue();
        }
        i.f(context, "context");
        i.f(callback, "callback");
        long contextRef = getContextRef(context);
        if (this.timerCaches.get(Long.valueOf(contextRef)) == null) {
            this.timerCaches.put(Long.valueOf(contextRef), new SparseArray<>());
        }
        SparseArray<SingleTimer> sparseArray = this.timerCaches.get(Long.valueOf(contextRef));
        i.c(sparseArray);
        SparseArray<SingleTimer> sparseArray2 = sparseArray;
        SingleTimer singleTimer = new SingleTimer();
        singleTimer.setTimeOut(callback, Long.valueOf(interval == null ? 0L : interval.longValue()));
        int i10 = timerIndex + 1;
        timerIndex = i10;
        sparseArray2.put(i10, singleTimer);
        return timerIndex;
    }
}
