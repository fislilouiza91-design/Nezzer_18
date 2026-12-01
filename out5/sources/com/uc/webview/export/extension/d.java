package com.uc.webview.export.extension;

import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends U4Engine.Extractor.Client {
    public final /* synthetic */ File[] a;

    public d(File[] fileArr) {
        this.a = fileArr;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onExists(File file, File file2) {
        Log.i("jsi", "extract.exists: " + file.getPath() + ", " + file2.getPath());
        this.a[0] = file2;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onFailed(UCKnownException uCKnownException) {
        Log.e("jsi", "extract.failed:", uCKnownException);
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final boolean onStart(File file, File file2) {
        Log.i("jsi", "extract.start: " + file.getPath() + ", " + file2.getPath());
        return true;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onSuccess(File file) {
        Log.i("jsi", "extract.success: " + file.getPath());
        this.a[0] = file;
    }
}
