package com.alibaba.snsauth.user.naver;

import android.app.Activity;
import android.content.Context;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import im.a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tm.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/alibaba/snsauth/user/naver/NaverUserPlugin;", "Lcom/alibaba/snsauth/user/interf/AbstractSnsUserPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, INoCaptchaComponent.errorCode, "errorDescription", "Lkotlin/l;", "onLoginFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "getPluginName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "initialize", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Lim/a;", "snsAuthCallback", "snsAuthLogin", "(Landroid/app/Activity;Lim/a;)V", "logout", "TAG", "Ljava/lang/String;", "mSnsAuthCallback", "Lim/a;", "mContext", "Landroid/content/Context;", "User_Naver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NaverUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String TAG = "NAVER_HELPER";

    @Nullable
    private Context mContext;

    @Nullable
    private a mSnsAuthCallback;

    private final void onLoginFailed(String errorCode, String errorDescription) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811231053")) {
            iSurgeon.surgeon$dispatch("1811231053", new Object[]{this, errorCode, errorDescription});
            return;
        }
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = "naver";
        try {
            snsAuthErrorInfo.err_code = Integer.parseInt(errorCode);
        } catch (Exception e) {
            b.c("naver_onLoginFailed", e);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errMsg", String.valueOf(errorDescription));
        linkedHashMap.put("errCode", errorCode);
        b.a("SNSSignInNaver_LoginError", linkedHashMap);
        a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    @NotNull
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "842456884") ? (String) iSurgeon.surgeon$dispatch("842456884", new Object[]{this}) : "naver";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63490958")) {
            iSurgeon.surgeon$dispatch("63490958", new Object[]{this, context});
            return;
        }
        super.initialize(context);
        if (context == null) {
            return;
        }
        rm.b bVar = rm.b.a;
        if (!bVar.b()) {
            System.out.println((Object) i.l(", isKoreaOnlyModuleInstalled: false", this.TAG));
            return;
        }
        rm.a aVarA = bVar.a();
        if (aVarA == null) {
            return;
        }
        aVarA.initApplication(context);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1628451904")) {
            iSurgeon.surgeon$dispatch("-1628451904", new Object[]{this});
            return;
        }
        super.logout();
        try {
            rm.a aVarA = rm.b.a.a();
            if (aVarA == null) {
                return;
            }
            aVarA.logout();
        } catch (Exception e) {
            b.c("naver_logout", e);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(@Nullable Activity activity, @Nullable a snsAuthCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716371431")) {
            iSurgeon.surgeon$dispatch("-716371431", new Object[]{this, activity, snsAuthCallback});
            return;
        }
        super.snsAuthLogin(activity, snsAuthCallback);
        this.mSnsAuthCallback = snsAuthCallback;
        this.mContext = activity;
        rm.b bVar = rm.b.a;
        if (bVar.b()) {
            rm.a aVarA = bVar.a();
            if (aVarA == null) {
                return;
            }
            aVarA.snsAuthLogin(activity, snsAuthCallback);
            return;
        }
        System.out.println((Object) i.l(", isKoreaOnlyModuleInstalled: false", this.TAG));
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = "naver";
        snsAuthErrorInfo.err_code = 101;
        snsAuthErrorInfo.err_msg = "Naver sdk not installed";
        onLoginFailed(String.valueOf(101), snsAuthErrorInfo.err_msg);
    }
}
