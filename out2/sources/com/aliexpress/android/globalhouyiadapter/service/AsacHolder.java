package com.aliexpress.android.globalhouyiadapter.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/AsacHolder;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, AsacHolder.ASAC, "Lkotlin/l;", "updateAsac", "(Ljava/lang/String;)V", "getAsac", "()Ljava/lang/String;", "ASAC", "Ljava/lang/String;", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AsacHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ASAC = "asac";

    @NotNull
    public static final AsacHolder INSTANCE = new AsacHolder();

    @Nullable
    private static String asac;

    private AsacHolder() {
    }

    @Nullable
    public final String getAsac() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1531637055") ? (String) iSurgeon.surgeon$dispatch("1531637055", new Object[]{this}) : asac;
    }

    public final void updateAsac(@Nullable String asac2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739719436")) {
            iSurgeon.surgeon$dispatch("739719436", new Object[]{this, asac2});
        } else {
            asac = asac2;
        }
    }
}
