package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f49787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f49789c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f49790d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f49791e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f49792f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f49793g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f49794h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IDownloadHandle f49795i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f49796j = 0;

    public v0(int i12, boolean z12) {
        this.f49787a = z12;
        this.f49788b = i12;
    }

    public final void a() {
        if (this.f49796j != 0) {
            return;
        }
        File file = this.f49791e;
        if (file != null) {
            if (!file.exists()) {
                if (EnvInfo.a(this.f49789c)) {
                    ErrorCode.INVALID_COMPRESSED_LIB.report();
                } else {
                    ErrorCode.UNSUPPORT_FOR_NOT_EXTRACT_NATIVE_LIBS.report();
                }
            }
            this.f49796j = 2;
            return;
        }
        File file2 = this.f49793g;
        if (file2 != null) {
            if ((!this.f49787a && !PathUtils.getFileCoreDex(file2).exists()) || !PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file2)).exists()) {
                ErrorCode.INVALID_DECOMPRESSED_DIR.report();
            }
            this.f49796j = 3;
            return;
        }
        if (!TextUtils.isEmpty(this.f49794h)) {
            IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
            this.f49795i = iDownloadHandleCreate;
            if (iDownloadHandleCreate == null) {
                ErrorCode.UPDATE_FEATURE_DISABLED.report();
            }
            this.f49796j = 4;
            return;
        }
        if (EnvInfo.a(this.f49789c)) {
            String strC = EnvInfo.c();
            if (!this.f49787a || !PathUtils.getFileCoreLib(new File(strC)).exists()) {
                Log.e("SetupCfg", "invalid configs, so:" + PathUtils.getFileCoreLib(new File(strC)).getAbsolutePath() + "{\n" + toString() + "\n})");
            }
        }
        this.f49796j = 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{ thick:");
        sb2.append(this.f49787a);
        sb2.append(", cpb:");
        sb2.append(this.f49788b);
        sb2.append(", ctx:");
        sb2.append(this.f49789c);
        sb2.append(", extractNativeLibs:");
        sb2.append(EnvInfo.a(this.f49789c));
        sb2.append(", auth:");
        sb2.append(Arrays.toString(this.f49790d));
        sb2.append(", lib:");
        File file = this.f49791e;
        sb2.append(file != null ? file.getAbsolutePath() : "");
        sb2.append(", sdir:");
        File file2 = this.f49792f;
        sb2.append(file2 != null ? file2.getAbsolutePath() : "");
        sb2.append(", ddir:");
        File file3 = this.f49793g;
        sb2.append(file3 != null ? file3.getAbsolutePath() : "");
        sb2.append(", url:");
        sb2.append(!TextUtils.isEmpty(this.f49794h) ? this.f49794h : "");
        sb2.append(", dlh:");
        IDownloadHandle iDownloadHandle = this.f49795i;
        return androidx.core.util.c.a(sb2, " }", iDownloadHandle != null ? iDownloadHandle : "");
    }
}
