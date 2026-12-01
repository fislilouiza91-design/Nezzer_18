package com.alibaba.felin.core.popup;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IcsListPopupWindow f11961a;

    public b(IcsListPopupWindow icsListPopupWindow) {
        this.f11961a = icsListPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i12, long j12) {
        IcsListPopupWindow.a aVar;
        if (i12 == -1 || (aVar = this.f11961a.f11939d) == null) {
            return;
        }
        aVar.f11954a = false;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
