package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends e1.a<Intent, Pair<Integer, Intent>> {
    public final Intent a(Context context, Object obj) {
        Intent intent = (Intent) obj;
        kotlin.jvm.internal.i.f(intent, ProtocolConst.KEY_INPUT);
        return intent;
    }

    public final Object c(int i, Intent intent) {
        Pair pairCreate = Pair.create(Integer.valueOf(i), intent);
        kotlin.jvm.internal.i.e(pairCreate, "create(resultCode, intent)");
        return pairCreate;
    }
}
