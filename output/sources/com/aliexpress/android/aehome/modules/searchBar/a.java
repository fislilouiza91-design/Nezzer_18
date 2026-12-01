package com.aliexpress.android.aehome.modules.searchBar;

import com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelScrollView;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17829b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f17828a = i12;
        this.f17829b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17828a) {
            case 0:
                b.a((SearchBarSnapshotController$scheduleSave$1) this.f17829b);
                break;
            default:
                AiGuidePanelView.m41setupScrollArrow$lambda22$lambda21((AiGuidePanelScrollView) this.f17829b);
                break;
        }
    }
}
