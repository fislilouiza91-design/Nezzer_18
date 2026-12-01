package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.U4Engine;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends com.uc.webview.base.task.i {
    public final /* synthetic */ k f;

    public j(k kVar) {
        this.f = kVar;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        k kVar = this.f;
        com.uc.webview.base.zip.b bVar = new com.uc.webview.base.zip.b(kVar.a, kVar.f, kVar.g);
        if (bVar.d.b()) {
            k kVar2 = this.f;
            kVar2.getClass();
            Log.d("Setup.extract", "doExtraction exists, not need to extract");
            if (!kVar2.b()) {
                U4Engine.Extractor.Client client = kVar2.b;
                if (client != null) {
                    client.onFailed(kVar2.h);
                    return;
                }
                return;
            }
            kVar2.c = true;
            U4Engine.Extractor.Client client2 = kVar2.b;
            if (client2 != null) {
                client2.onExists(kVar2.f, kVar2.g);
                return;
            }
            return;
        }
        k kVar3 = this.f;
        Log.d("Setup.extract", "doExtraction start file: " + kVar3.f.getAbsolutePath() + ", outDir:" + kVar3.g.getAbsolutePath());
        U4Engine.Extractor.Client client3 = kVar3.b;
        if (client3 != null && !client3.onStart(kVar3.f, kVar3.g)) {
            Log.d("Setup.extract", "cannot extract internal");
            return;
        }
        HashMap map = PathUtils.a;
        synchronized ("lckdlb") {
            bVar.b();
        }
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "Setup.extract";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return StartupTimingKeys.EXTRACTOR;
    }
}
