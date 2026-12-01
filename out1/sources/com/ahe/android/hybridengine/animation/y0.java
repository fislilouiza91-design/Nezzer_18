package com.ahe.android.hybridengine.animation;

import com.ahe.jscore.jni.JSValue;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<JSValue> f5035a;

    public final void a(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155852260")) {
            iSurgeon.surgeon$dispatch("155852260", new Object[]{this, objArr});
            return;
        }
        WeakReference<JSValue> weakReference = this.f5035a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        weakReference.get().callAsFunction(objArr);
    }
}
