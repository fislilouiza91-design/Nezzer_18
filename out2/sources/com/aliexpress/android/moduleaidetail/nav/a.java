package com.aliexpress.android.moduleaidetail.nav;

import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable Intent intent) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476662814")) {
            iSurgeon.surgeon$dispatch("-476662814", new Object[]{this, intent});
            return;
        }
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        String strC = (data == null || (string = data.toString()) == null) ? null : f.a.c(string, z.a.J0());
        if (strC != null) {
            intent.putExtra("productId", strC);
        }
    }
}
