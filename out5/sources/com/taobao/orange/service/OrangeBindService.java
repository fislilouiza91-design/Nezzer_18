package com.taobao.orange.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import com.uc.webview.export.media.MessageID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OrangeBindService extends Service {
    private static final String TAG = "OrangeBindService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        OLog.e(TAG, "onBind", new Object[0]);
        OrangeConfig.getInstance().reInitRemoteService();
        return new Messenger(new Handler()).getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        OLog.e(TAG, "onCreate", new Object[0]);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        OLog.e(TAG, MessageID.onDestroy, new Object[0]);
    }
}
