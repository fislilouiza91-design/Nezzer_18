package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class m extends androidx.fragment.app.n {
    public AlertDialog a;
    public DialogInterface.OnCancelListener b;

    @Nullable
    public AlertDialog c;

    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.c == null) {
            Context context = getContext();
            com.google.android.gms.common.internal.g.i(context);
            this.c = new AlertDialog.Builder(context).create();
        }
        return this.c;
    }
}
