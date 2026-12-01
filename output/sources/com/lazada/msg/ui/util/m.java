package com.lazada.msg.ui.util;

import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Application application, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069323550")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1069323550", new Object[]{application, "AEIM", str})).getClass();
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) application.getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText("AEIM", str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
    }
}
