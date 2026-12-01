package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.IRunningCoreInfo;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o0 extends U4Engine.InitializerClient {
    public final U4Engine.InitializerClient a;
    public final /* synthetic */ q0 b;

    public o0(q0 q0Var, U4Engine.InitializerClient initializerClient) {
        this.b = q0Var;
        this.a = initializerClient;
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onDexReady(ClassLoader classLoader) {
        this.b.getClass();
        Log.d("Post.init", "onDexReady:" + classLoader);
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onDownloadFinish(String str, File file) {
        this.b.getClass();
        Log.d("Post.init", "onDownloadFinish:" + file.getAbsolutePath());
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.POST_UPDATE_SUCCESS);
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onDownloadProgress(int i) {
        this.b.getClass();
        Log.d("Post.init", "onDownloadProgress:" + i);
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final boolean onDownloadStart(String str, U4Engine.IDownloadHandle iDownloadHandle) {
        boolean zOnDownloadStart;
        U4Engine.InitializerClient initializerClient = this.a;
        if (initializerClient != null) {
            v0 v0Var = this.b.j;
            zOnDownloadStart = initializerClient.onDownloadStart(v0Var.h, v0Var.i);
        } else {
            zOnDownloadStart = true;
        }
        if (zOnDownloadStart) {
            com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.POST_UPDATE_START);
        }
        return zOnDownloadStart;
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onExtractFinish(File file) {
        this.b.getClass();
        Log.d("Post.init", "onExtractFinish");
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final boolean onExtractStart(File file, File file2) {
        this.b.getClass();
        Log.d("Post.init", "onExtractStart:" + file2.getAbsolutePath());
        return true;
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onFailed(IRunningCoreInfo iRunningCoreInfo) {
        this.b.getClass();
        Log.d("Post.init", "onFailed:" + iRunningCoreInfo.toString());
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
        this.b.getClass();
        Log.d("Post.init", "onInitStart:" + iRunningCoreInfo.toString());
    }

    @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
    public final void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
        this.b.getClass();
        Log.d("Post.init", "onSuccess:" + iRunningCoreInfo.toString());
    }
}
