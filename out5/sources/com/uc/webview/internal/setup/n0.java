package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.export.extension.IUrlDownloader;
import com.uc.webview.export.extension.UCPlayer;
import com.uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n0 implements UCPlayer.Updater {
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public Context a;
    public String b;
    public UCPlayer.UpdaterClient c = null;
    public IUrlDownloader d = null;
    public IDownloadHandle e = null;

    public static void a(n0 n0Var, File file, UCKnownException e) {
        n0Var.getClass();
        if (e == null) {
            try {
                if (!new File(file, "libu3player.so").exists()) {
                    ErrorCode.UPDATE_MISSING_UCPLAYER_SO.report();
                }
            } catch (UCKnownException e2) {
                e = e2;
            } catch (Throwable th) {
                e = new UCKnownException(th);
            }
        }
        boolean z = e == null;
        StringBuilder sbA = sf.g.a("onFinished isSuccess:", ", mClient:", z);
        sbA.append(n0Var.c);
        Log.d("Setup.player", sbA.toString(), e);
        if (!z) {
            n0Var.c.onFailed(e);
            return;
        }
        String absolutePath = file.getAbsolutePath();
        Log.d("Setup.player", "updateLibPath:" + absolutePath);
        GlobalSettings.set(224, "so_dir: " + absolutePath);
        n0Var.c.onSuccess(file.getAbsolutePath());
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setClient(UCPlayer.UpdaterClient updaterClient) {
        this.c = updaterClient;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setContext(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setDownloader(IUrlDownloader iUrlDownloader) {
        this.d = iUrlDownloader;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setUrl(String str) {
        this.b = str;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final void start() {
        IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
        this.e = iDownloadHandleCreate;
        if (iDownloadHandleCreate == null) {
            Log.w("Setup.player", "update feature is disabled, please update u4sdk or choose other init type");
            ErrorCode.UPDATE_FEATURE_DISABLED.report();
        }
        if (f.getAndSet(true)) {
            ErrorCode.UPDATE_INIT_DUPLICATED.report();
        }
        if (TextUtils.isEmpty(this.b)) {
            ErrorCode.UPDATE_INVALID_URL.report();
        }
        l0 l0Var = new l0(this);
        l0Var.b = new k0(this);
        l0Var.a(0L);
    }
}
