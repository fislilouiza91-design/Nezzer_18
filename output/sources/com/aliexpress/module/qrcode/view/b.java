package com.aliexpress.module.qrcode.view;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34954b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f34953a = i12;
        this.f34954b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f34954b;
        switch (this.f34953a) {
            case 0:
                int i12 = HistoryLayout.O;
                HistoryLayout historyLayout = (HistoryLayout) obj;
                historyLayout.d(historyLayout.getMeasuredHeight(), true);
                break;
            default:
                o80.e.d((o80.e) obj, view);
                break;
        }
    }
}
