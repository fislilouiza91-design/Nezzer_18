package com.taobao.tao.remotebusiness.login;

import android.content.Context;
import androidx.annotation.NonNull;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.c;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class DefaultLoginImpl extends AbsRemoteLogin {
    private static final String TAG = "mtopsdk.DefaultLoginImpl";
    public static volatile DefaultLoginImpl instance;

    private DefaultLoginImpl(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        super(context, mtop);
    }

    public static DefaultLoginImpl getDefaultLoginImpl(@NonNull Context context) {
        if (instance == null) {
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (instance == null) {
                        if (context == null) {
                            try {
                                context = c.b();
                                if (context == null) {
                                    TBSdkLog.d(TAG, null, "[getDefaultLoginImpl]context can't be null.reflect context is still null.");
                                    Mtop mtopInstance = Mtop.instance("INNER", (Context) null);
                                    if (mtopInstance.d.e == null) {
                                        TBSdkLog.d(TAG, null, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init.");
                                        mtopInstance.e();
                                    }
                                    context = mtopInstance.d.e;
                                    if (context == null) {
                                        TBSdkLog.d(TAG, null, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish,context is still null");
                                        return instance;
                                    }
                                    TBSdkLog.d(TAG, null, "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish.context=" + context);
                                }
                            } catch (Exception e) {
                                TBSdkLog.e(TAG, null, "[getDefaultLoginImpl]get DefaultLoginImpl instance error", e);
                            }
                        }
                        instance = new DefaultLoginImpl(context, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }
}
