package com.aliexpress.sky.user.util;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SkyToastUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum ToastType {
        INFO("toast_info"),
        ERROR("toast_error"),
        FATAL("toast_fatal");

        String iconName;

        ToastType(String str) {
            this.iconName = str;
        }

        public String getIconName() {
            return this.iconName;
        }
    }

    public static void a(Activity activity, String str, ToastType toastType, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1217423382")) {
            iSurgeon.surgeon$dispatch("1217423382", new Object[]{activity, str, toastType, Integer.valueOf(i)});
        } else {
            if (TextUtils.isEmpty(str) || activity == null) {
                return;
            }
            Toast.makeText(activity.getApplicationContext(), str, i).show();
        }
    }

    public static void b(Activity activity, int i, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214611246")) {
            iSurgeon.surgeon$dispatch("1214611246", new Object[]{activity, Integer.valueOf(i), toastType});
        } else {
            a(activity, activity.getResources().getString(i), toastType, 1);
        }
    }

    public static void c(FragmentActivity fragmentActivity, String str, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121853111")) {
            iSurgeon.surgeon$dispatch("-2121853111", new Object[]{fragmentActivity, str, toastType});
        } else {
            a(fragmentActivity, str, toastType, 0);
        }
    }
}
