package vf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.VariationSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1867428867") ? (c) iSurgeon.surgeon$dispatch("1867428867", new Object[0]) : a.h();
    }

    public abstract VariationSet a(String str);

    public abstract VariationSet b(String str, String str2);

    public abstract void c(String str);
}
