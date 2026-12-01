package com.aliexpress.android.placeorder.ui.half;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements l61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l61.a
    public final void onLoginCancel(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487322644")) {
            iSurgeon.surgeon$dispatch("487322644", new Object[]{this, null});
        }
    }

    @Override // l61.a
    public final void onLoginSuccess(@Nullable LoginInfo loginInfo, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586747592")) {
            iSurgeon.surgeon$dispatch("1586747592", new Object[]{this, loginInfo, null});
        }
    }
}
