package com.taobao.android.abilitykit.ability.view;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AlertDialog {
    private static final String TAG = "AlertDialog";
    private Activity activity;
    private android.app.AlertDialog mDialog;

    public AlertDialog(Activity activity, IAlertResultListener iAlertResultListener, String str, String str2, String str3, String str4) {
        createDialog(activity, iAlertResultListener, str, str2, str3, str4);
    }

    @TargetApi(11)
    private static android.app.AlertDialog.Builder createAlertDialogBuilder(String str, String str2, String str3, Context context) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(context, 3);
        if (!TextUtils.isEmpty(str)) {
            builder.setTitle(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            builder.setMessage(str2);
        }
        return builder;
    }

    private void createDialog(Activity activity, final IAlertResultListener iAlertResultListener, String str, String str2, String str3, String str4) {
        if (activity == null || TextUtils.isEmpty(str2)) {
            return;
        }
        this.activity = activity;
        String string = activity.getString(2131886809);
        android.app.AlertDialog.Builder builderCreateAlertDialogBuilder = createAlertDialogBuilder(str, str2, str3, activity);
        if (!TextUtils.isEmpty(str3)) {
            builderCreateAlertDialogBuilder.setNegativeButton(str3, new DialogInterface.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i12) {
                    IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                    if (iAlertResultListener2 != null) {
                        iAlertResultListener2.onResult(false);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = string;
        }
        builderCreateAlertDialogBuilder.setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i12) {
                IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                if (iAlertResultListener2 != null) {
                    iAlertResultListener2.onResult(true);
                }
            }
        }).setCancelable(!TextUtils.isEmpty(str3)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                if (iAlertResultListener2 != null) {
                    iAlertResultListener2.onResult(false);
                }
            }
        });
        this.mDialog = builderCreateAlertDialogBuilder.create();
    }

    public void setBtnTextColor(String str, String str2) {
        int color;
        if (this.mDialog != null) {
            int color2 = 0;
            if (!TextUtils.isEmpty(str)) {
                try {
                    color = Color.parseColor(str);
                } catch (IllegalArgumentException unused) {
                    color = 0;
                }
                if (this.mDialog.getButton(-2) != null) {
                    this.mDialog.getButton(-2).setTextColor(color);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                color2 = Color.parseColor(str2);
            } catch (IllegalArgumentException unused2) {
            }
            if (this.mDialog.getButton(-1) != null) {
                this.mDialog.getButton(-1).setTextColor(color2);
            }
        }
    }

    public void show() {
        Activity activity;
        if (this.mDialog == null || (activity = this.activity) == null || activity.isFinishing()) {
            return;
        }
        this.mDialog.show();
    }
}
