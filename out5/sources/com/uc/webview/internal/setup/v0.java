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
    public boolean a;
    public int b;
    public Context c = null;
    public String[] d = null;
    public File e = null;
    public File f = null;
    public File g = null;
    public String h = null;
    public IDownloadHandle i = null;
    public int j = 0;

    public v0(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    public final void a() {
        if (this.j != 0) {
            return;
        }
        File file = this.e;
        if (file != null) {
            if (!file.exists()) {
                if (EnvInfo.a(this.c)) {
                    ErrorCode.INVALID_COMPRESSED_LIB.report();
                } else {
                    ErrorCode.UNSUPPORT_FOR_NOT_EXTRACT_NATIVE_LIBS.report();
                }
            }
            this.j = 2;
            return;
        }
        File file2 = this.g;
        if (file2 != null) {
            if ((!this.a && !PathUtils.getFileCoreDex(file2).exists()) || !PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file2)).exists()) {
                ErrorCode.INVALID_DECOMPRESSED_DIR.report();
            }
            this.j = 3;
            return;
        }
        if (!TextUtils.isEmpty(this.h)) {
            IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
            this.i = iDownloadHandleCreate;
            if (iDownloadHandleCreate == null) {
                ErrorCode.UPDATE_FEATURE_DISABLED.report();
            }
            this.j = 4;
            return;
        }
        if (EnvInfo.a(this.c)) {
            String strC = EnvInfo.c();
            if (!this.a || !PathUtils.getFileCoreLib(new File(strC)).exists()) {
                Log.e("SetupCfg", "invalid configs, so:" + PathUtils.getFileCoreLib(new File(strC)).getAbsolutePath() + "{\n" + toString() + "\n})");
            }
        }
        this.j = 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ thick:");
        sb.append(this.a);
        sb.append(", cpb:");
        sb.append(this.b);
        sb.append(", ctx:");
        sb.append(this.c);
        sb.append(", extractNativeLibs:");
        sb.append(EnvInfo.a(this.c));
        sb.append(", auth:");
        sb.append(Arrays.toString(this.d));
        sb.append(", lib:");
        File file = this.e;
        sb.append(file != null ? file.getAbsolutePath() : "");
        sb.append(", sdir:");
        File file2 = this.f;
        sb.append(file2 != null ? file2.getAbsolutePath() : "");
        sb.append(", ddir:");
        File file3 = this.g;
        sb.append(file3 != null ? file3.getAbsolutePath() : "");
        sb.append(", url:");
        sb.append(!TextUtils.isEmpty(this.h) ? this.h : "");
        sb.append(", dlh:");
        IDownloadHandle iDownloadHandle = this.i;
        return androidx.core.util.c.a(sb, " }", iDownloadHandle != null ? iDownloadHandle : "");
    }
}
