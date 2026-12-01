package com.google.android.material.bottomsheet;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends androidx.core.view.a {
    public final /* synthetic */ h a;

    public f(h hVar) {
        this.a = hVar;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, @NonNull w wVar) {
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        if (!this.a.e) {
            wVar.a.setDismissable(false);
        } else {
            wVar.a(1048576);
            wVar.a.setDismissable(true);
        }
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i == 1048576) {
            h hVar = this.a;
            if (hVar.e) {
                hVar.cancel();
                return true;
            }
        }
        return super.performAccessibilityAction(view, i, bundle);
    }
}
