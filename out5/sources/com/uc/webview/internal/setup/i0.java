package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.U4Engine;
import com.uc.webview.export.extension.UCPlayer;
import com.uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 extends IDownloadHandle.Client {
    public File a = null;
    public final /* synthetic */ n0 b;

    public i0(n0 n0Var) {
        this.b = n0Var;
    }

    public final File a(long j, long j2) {
        if (this.a == null) {
            File file = new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(this.b.a), "player")), PathUtils.generateName(this.b.b, j, j2));
            this.a = file;
            com.uc.webview.base.io.h.a(file);
            Log.d("Setup.player", "downloadExtractDir:" + this.a.getAbsolutePath() + ", for url:" + this.b.b);
        }
        return this.a;
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onFailed(UCKnownException uCKnownException) {
        Log.w("Setup.player", "Download.onFailed:" + uCKnownException.errMsg());
        n0.a(this.b, null, uCKnownException);
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final boolean onGetSizeInfo(String str, long j, long j2) {
        File fileA = a(j, j2);
        HashMap map = PathUtils.a;
        File file = new File(fileA, com.uc.webview.base.io.f.a(".unz", "_s"));
        File file2 = new File(fileA, com.uc.webview.base.io.f.a(".unz", "_f"));
        if (file.exists() || !file2.exists()) {
            Log.d("Setup.player", "Download.canReuse url is updated and need download");
            return true;
        }
        if (!new File(this.a, "libu3player.so").exists()) {
            return true;
        }
        Log.d("Setup.player", "Download.onGetSizeInfo:u4 exists");
        n0.a(this.b, this.a, null);
        return false;
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onProgress(int i) {
        UCPlayer.UpdaterClient updaterClient = this.b.c;
        if (updaterClient != null) {
            updaterClient.onDownloadProgress(i);
        }
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final boolean onStart(String str) {
        Log.d("Setup.player", "Download.onStart:" + str);
        n0 n0Var = this.b;
        UCPlayer.UpdaterClient updaterClient = n0Var.c;
        if (updaterClient == null) {
            return true;
        }
        return updaterClient.onDownloadStart(n0Var.b, n0Var.e);
    }

    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
    public final void onSuccess(File file, long j, long j2) {
        File fileA = a(j, j2);
        Log.d("Setup.player", "Download.onSuccess:" + file.getAbsolutePath() + ", extractDir:" + fileA.getAbsolutePath());
        n0 n0Var = this.b;
        UCPlayer.UpdaterClient updaterClient = n0Var.c;
        if (updaterClient != null) {
            updaterClient.onDownloadFinish(n0Var.b, file);
        }
        n0 n0Var2 = this.b;
        n0Var2.getClass();
        U4Engine.createExtractor().setContext(n0Var2.a).setCompressedFile(file).setSpecifiedDir(fileA).setClient(new j0(n0Var2)).start();
    }
}
