package vx1;

import anet.channel.g;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public final void a(String str) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.NetworkPropertyServiceImpl", null, "[setTtid] set NetworkProperty ttid =" + str);
        }
        g.y(str);
    }

    public final void b(String str) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.NetworkPropertyServiceImpl", null, "[setUserId] set NetworkProperty UserId =" + str);
        }
        g.z(str);
    }
}
