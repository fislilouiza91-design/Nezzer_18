package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class w implements xi1.f {
    public static final /* synthetic */ w a = new w();

    @Override // xi1.f
    public final xi1.g a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = a.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? xi1.j.e(bundle) : xi1.j.e(null);
    }
}
