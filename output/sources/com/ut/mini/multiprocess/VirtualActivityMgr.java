package com.ut.mini.multiprocess;

import android.util.SparseArray;
import com.ut.mini.multiprocess.model.VirtualActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class VirtualActivityMgr {
    private static SparseArray<SparseArray<VirtualActivity>> mPidVirtualActivityArray = new SparseArray<>();

    public static synchronized VirtualActivity getVirtualActivity(int i12, int i13) {
        VirtualActivity virtualActivity;
        try {
            SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i12);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                mPidVirtualActivityArray.put(i12, sparseArray);
            }
            virtualActivity = sparseArray.get(i13);
            if (virtualActivity == null) {
                virtualActivity = new VirtualActivity();
                sparseArray.put(i13, virtualActivity);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return virtualActivity;
    }

    public static synchronized void onDestroyContainer(int i12, int i13) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i12);
        if (sparseArray != null) {
            sparseArray.remove(i13);
        }
    }

    public static synchronized void onDestroyProcess(int i12) {
        SparseArray<VirtualActivity> sparseArray = mPidVirtualActivityArray.get(i12);
        if (sparseArray != null) {
            sparseArray.clear();
            mPidVirtualActivityArray.remove(i12);
        }
    }
}
