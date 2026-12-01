package com.aliexpress.sky.user.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f40180a = new i();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "557357189") ? (String) iSurgeon.surgeon$dispatch("557357189", new Object[]{this}) : "https://www.aliexpress.com/p/account-center2/account-management.html?_immersiveMode=true";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749570319") ? (String) iSurgeon.surgeon$dispatch("749570319", new Object[]{this}) : "https://accounts.aliexpress.com/user/company/forget_password_input_email.htm?isBuyer=true";
    }
}
