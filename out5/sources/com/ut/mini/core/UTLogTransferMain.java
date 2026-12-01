package com.ut.mini.core;

import com.alibaba.analytics.core.config.p;
import fh.b;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTLogTransferMain {
    private static UTLogTransferMain mInstance;

    private UTLogTransferMain() {
    }

    public static UTLogTransferMain getInstance() {
        if (mInstance == null) {
            synchronized (UTLogTransferMain.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTLogTransferMain();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public void transferLog(Map<String, String> map) {
        if (map != null) {
            try {
                if (p.c().f(map)) {
                    b.d(map);
                } else {
                    e.f("log discard", new Object[]{"aLogMap", map});
                }
            } catch (Throwable th) {
                e.h((String) null, th, new Object[0]);
            }
        }
    }
}
