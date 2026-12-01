package com.aliexpress.adc.ui.model.observer;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import xr.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/adc/ui/model/observer/ObserverManager;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lcom/aliexpress/adc/ui/model/observer/AppStatusBarObserver;", "observer", "Lkotlin/l;", "registerObserver", "(Lcom/aliexpress/adc/ui/model/observer/AppStatusBarObserver;)V", "observe", "destroy", InitSecurityBridge.BLANK_STRING, "Lxr/a;", "mObservers", "Ljava/util/List;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ObserverManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final List<a> mObservers = new ArrayList();

    public final void destroy() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725485875")) {
            iSurgeon.surgeon$dispatch("-1725485875", new Object[]{this});
            return;
        }
        Iterator<a> it = this.mObservers.iterator();
        while (it.hasNext()) {
            try {
                it.next().onDestroy();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
        }
    }

    public final void observe() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113444459")) {
            iSurgeon.surgeon$dispatch("1113444459", new Object[]{this});
            return;
        }
        Iterator<a> it = this.mObservers.iterator();
        while (it.hasNext()) {
            try {
                it.next().onCreate();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
        }
    }

    public final void registerObserver(@NotNull AppStatusBarObserver observer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762474613")) {
            iSurgeon.surgeon$dispatch("-1762474613", new Object[]{this, observer});
            return;
        }
        i.f(observer, "observer");
        if (this.mObservers.contains(observer)) {
            return;
        }
        this.mObservers.add(observer);
    }
}
