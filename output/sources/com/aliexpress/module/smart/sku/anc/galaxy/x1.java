package com.aliexpress.module.smart.sku.anc.galaxy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.detail.data.sku.GalaxySKUPropertyValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x1<I, O> implements h1.a<GalaxySKUPropertyValue[], GalaxySKUPropertyValue> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f37788a = new x1();

    @Override // h1.a
    public final GalaxySKUPropertyValue apply(GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2 = galaxySKUPropertyValueArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156080808")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("1156080808", new Object[]{this, galaxySKUPropertyValueArr2});
        }
        if (galaxySKUPropertyValueArr2 == null) {
            return null;
        }
        for (GalaxySKUPropertyValue galaxySKUPropertyValue : galaxySKUPropertyValueArr2) {
            if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                return galaxySKUPropertyValue;
            }
        }
        return null;
    }
}
