package com.google.android.material.internal;

import android.view.ViewGroup;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(18)
public final class p {
    public final ViewOverlay a;

    public p(@NonNull ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }
}
