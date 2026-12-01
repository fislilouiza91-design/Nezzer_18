package lr1;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.t.u.instant.InstantPatchUpdater;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final String a;
    public static final String b;

    static {
        String strA = ze1.a.a("xiziU8oZbqXSQ6wK");
        String strA2 = ze1.a.a("2jL1Rt8SRbzdRLsDqVajLdsh+Q==");
        a = strA2;
        String strA3 = ze1.a.a("xiziU8oZbqXSQ6wK");
        b = strA3;
        AppMonitor.register(strA2, strA3, MeasureSet.create(), DimensionSet.create().addDimension("toVersion").addDimension("stage").addDimension("cost").addDimension("success").addDimension("error_code").addDimension("error_msg"));
        String str = InstantPatchUpdater.j;
        InstantPatchUpdater.c.a.a.getSharedPreferences(strA, 0);
    }

    public static void a(int i, long j, long j2, String str, String str2, boolean z) {
        AppMonitor.Stat.commit(a, b, DimensionValueSet.create().setValue("toVersion", String.valueOf(j2)).setValue("stage", str).setValue("cost", String.valueOf(j)).setValue("success", z ? "true" : "false").setValue("error_code", String.valueOf(i)).setValue("error_msg", str2), MeasureValueSet.create());
    }
}
