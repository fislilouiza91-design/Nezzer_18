package hv;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.utils.NetworkUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @Override // hv.b
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269563431")) {
            return (Map) iSurgeon.surgeon$dispatch("1269563431", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1181526801")) {
            return (Map) iSurgeon2.surgeon$dispatch("1181526801", new Object[]{this});
        }
        HashMap map = new HashMap();
        try {
            Application applicationD = AESreFlash.f.a().d();
            if (applicationD == null) {
                return map;
            }
            Object systemService = applicationD.getSystemService("connectivity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                String string = activeNetworkInfo.toString();
                i.e(string, "networkInfo.toString()");
                map.put("NetworkInfo", string);
            } else {
                map.put("NetworkInfo", "no-net");
            }
            map.put("isWeakNet", NetworkUtils.a.b(applicationD).name());
            return map;
        } catch (Throwable th) {
            com.aliexpress.android.aeflash.utils.e.a.f(th);
        }
    }
}
