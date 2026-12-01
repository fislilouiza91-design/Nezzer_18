package gy1;

import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public static void a(FalcoNetworkAbilitySpan falcoNetworkAbilitySpan, String str, String str2) {
        if (falcoNetworkAbilitySpan != null) {
            try {
                falcoNetworkAbilitySpan.releaseLog("module=mtop_ssr,stage=" + str + ",content=" + str2);
            } catch (Throwable unused) {
            }
        }
    }
}
