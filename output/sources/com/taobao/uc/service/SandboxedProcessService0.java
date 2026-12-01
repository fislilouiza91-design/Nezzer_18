package com.taobao.uc.service;

import android.content.Intent;
import android.os.IBinder;
import com.uc.webview.export.multiprocess.SandboxedProcessService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SandboxedProcessService0 extends SandboxedProcessService {
    private static final String TAG = "sandbox";

    @Override // com.uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public IBinder onBind(Intent intent) {
        intent.toString();
        return super.onBind(intent);
    }

    @Override // com.uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
