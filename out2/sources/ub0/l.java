package ub0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036383549")) {
            iSurgeon.surgeon$dispatch("2036383549", new Object[]{this, map});
        } else {
            ke.i.t("AHEMonitorImpl", "AHE_Download_Finish", map);
        }
    }

    public final void b(String str, String str2, String str3, String str4, Map map, String str5, String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424960118")) {
            iSurgeon.surgeon$dispatch("-424960118", new Object[]{this, str, str2, str3, "AHE", str4, map, str5, str6});
        }
    }

    public final void c(String str, String str2, String str3, String str4, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "391324271")) {
            iSurgeon.surgeon$dispatch("391324271", new Object[]{this, str, str2, str3, "AHE", str4, map});
        }
    }

    public final void d(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @Nullable Map map, @Nullable HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619716910")) {
            iSurgeon.surgeon$dispatch("-619716910", new Object[]{this, "AHE", str, str2, null, str3, str4, map, map2});
            return;
        }
        try {
            HashMap map3 = new HashMap();
            map3.put(INoCaptchaComponent.errorCode, str3);
            map3.put("errorMsg", str4);
            Object obj = map2.get("args");
            if (obj != null) {
                map3.putAll((Map) obj);
            }
            ke.i.t("AHEMonitorImpl", "AHE_Error_Track", map3);
        } catch (Throwable unused) {
        }
    }
}
