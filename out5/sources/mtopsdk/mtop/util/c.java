package mtopsdk.mtop.util;

import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static void a(FalcoNetworkAbilitySpan falcoNetworkAbilitySpan, String str, String str2) {
        if (falcoNetworkAbilitySpan != null) {
            try {
                falcoNetworkAbilitySpan.releaseLog("module=mtop,stage=" + str + ",content=" + str2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(f fVar) {
        fVar.U0 = System.currentTimeMillis();
        a(fVar.p1, "bizRspCbDispatch", "");
    }

    public static void c(f fVar) {
        fVar.W0 = System.currentTimeMillis();
        a(fVar.p1, "bizRspCbEnd", "");
    }

    public static void d(f fVar) {
        fVar.V0 = System.currentTimeMillis();
        a(fVar.p1, "bizRspCbStart", "");
    }
}
