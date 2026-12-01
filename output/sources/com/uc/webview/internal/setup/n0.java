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

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f49723f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f49724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UCPlayer.UpdaterClient f49726c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IUrlDownloader f49727d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IDownloadHandle f49728e = null;

    public static void a(n0 n0Var, File file, UCKnownException e12) {
        n0Var.getClass();
        if (e12 == null) {
            try {
                if (!new File(file, "libu3player.so").exists()) {
                    ErrorCode.UPDATE_MISSING_UCPLAYER_SO.report();
                }
            } catch (UCKnownException e13) {
                e12 = e13;
            } catch (Throwable th2) {
                e12 = new UCKnownException(th2);
            }
        }
        boolean z12 = e12 == null;
        StringBuilder sbA = sf.g.a("onFinished isSuccess:", ", mClient:", z12);
        sbA.append(n0Var.f49726c);
        Log.d("Setup.player", sbA.toString(), e12);
        if (!z12) {
            n0Var.f49726c.onFailed(e12);
            return;
        }
        String absolutePath = file.getAbsolutePath();
        Log.d("Setup.player", "updateLibPath:" + absolutePath);
        GlobalSettings.set(224, "so_dir: " + absolutePath);
        n0Var.f49726c.onSuccess(file.getAbsolutePath());
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setClient(UCPlayer.UpdaterClient updaterClient) {
        this.f49726c = updaterClient;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setContext(Context context) {
        this.f49724a = context != null ? context.getApplicationContext() : null;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setDownloader(IUrlDownloader iUrlDownloader) {
        this.f49727d = iUrlDownloader;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setUrl(String str) {
        this.f49725b = str;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final void start() {
        IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
        this.f49728e = iDownloadHandleCreate;
        if (iDownloadHandleCreate == null) {
            Log.w("Setup.player", "update feature is disabled, please update u4sdk or choose other init type");
            ErrorCode.UPDATE_FEATURE_DISABLED.report();
        }
        if (f49723f.getAndSet(true)) {
            ErrorCode.UPDATE_INIT_DUPLICATED.report();
        }
        if (TextUtils.isEmpty(this.f49725b)) {
            ErrorCode.UPDATE_INVALID_URL.report();
        }
        l0 l0Var = new l0(this);
        l0Var.f49253b = new k0(this);
        l0Var.a(0L);
    }
}
