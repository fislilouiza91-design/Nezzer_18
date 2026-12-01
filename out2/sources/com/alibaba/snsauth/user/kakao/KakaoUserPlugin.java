package com.alibaba.snsauth.user.kakao;

import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.b;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import im.a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/alibaba/snsauth/user/kakao/KakaoUserPlugin;", "Lcom/alibaba/snsauth/user/interf/AbstractSnsUserPlugin;", "<init>", "()V", "Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;", "authErrorInfo", "Lkotlin/l;", "loginFailedAction", "(Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;)V", InitSecurityBridge.BLANK_STRING, "getPluginName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "initialize", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Lim/a;", "snsAuthCallback", "snsAuthLogin", "(Landroid/app/Activity;Lim/a;)V", "logout", "TAG", "Ljava/lang/String;", "mSnsAuthCallback", "Lim/a;", "SNS_SDK_CONFIG", "KAKAO_RAISE_APP", "kakao_raise_app", "loginType", "mContext", "Landroid/content/Context;", "User_Kakao_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KakaoUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String kakao_raise_app;

    @Nullable
    private Context mContext;

    @Nullable
    private a mSnsAuthCallback;

    @NotNull
    private final String TAG = "KAKAO_HELPER";

    @NotNull
    private final String SNS_SDK_CONFIG = "sns_sdk_config";

    @NotNull
    private final String KAKAO_RAISE_APP = "kakao_raise_app";

    @NotNull
    private String loginType = "unknown";

    public KakaoUserPlugin() {
        this.kakao_raise_app = "true";
        this.kakao_raise_app = b.a("sns_sdk_config", "kakao_raise_app", "true", "getInstance().getConfig(… KAKAO_RAISE_APP, \"true\")");
    }

    private final void loginFailedAction(SnsAuthErrorInfo authErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280154938")) {
            iSurgeon.surgeon$dispatch("1280154938", new Object[]{this, authErrorInfo});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("loginType", this.loginType);
        String str = authErrorInfo.err_msg;
        i.e(str, "authErrorInfo.err_msg");
        linkedHashMap.put("errMsg", str);
        linkedHashMap.put("errCode", String.valueOf(authErrorInfo.err_code));
        linkedHashMap.put("errorType", "loginError");
        tm.b.a("SNSSignInKakao_LoginError", linkedHashMap);
        a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(authErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    @NotNull
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34621490") ? (String) iSurgeon.surgeon$dispatch("-34621490", new Object[]{this}) : "kakao";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(@Nullable Context context) {
        pm.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755398964")) {
            iSurgeon.surgeon$dispatch("1755398964", new Object[]{this, context});
            return;
        }
        pm.b bVar = pm.b.a;
        if (!bVar.b()) {
            System.out.println((Object) i.l(", isKoreaOnlyModuleInstalled: false", this.TAG));
            return;
        }
        super.initialize(context);
        if (context == null || (aVarA = bVar.a()) == null) {
            return;
        }
        aVarA.initApplication(context);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246656422")) {
            iSurgeon.surgeon$dispatch("-246656422", new Object[]{this});
            return;
        }
        super.logout();
        try {
            pm.a aVarA = pm.b.a.a();
            if (aVarA == null) {
                return;
            }
            aVarA.logout();
        } catch (Exception e) {
            tm.b.c("KakaoUserPlugin_logout", e);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(@Nullable Activity activity, @Nullable a snsAuthCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863244979")) {
            iSurgeon.surgeon$dispatch("863244979", new Object[]{this, activity, snsAuthCallback});
            return;
        }
        super.snsAuthLogin(activity, snsAuthCallback);
        this.mSnsAuthCallback = snsAuthCallback;
        this.mContext = activity;
        pm.b bVar = pm.b.a;
        if (bVar.b()) {
            pm.a aVarA = bVar.a();
            if (aVarA == null) {
                return;
            }
            aVarA.snsAuthLogin(activity, snsAuthCallback);
            return;
        }
        System.out.println((Object) i.l(", isKoreaOnlyModuleInstalled: false", this.TAG));
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = "kakao";
        snsAuthErrorInfo.err_code = 101;
        snsAuthErrorInfo.err_msg = "Kakao sdk not installed";
        loginFailedAction(snsAuthErrorInfo);
    }
}
