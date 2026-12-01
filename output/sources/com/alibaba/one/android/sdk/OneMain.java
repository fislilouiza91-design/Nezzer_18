package com.alibaba.one.android.sdk;

import android.app.Application;
import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class OneMain {
    public static Context mContext;

    public interface UpdateListener {
        void onUpdated(int i12, int i13, String str);
    }

    public static void init(Application application, HashMap<String, Object> map) {
    }

    private static native void initNative(Context context);

    public static void initialize(Context context) {
        mContext = context;
        initNative(context);
    }

    public static Object play(int i12, int i13, int i14, Object obj) {
        try {
            if (mContext == null) {
                return null;
            }
            return playNative(i12, i13, i14, obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static native Object playNative(int i12, int i13, int i14, Object obj);
}
