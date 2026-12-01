package com.google.android.material.datepicker;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends androidx.core.view.a {
    public final /* synthetic */ MaterialCalendar a;

    public j(MaterialCalendar materialCalendar) {
        this.a = materialCalendar;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, @NonNull v1.w wVar) {
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        MaterialCalendar materialCalendar = this.a;
        wVar.q(materialCalendar.k.getVisibility() == 0 ? materialCalendar.getString(2131889717) : materialCalendar.getString(2131889715));
    }
}
