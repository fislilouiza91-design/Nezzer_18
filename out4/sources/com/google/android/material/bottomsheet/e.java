package com.google.android.material.bottomsheet;

import android.R;
import android.content.res.TypedArray;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements View.OnClickListener {
    public final /* synthetic */ h a;

    public e(h hVar) {
        this.a = hVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.h] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ?? r4 = this.a;
        if (r4.e && r4.isShowing()) {
            if (!r4.g) {
                TypedArray typedArrayObtainStyledAttributes = r4.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                r4.f = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
                r4.g = true;
            }
            if (r4.f) {
                r4.cancel();
            }
        }
    }
}
