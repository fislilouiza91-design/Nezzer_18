package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i extends AppCompatDialogFragment {
    public final void E2() {
        Object dialog = getDialog();
        if (dialog instanceof h) {
            boolean z = ((h) dialog).c().C;
        }
    }

    public void dismiss() {
        E2();
        super/*androidx.fragment.app.n*/.dismiss();
    }

    public void dismissAllowingStateLoss() {
        E2();
        super/*androidx.fragment.app.n*/.dismissAllowingStateLoss();
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        return new h(getContext(), getTheme());
    }
}
