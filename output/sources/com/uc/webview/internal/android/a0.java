package com.uc.webview.internal.android;

import com.uc.webview.export.extension.RenderProcessGoneDetail;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends RenderProcessGoneDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.webkit.RenderProcessGoneDetail f49364a;

    public a0(android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f49364a = renderProcessGoneDetail;
    }

    @Override // com.uc.webview.export.extension.RenderProcessGoneDetail
    public final boolean didCrash() {
        return this.f49364a.didCrash();
    }

    @Override // com.uc.webview.export.extension.RenderProcessGoneDetail
    public final int rendererPriorityAtExit() {
        return this.f49364a.rendererPriorityAtExit();
    }
}
