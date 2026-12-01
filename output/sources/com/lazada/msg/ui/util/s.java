package com.lazada.msg.ui.util;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235900371")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-235900371", new Object[0])).booleanValue();
        }
        return true;
    }

    public static Intent b(@NonNull Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496489344")) {
            return (Intent) iSurgeon.surgeon$dispatch("-1496489344", new Object[]{intent});
        }
        Intent intent2 = new Intent("com.alibaba.aliexpresshd.intent.action.im.notification_dispatcher");
        intent2.setPackage("com.alibaba.aliexpresshd");
        intent2.addCategory("android.intent.category.DEFAULT");
        intent2.putExtra("key_original_intent_broadcast", intent);
        intent2.setFlags(335544320);
        return intent2;
    }
}
