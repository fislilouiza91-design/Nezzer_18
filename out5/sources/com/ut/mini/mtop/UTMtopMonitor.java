package com.ut.mini.mtop;

import android.text.TextUtils;
import java.util.HashMap;
import zx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTMtopMonitor implements a {
    static final String MTOP_HEAD = "mtop-x-ut-config";

    @Override // zx1.a
    public void onCommit(String str, HashMap<String, String> map) {
        try {
            if (!TextUtils.equals("TYPE_RESPONSE", str) || map == null) {
                return;
            }
            String str2 = map.get(MTOP_HEAD);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            UTMtopConfigMgr.activateMtopConfig(str2);
        } catch (Throwable unused) {
        }
    }
}
