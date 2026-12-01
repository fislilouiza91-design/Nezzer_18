package com.alibaba.felin.core.popup;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IcsListPopupWindow f9852a;

    public b(IcsListPopupWindow icsListPopupWindow) {
        this.f9852a = icsListPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        IcsListPopupWindow.a aVar;
        if (i10 == -1 || (aVar = this.f9852a.f9830d) == null) {
            return;
        }
        aVar.f9845a = false;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
