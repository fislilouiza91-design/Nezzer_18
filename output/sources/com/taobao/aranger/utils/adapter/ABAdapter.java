package com.taobao.aranger.utils.adapter;

import com.taobao.android.ab.api.ABGlobal;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.logs.IPCLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ABAdapter {
    private static final String TAG = "ABAdapter-";
    public static boolean mABValid = false;

    static {
        try {
            Class.forName("com.taobao.android.ab.api.ABGlobal");
            mABValid = true;
        } catch (Exception unused) {
            mABValid = false;
            IPCLog.e(TAG, "mABValid=" + mABValid, new Object[0]);
        }
    }

    public static boolean isFeatureOpened(String str) {
        if (mABValid) {
            try {
                boolean zIsFeatureOpened = ABGlobal.isFeatureOpened(ARanger.getContext(), str);
                IPCLog.i(TAG, "isFeatureOpened", "featureName", str, "opened", Boolean.valueOf(zIsFeatureOpened));
                return zIsFeatureOpened;
            } catch (Throwable th2) {
                IPCLog.e(TAG, "isFeatureOpened", th2, new Object[0]);
            }
        }
        return false;
    }
}
