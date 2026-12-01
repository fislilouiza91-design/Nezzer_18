package com.aliexpress.sky.user.util;

import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "666379260") ? (String) iSurgeon.surgeon$dispatch("666379260", new Object[]{str, str2}) : com.facebook.m.c("[", str, "]", str2);
    }

    public static void b(EditText editText, String str) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267169910")) {
            iSurgeon.surgeon$dispatch("-1267169910", new Object[]{editText, str});
            return;
        }
        if (editText != null) {
            try {
                if (editText.getContext() == null || (inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method")) == null) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            } catch (Exception e) {
                com.alibaba.aliexpress.painter.util.k.c(str, e.getMessage(), new Object[0]);
                dm.j.a("SkyUtil_hideSoftInputKeyBoard_error", e);
            }
        }
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026441226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1026441226", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && Pattern.compile("[+]{0,1}[0-9]{0,4}[-]{0,1}[0-9]{3,20}").matcher(str).matches();
    }

    public static boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861359378")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("861359378", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && Pattern.compile("[0-9]{3,20}").matcher(str).matches();
    }

    public static void e(@Nullable FragmentActivity fragmentActivity, @Nullable String str) {
        q61.h hVarH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562217712")) {
            iSurgeon.surgeon$dispatch("-1562217712", new Object[]{fragmentActivity, str, null});
        } else {
            if (fragmentActivity == null || (hVarH = com.aliexpress.sky.user.manager.c0.g().h()) == null) {
                return;
            }
            hVarH.k(fragmentActivity, str);
        }
    }

    public static String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982382110")) {
            return (String) iSurgeon.surgeon$dispatch("-982382110", new Object[]{str});
        }
        if (com.aliexpress.service.utils.x.c(str)) {
            return "";
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
