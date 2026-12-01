package zx1;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements b {
    public static boolean a = false;

    public e() {
        try {
            a = true;
        } catch (Throwable unused) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.d("mtopsdk.UploadStatImpl", null, "didn't find app-monitor-sdk or ut-analytics sdk.");
            }
        }
    }

    public final void a(String str, String str2, HashMap map, HashMap map2) {
        MeasureValueSet measureValueSetCreate;
        if (a) {
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setMap(map);
                if (map2 != null) {
                    measureValueSetCreate = MeasureValueSet.create();
                    for (Map.Entry entry : map2.entrySet()) {
                        measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
                    }
                } else {
                    measureValueSetCreate = null;
                }
                AppMonitor.Stat.commit(str, str2, dimensionValueSetCreate, measureValueSetCreate);
            } catch (Throwable th) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.e("mtopsdk.UploadStatImpl", null, "call AppMonitor.onCommit error.", th);
                }
            }
        }
    }

    public final void b(String str, String str2, HashSet hashSet, HashSet hashSet2) {
        if (a) {
            try {
                AppMonitor.register(str, str2, hashSet2 != null ? MeasureSet.create(hashSet2) : null, DimensionSet.create(hashSet), false);
            } catch (Throwable th) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.e("mtopsdk.UploadStatImpl", null, "call AppMonitor.register error.", th);
                }
            }
        }
    }
}
