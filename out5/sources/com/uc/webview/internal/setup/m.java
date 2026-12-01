package com.uc.webview.internal.setup;

import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.U4Engine;
import com.uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m extends IDownloadHandle.Client {
    public File a = null;
    public final /* synthetic */ String b;
    public final /* synthetic */ IDownloadHandle c;
    public final /* synthetic */ t d;

    public m(t tVar, String str, IDownloadHandle iDownloadHandle) {
        this.d = tVar;
        this.b = str;
        this.c = iDownloadHandle;
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onFailed(UCKnownException uCKnownException) {
        Log.w(this.d.h(), "Download.onFailed:" + uCKnownException.errMsg());
        if (uCKnownException.errCode() == ErrorCode.UPDATE_DOWNLOAD_INTERRUPTED.code) {
            Log.w(this.d.h(), "Download.onInterrupted wait for restart");
        } else {
            com.uc.webview.base.timing.d.a(uCKnownException.errCode(), StartupTimingKeys.UPDATE_FAILED_CODE);
            this.d.a(uCKnownException);
        }
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final boolean onGetSizeInfo(String str, long j, long j2) {
        com.uc.webview.base.timing.d dVar = com.uc.webview.base.timing.a.a;
        dVar.mark(StartupTimingKeys.UPDATE_HEAD_VALIDITY);
        if (this.a == null) {
            this.a = com.uc.webview.base.io.h.a(new File(PathUtils.a(this.d.a().c), PathUtils.generateName(this.b, j, j2)));
            Log.d(this.d.h(), "downloadExtractDir:" + this.a.getAbsolutePath() + ", for url:" + this.b);
        }
        File file = this.a;
        HashMap map = PathUtils.a;
        File file2 = new File(file, com.uc.webview.base.io.f.a(".unz", "_s"));
        File file3 = new File(file, com.uc.webview.base.io.f.a(".unz", "_f"));
        if (file2.exists() || !file3.exists()) {
            return true;
        }
        dVar.mark(StartupTimingKeys.UPDATE_EXISTS);
        this.d.a().f = file;
        File fileA = d1.a.a(this.d.a().c, false);
        if (fileA == null || !fileA.equals(file)) {
            Log.d(this.d.h(), "Download.onGetSizeInfo:u4 exists but new");
            this.d.d.a(null, file);
            this.d.b();
        } else {
            Log.d(this.d.h(), "Download.onGetSizeInfo:u4 exists");
        }
        return false;
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onProgress(int i) {
        U4Engine.InitializerClient initializerClient = this.d.b;
        if (initializerClient != null) {
            initializerClient.onDownloadProgress(i);
        }
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final boolean onStart(String str) {
        Log.d(this.d.h(), "Download.onStart:" + str);
        U4Engine.InitializerClient initializerClient = this.d.b;
        boolean zOnDownloadStart = initializerClient != null ? initializerClient.onDownloadStart(this.b, this.c) : true;
        if (zOnDownloadStart) {
            com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.UPDATE_START);
        }
        return zOnDownloadStart;
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onSuccess(File file, long j, long j2) {
        if (this.a == null) {
            this.a = com.uc.webview.base.io.h.a(new File(PathUtils.a(this.d.a().c), PathUtils.generateName(this.b, j, j2)));
            Log.d(this.d.h(), "downloadExtractDir:" + this.a.getAbsolutePath() + ", for url:" + this.b);
        }
        File file2 = this.a;
        Log.d(this.d.h(), "Download.onSuccess:" + file.getAbsolutePath() + ", extractDir:" + file2.getAbsolutePath());
        U4Engine.InitializerClient initializerClient = this.d.b;
        if (initializerClient != null) {
            initializerClient.onDownloadFinish(this.b, file);
        }
        this.d.a().e = file;
        this.d.a().f = file2;
        this.d.d.a(file, file2);
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.UPDATE_SUCCESS);
        this.d.d();
    }
}
