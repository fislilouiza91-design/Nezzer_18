package com.ut.mini.multiprocess;

import android.util.SparseArray;
import com.ut.mini.multiprocess.model.VirtualActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class VirtualActivityMgr {
    private static SparseArray<SparseArray<VirtualActivity>> mPidVirtualActivityArray = new SparseArray<>();

    public static synchronized VirtualActivity getVirtualActivity(int i, int i2) {
        VirtualActivity virtualActivity;
        try {
            SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                mPidVirtualActivityArray.put(i, sparseArray);
            }
            virtualActivity = sparseArray.get(i2);
            if (virtualActivity == null) {
                virtualActivity = new VirtualActivity();
                sparseArray.put(i2, virtualActivity);
            }
        } catch (Throwable th) {
            throw th;
        }
        return virtualActivity;
    }

    public static synchronized void onDestroyContainer(int i, int i2) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i);
        if (sparseArray != null) {
            sparseArray.remove(i2);
        }
    }

    public static synchronized void onDestroyProcess(int i) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i);
        if (sparseArray != null) {
            sparseArray.clear();
            mPidVirtualActivityArray.remove(i);
        }
    }
}
