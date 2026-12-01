package com.uc.webview.internal.setup;

import com.uc.webview.base.UCKnownException;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j0 extends U4Engine.Extractor.Client {
    public final /* synthetic */ n0 a;

    public j0(n0 n0Var) {
        this.a = n0Var;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onExists(File file, File file2) {
        n0.a(this.a, file2, null);
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onFailed(UCKnownException uCKnownException) {
        n0.a(this.a, null, uCKnownException);
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final boolean onStart(File file, File file2) {
        return true;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onSuccess(File file) {
        n0.a(this.a, file, null);
    }
}
