package com.aliexpress.module.global.payment.wallet.widget;

import android.content.Context;
import android.text.Editable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.global.payment.wallet.widget.a
    public final boolean b(@NotNull Context context, @Nullable Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044192297")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2044192297", new Object[]{this, context, editable})).booleanValue();
        }
        return editable == null || editable.length() == 0;
    }
}
