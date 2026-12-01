package dh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.mobile.common.rpc.RpcException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f51331a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f51332b = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f51333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51334b;
    }

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944518508")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1944518508", new Object[]{str})).booleanValue();
        }
        HashMap map = f51332b;
        if (map.get(str) != null) {
            if (System.currentTimeMillis() - ((Long) map.get(str)).longValue() <= 20000) {
                return true;
            }
            map.remove(str);
        }
        HashMap map2 = f51331a;
        if (map2.get(str) == null) {
            a aVar = new a();
            aVar.f51334b = 1;
            aVar.f51333a = System.currentTimeMillis();
            map2.put(str, aVar);
            return false;
        }
        a aVar2 = (a) map2.get(str);
        if (System.currentTimeMillis() - aVar2.f51333a > RpcException.ErrorCode.SERVER_SERVICENOTFOUND) {
            map2.remove(str);
            return false;
        }
        int i12 = aVar2.f51334b + 1;
        if (i12 > 3) {
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            return false;
        }
        aVar2.f51334b = i12;
        map2.put(str, aVar2);
        return false;
    }
}
