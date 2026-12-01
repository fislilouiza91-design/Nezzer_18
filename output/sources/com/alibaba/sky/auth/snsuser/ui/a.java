package com.alibaba.sky.auth.snsuser.ui;

import com.alibaba.snsauth.user.interf.ISnsConfig;
import com.alibaba.snsauth.user.interf.configs.FacebookConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.AccessToken;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14885a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f14886b = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_sns_page", "enable_add_fragment_sync", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-635862123") ? ((Boolean) iSurgeon.surgeon$dispatch("-635862123", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_sns_login", "enable_user_messenger_contact", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    @Nullable
    public final ISnsConfig b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815687988")) {
            return (ISnsConfig) iSurgeon.surgeon$dispatch("-1815687988", new Object[]{this, str});
        }
        if (AccessToken.DEFAULT_GRAPH_DOMAIN.equals(str)) {
            return new FacebookConfig.b().c(a()).a();
        }
        return null;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "672700606") ? ((Boolean) iSurgeon.surgeon$dispatch("672700606", new Object[]{this})).booleanValue() : f14886b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728061419") ? ((Boolean) iSurgeon.surgeon$dispatch("-1728061419", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_sns_page", "enable_show_sns_page_exp", "false"));
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104644814")) {
            iSurgeon.surgeon$dispatch("2104644814", new Object[]{this});
        } else {
            a();
            d();
        }
    }
}
