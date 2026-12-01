package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends e1.a<Intent, Pair<Integer, Intent>> {
    @Override // e1.a
    public final Intent a(Context context, Intent intent) {
        Intent input = intent;
        kotlin.jvm.internal.i.f(input, "input");
        return input;
    }

    @Override // e1.a
    public final Pair<Integer, Intent> c(int i12, Intent intent) {
        Pair<Integer, Intent> pairCreate = Pair.create(Integer.valueOf(i12), intent);
        kotlin.jvm.internal.i.e(pairCreate, "create(resultCode, intent)");
        return pairCreate;
    }
}
