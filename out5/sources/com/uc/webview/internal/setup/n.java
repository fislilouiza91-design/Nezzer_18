package com.uc.webview.internal.setup;

import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends U4Engine.Extractor.Client {
    public final /* synthetic */ t a;

    public n(t tVar) {
        this.a = tVar;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onExists(File file, File file2) {
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.EXTRACTOR_EXISTS);
        this.a.b();
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onFailed(UCKnownException uCKnownException) {
        com.uc.webview.base.timing.d.a(uCKnownException.errCode(), StartupTimingKeys.EXTRACTOR_FAILED_CODE);
        this.a.a(uCKnownException);
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final boolean onStart(File file, File file2) {
        t tVar = this.a;
        U4Engine.InitializerClient initializerClient = tVar.b;
        tVar.e = initializerClient != null ? initializerClient.onExtractStart(file, file2) : true;
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_ucbsExtractInter", String.valueOf(this.a.e)));
        return this.a.e;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
    public final void onSuccess(File file) {
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.EXTRACTOR_SUCCESS);
        U4Engine.InitializerClient initializerClient = this.a.b;
        if (initializerClient != null) {
            initializerClient.onExtractFinish(file);
        }
        this.a.b();
    }
}
