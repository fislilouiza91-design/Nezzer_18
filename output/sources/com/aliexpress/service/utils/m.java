package com.aliexpress.service.utils;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Toast f39298a;

    public static void a(int i12, Context context) {
        try {
            Toast toast = f39298a;
            if (toast == null) {
                f39298a = Toast.makeText(context.getApplicationContext(), i12, 1);
            } else {
                toast.setText(i12);
            }
            f39298a.show();
        } catch (Exception unused) {
        }
    }

    public static void b(Context context, String str) {
        try {
            Toast toast = f39298a;
            if (toast == null) {
                f39298a = Toast.makeText(context.getApplicationContext(), str, 1);
            } else {
                toast.setText(str);
            }
            f39298a.show();
        } catch (Exception unused) {
        }
    }

    public static void c(int i12, Context context) {
        try {
            Toast toast = f39298a;
            if (toast == null) {
                f39298a = Toast.makeText(context.getApplicationContext(), i12, 0);
            } else {
                toast.setText(i12);
            }
            f39298a.show();
        } catch (Exception unused) {
        }
    }
}
