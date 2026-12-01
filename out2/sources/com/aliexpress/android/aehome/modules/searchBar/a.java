package com.aliexpress.android.aehome.modules.searchBar;

import com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelScrollView;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b.a((SearchBarSnapshotController$scheduleSave$1) this.b);
                break;
            default:
                AiGuidePanelView.m483setupScrollArrow$lambda22$lambda21((AiGuidePanelScrollView) this.b);
                break;
        }
    }
}
