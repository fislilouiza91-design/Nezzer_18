package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile boolean a = false;
    public volatile boolean b = false;
    public volatile boolean c = false;

    public static class a {
        public static final c a = new c();
    }

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088442677") ? (c) iSurgeon.surgeon$dispatch("-2088442677", new Object[0]) : a.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456702054")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-456702054", new Object[]{this})).booleanValue();
        }
        return this.a && this.b && this.c;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745681530")) {
            iSurgeon.surgeon$dispatch("745681530", new Object[]{this});
            return;
        }
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            f.f("FirstTimeConfigReadyDispatcher.onActivityReady.mIsFirstActivityReady=%s.mIsObserverConfigInited=%s.mIsIncrementConfigInited=%s", Boolean.valueOf(this.c), Boolean.valueOf(this.a), Boolean.valueOf(this.b));
            if (b()) {
                PopLayer.m().G();
            }
        } catch (Throwable th) {
            f.h("FirstTimeConfigReadyDispatcher.onActivityReady.error.", th);
        }
    }

    public final void d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722333080")) {
            iSurgeon.surgeon$dispatch("-1722333080", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        try {
            if (i == 0) {
                if (this.a) {
                    return;
                } else {
                    this.a = true;
                }
            } else if (i == 1) {
                if (this.b) {
                    return;
                } else {
                    this.b = true;
                }
            }
            f.f("FirstTimeConfigReadyDispatcher.onActivityReady.mIsFirstActivityReady=%s.mIsObserverConfigInited=%s.mIsIncrementConfigInited=%s", Boolean.valueOf(this.c), Boolean.valueOf(this.a), Boolean.valueOf(this.b));
            if (b()) {
                PopLayer.m().G();
            }
        } catch (Throwable th) {
            f.h("FirstTimeConfigReadyDispatcher.onFirstTimePageObserverConfigInited.error.", th);
        }
    }
}
