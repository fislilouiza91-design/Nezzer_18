package com.aliexpress.android.abtest.v2;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements zx1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onCommit(String str, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100334705")) {
            iSurgeon.surgeon$dispatch("1100334705", new Object[]{this, "TYPE_RESPONSE", map});
            return;
        }
        bu.b.e("接收到MTOP响应信息, type=TYPE_RESPONSE, data=" + map);
        try {
            if (TextUtils.equals("TYPE_RESPONSE", "TYPE_RESPONSE")) {
                String str2 = map.get("MTOP-x-ali-ab");
                if (!TextUtils.isEmpty(str2)) {
                    e.d(str2);
                    return;
                }
                String str3 = map.get("mtop-x-ali-ab");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                e.d(str3);
            }
        } catch (Throwable th) {
            bu.b.f("TrackMtopMonitor", th.getMessage(), th);
        }
    }
}
