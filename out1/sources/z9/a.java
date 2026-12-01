package z9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17433a = {"mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", "AeRecommend"};

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "944323400") ? (String) iSurgeon.surgeon$dispatch("944323400", new Object[0]) : "668";
    }
}
