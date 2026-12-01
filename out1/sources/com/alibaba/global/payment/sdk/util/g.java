package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static ek.a a(String str, String str2, HashMap map, tj.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602817831")) {
            return (ek.a) iSurgeon.surgeon$dispatch("-1602817831", new Object[]{null, str, str2, map, iVar});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        ph.e.i("AlipayRequestUtils", android.taobao.windvane.embed.a.c("exchangeAghCardToken, requestUrl:", str2));
        return ek.e.a().a(new e(str, str2, map), new f(iVar), true);
    }

    public static void b(String str, String str2, Map map, sj.c.C0191c c0191c) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198004227")) {
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            ph.e.i("AlipayRequestUtils", android.taobao.windvane.embed.a.c("exchangeAghCardToken, requestUrl:", str2));
            ek.e.a().a(new c(str, str2, map), new d(c0191c), true);
        }
    }

    public static void c(String str, String str2, sj.c.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053336804")) {
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            UnifyLog.e("AlipayRequestUtils", new String[]{android.taobao.windvane.embed.a.c("exchangeCardToken, requestUrl:", str2)});
            ek.e.a().a(new a(str, str2), new b(bVar), true);
        }
    }
}
