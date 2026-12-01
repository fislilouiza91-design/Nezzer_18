package com.ut.mini.behavior.edgecomputing.datacollector;

import ph.e;
import ph.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTDataStoreHelper {
    private static final String TAG = "UTDataStoreHelper";
    private static r mHandler = new r();

    public static void postRunnable(final Runnable runnable) {
        mHandler.f65706a.submit(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UTDataStoreHelper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e12) {
                    e.h(UTDataStoreHelper.TAG, e12, new Object[0]);
                }
            }
        });
    }
}
