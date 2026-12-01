package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class BuildInFilterModule$onCreate$jsBridge$5 extends FunctionReferenceImpl implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BuildInFilterModule$onCreate$jsBridge$5(Object obj) {
        super(0, obj, BuildInFilterModule.class, "hideLoading", "hideLoading()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m517invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m517invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263801689")) {
            iSurgeon.surgeon$dispatch("263801689", new Object[]{this});
        } else {
            BuildInFilterModule.t((BuildInFilterModule) ((CallableReference) this).receiver);
        }
    }
}
