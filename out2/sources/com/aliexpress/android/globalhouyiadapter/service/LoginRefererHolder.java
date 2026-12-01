package com.aliexpress.android.globalhouyiadapter.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/LoginRefererHolder;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, LoginRefererHolder.LOGIN_REFERER, "preloadExtParam", "Lkotlin/l;", "updateLoginRefererAndPreloadExtParam", "(Ljava/lang/String;Ljava/lang/String;)V", "setLoginReferer", "(Ljava/lang/String;)V", "setPreloadExtParam", "getLoginReferer", "()Ljava/lang/String;", "getPreloadExtParam", "LOGIN_REFERER", "Ljava/lang/String;", "PRELOAD_EXT_PARAM", "EXT_PARAM", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LoginRefererHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EXT_PARAM = "ext";

    @NotNull
    public static final LoginRefererHolder INSTANCE = new LoginRefererHolder();

    @NotNull
    public static final String LOGIN_REFERER = "loginReferer";

    @NotNull
    public static final String PRELOAD_EXT_PARAM = "preLoadExtParam";

    @Nullable
    private static String loginReferer;

    @Nullable
    private static String preloadExtParam;

    private LoginRefererHolder() {
    }

    @Nullable
    public final String getLoginReferer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1309711423") ? (String) iSurgeon.surgeon$dispatch("1309711423", new Object[]{this}) : loginReferer;
    }

    @Nullable
    public final String getPreloadExtParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "265234544") ? (String) iSurgeon.surgeon$dispatch("265234544", new Object[]{this}) : preloadExtParam;
    }

    public final void setLoginReferer(@Nullable String loginReferer2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950737793")) {
            iSurgeon.surgeon$dispatch("-1950737793", new Object[]{this, loginReferer2});
        } else {
            loginReferer = loginReferer2;
        }
    }

    public final void setPreloadExtParam(@Nullable String preloadExtParam2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85850362")) {
            iSurgeon.surgeon$dispatch("-85850362", new Object[]{this, preloadExtParam2});
        } else {
            preloadExtParam = preloadExtParam2;
        }
    }

    public final void updateLoginRefererAndPreloadExtParam(@Nullable String loginReferer2, @Nullable String preloadExtParam2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584319976")) {
            iSurgeon.surgeon$dispatch("-584319976", new Object[]{this, loginReferer2, preloadExtParam2});
        } else {
            loginReferer = loginReferer2;
            preloadExtParam = preloadExtParam2;
        }
    }
}
