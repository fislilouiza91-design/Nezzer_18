package com.alibaba.global.payment.sdk.util;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.ut.device.UTDevice;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f11177a;

    public static String a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790353393")) {
            return (String) iSurgeon.surgeon$dispatch("1790353393", new Object[]{context});
        }
        String strB = b(context);
        UUID uuidRandomUUID = UUID.randomUUID();
        UUID uuidRandomUUID2 = UUID.randomUUID();
        UUID uuidRandomUUID3 = UUID.randomUUID();
        StringBuilder sbA = m0.b.a(strB);
        sbA.append(uuidRandomUUID.toString());
        sbA.append(uuidRandomUUID2.toString());
        sbA.append(uuidRandomUUID3.toString());
        return UUID.nameUUIDFromBytes(sbA.toString().getBytes()).toString();
    }

    public static String b(Context context) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313252765")) {
            return (String) iSurgeon.surgeon$dispatch("313252765", new Object[]{context});
        }
        if (f11177a == null) {
            synchronized (w.class) {
                if (f11177a == null) {
                    try {
                        string = UTDevice.getUtdid(context);
                    } catch (Exception e10) {
                        UnifyLog.e(CodeInputView.EMPTY_TEXT, new String[]{e10.getMessage()});
                        string = null;
                    }
                    if (string == null) {
                        string = UUID.randomUUID().toString();
                    }
                    f11177a = string;
                }
            }
        }
        return f11177a;
    }
}
