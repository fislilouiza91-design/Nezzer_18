package com.uc.webview.internal.android;

import com.uc.webview.export.extension.RenderProcessGoneDetail;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends RenderProcessGoneDetail {
    public final /* synthetic */ android.webkit.RenderProcessGoneDetail a;

    public a0(android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        this.a = renderProcessGoneDetail;
    }

    @Override // com.uc.webview.export.extension.RenderProcessGoneDetail
    public final boolean didCrash() {
        return this.a.didCrash();
    }

    @Override // com.uc.webview.export.extension.RenderProcessGoneDetail
    public final int rendererPriorityAtExit() {
        return com.aliexpress.android.moduleaisku.ui.component.c.a(this.a);
    }
}
