package com.google.android.gms.fido.fido2.api.common;

import android.taobao.windvane.extra.uc.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzax extends Exception {
    public zzax(String str) {
        super(i.b("User verification requirement ", str, " not supported"));
    }
}
