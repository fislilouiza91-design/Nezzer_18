package o5;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHETemplateItem f15024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15025b;

    public final AHETemplateItem a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863282492") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1863282492", new Object[]{this}) : this.f15024a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1202417842") ? ((Boolean) iSurgeon.surgeon$dispatch("-1202417842", new Object[]{this})).booleanValue() : this.f15025b;
    }
}
