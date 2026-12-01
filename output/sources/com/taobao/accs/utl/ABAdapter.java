package com.taobao.accs.utl;

import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.android.ab.api.ABGlobal;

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
            ALog.e(TAG, "mABValid=" + mABValid, new Object[0]);
        }
    }

    public static boolean isFeatureOpened(String str) {
        boolean zIsFeatureOpened;
        if (!mABValid) {
            return false;
        }
        try {
            zIsFeatureOpened = ABGlobal.isFeatureOpened(GlobalClientInfo.getContext(), str);
            try {
                ALog.i(TAG, "isFeatureOpened", "featureName", str, "opened", Boolean.valueOf(zIsFeatureOpened));
                return zIsFeatureOpened;
            } catch (Throwable th2) {
                th = th2;
                ALog.e(TAG, "isFeatureOpened", th, new Object[0]);
                return zIsFeatureOpened;
            }
        } catch (Throwable th3) {
            th = th3;
            zIsFeatureOpened = false;
        }
    }
}
