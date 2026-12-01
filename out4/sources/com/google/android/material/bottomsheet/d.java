package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements g0 {
    public final /* synthetic */ h a;

    public d(h hVar) {
        this.a = hVar;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        h hVar = this.a;
        h.b bVar = hVar.h;
        if (bVar != null) {
            hVar.a.P.remove(bVar);
        }
        h.b bVar2 = new h.b(hVar.d, windowInsetsCompat);
        hVar.h = bVar2;
        ArrayList<BottomSheetBehavior.d> arrayList = hVar.a.P;
        if (!arrayList.contains(bVar2)) {
            arrayList.add(bVar2);
        }
        return windowInsetsCompat;
    }
}
