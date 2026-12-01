package com.lazada.msg.ui.util;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799969080") ? ((Integer) iSurgeon.surgeon$dispatch("-1799969080", new Object[]{context, Float.valueOf(70.0f)})).intValue() : (int) ((70.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568521991")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1568521991", new Object[]{Integer.valueOf(i12)})).intValue();
        }
        return i12 == 11 ? 2131231722 : 2131231723;
    }

    public static int c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448337778")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-448337778", new Object[]{context})).intValue();
        }
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
            if (identifier <= 0) {
                identifier = 2131166024;
            }
            return context.getResources().getDimensionPixelSize(identifier);
        } catch (Exception unused) {
            return context.getResources().getDimensionPixelSize(2131166024);
        }
    }

    public static void d(MessageUrlImageView messageUrlImageView, String str, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182690032")) {
            ((Boolean) iSurgeon.surgeon$dispatch("182690032", new Object[]{messageUrlImageView, str, Integer.valueOf(i12), Integer.valueOf(i13)})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1384152876")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("1384152876", new Object[]{messageUrlImageView, str, Boolean.FALSE, Integer.valueOf(i12), Integer.valueOf(i13)})).getClass();
            return;
        }
        MessageLog.d("ImageViewUitl", "setImageUrl iv:", str);
        if (messageUrlImageView == null) {
            MessageLog.d("ImageViewUitl", "setImageUrl return false 1");
            return;
        }
        Object tag = messageUrlImageView.getTag(2131367165);
        String str2 = tag instanceof String ? (String) tag : "";
        if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
            MessageLog.d("ImageViewUitl", "setImageUrl return false 2");
            return;
        }
        if (i12 > 0) {
            messageUrlImageView.setPlaceHoldImageResId(i12);
        }
        if (i13 > 0) {
            messageUrlImageView.setErrorImageResId(i13);
        }
        messageUrlImageView.setImageUrl(str);
        messageUrlImageView.setTag(2131367165, str);
    }
}
