package ab0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f484a = new HashMap();

    public static synchronized a a(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709648250")) {
            return (a) iSurgeon.surgeon$dispatch("1709648250", new Object[]{context, str});
        }
        return b(context, str);
    }

    @Deprecated
    public static synchronized a b(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093366364")) {
            return (a) iSurgeon.surgeon$dispatch("-1093366364", new Object[]{context, str, Boolean.FALSE});
        }
        if (context == null || TextUtils.isEmpty(str)) {
            throw new RuntimeException("please to check context &fileName should not null");
        }
        HashMap map = f484a;
        a cVar = (a) map.get(str);
        if (cVar == null) {
            cVar = new c(context, str);
            map.put(str, cVar);
        }
        return cVar;
    }

    public static SharedPreferences c(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400472096") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-400472096", new Object[]{context, str}) : a(context, str).c();
    }
}
