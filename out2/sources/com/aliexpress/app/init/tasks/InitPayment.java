package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.securesignature.SecureSignatureDefine;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.iap.ac.android.common.rpc.RPCProxyHost;
import com.iap.ac.android.common.rpc.RpcAppInfo;
import com.iap.ac.android.common.rpc.RpcRequest;
import com.iap.ac.android.common.rpc.interfaces.FacadeInvoker;
import com.iap.ac.android.common.rpc.interfaces.RpcInterceptor;
import com.iap.ac.android.common.rpc.interfaces.SignRpcRequestPlugin;
import com.iap.ac.android.common.rpc.model.RpcExceptionInterceptResult;
import com.iap.ac.android.rpc.RpcProxyImpl;
import com.iap.ac.android.rpccommon.model.domain.request.BaseRpcRequest;
import com.iap.ac.android.rpccommon.model.facade.MobileEnvInfo;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.SecurityGuardParamContext;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitPayment;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Lcom/iap/ac/android/common/rpc/RpcAppInfo;", "getRpcAppInfoFromEnv", "()Lcom/iap/ac/android/common/rpc/RpcAppInfo;", InitSecurityBridge.BLANK_STRING, "isPre", "()Z", "Lcom/iap/ac/android/rpccommon/model/facade/MobileEnvInfo;", "generateMobileEnvInfo", "()Lcom/iap/ac/android/rpccommon/model/facade/MobileEnvInfo;", "Landroid/app/Application;", "application", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitPayment extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String BIZ_CODE = "AE";

    @NotNull
    public static final String RPC_BR_GW_PROD = "https://imgs-br-global.alipay.com/imgw.htm";

    @NotNull
    public static final String RPC_GW_PRE = "https://imgs-pre.alipay.com/imgw.htm";

    @NotNull
    public static final String RPC_GW_PROD = "https://imgs-eu-global.alipay.com/imgw.htm";

    @NotNull
    public static final String TAG = "InitPayment";

    @NotNull
    public static final String WALLET_APP_ID = "ALIPAY_WALLET_EU";

    @Nullable
    private Context context;

    public static final class b implements SignRpcRequestPlugin {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;

        public b(Application application) {
            this.a = application;
        }

        public final String signRequest(RpcAppInfo rpcAppInfo, String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-5798985")) {
                return (String) iSurgeon.surgeon$dispatch("-5798985", new Object[]{this, rpcAppInfo, str, map});
            }
            kotlin.jvm.internal.i.f(rpcAppInfo, "rpcAppInfo");
            kotlin.jvm.internal.i.f(str, "body");
            kotlin.jvm.internal.i.f(map, "p2");
            try {
                ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(this.a).getSecureSignatureComp();
                kotlin.jvm.internal.i.e(secureSignatureComp, "getSecureSignatureComp(...)");
                HashMap map2 = new HashMap();
                map2.put(SecureSignatureDefine.OPEN_KEY_SIGN_INPUT, str);
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.requestType = 0;
                securityGuardParamContext.appKey = rpcAppInfo.appKey;
                securityGuardParamContext.paramMap = map2;
                String strSignRequest = secureSignatureComp.signRequest(securityGuardParamContext);
                kotlin.jvm.internal.i.e(strSignRequest, "signRequest(...)");
                if (TextUtils.isEmpty(strSignRequest)) {
                    throw new Exception("signature result is empty");
                }
                com.aliexpress.service.utils.l.a(InitPayment.TAG, "signRequest success: ".concat(strSignRequest), new Object[0]);
                return strSignRequest;
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.b(InitPayment.TAG, "signRequest error: ", th, new Object[0]);
                return null;
            }
        }
    }

    public static final class c implements RpcInterceptor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final Object onAfterReceive(RpcRequest rpcRequest, Object obj, FacadeInvoker facadeInvoker, Method method) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1958060499")) {
                return iSurgeon.surgeon$dispatch("1958060499", new Object[]{this, rpcRequest, obj, facadeInvoker, method});
            }
            kotlin.jvm.internal.i.f(rpcRequest, "p0");
            return null;
        }

        public final void onBeforeSend(RpcRequest rpcRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1496234813")) {
                iSurgeon.surgeon$dispatch("1496234813", new Object[]{this, rpcRequest});
                return;
            }
            kotlin.jvm.internal.i.f(rpcRequest, "rpcRequest");
            Object obj = rpcRequest.request;
            if (obj instanceof BaseRpcRequest) {
                kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type com.iap.ac.android.rpccommon.model.domain.request.BaseRpcRequest");
                ((BaseRpcRequest) obj).envInfo = InitPayment.this.generateMobileEnvInfo();
            }
        }

        public final RpcExceptionInterceptResult onExceptionOccurred(RpcRequest rpcRequest, Throwable th, FacadeInvoker facadeInvoker, Method method) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-92449261")) {
                return (RpcExceptionInterceptResult) iSurgeon.surgeon$dispatch("-92449261", new Object[]{this, rpcRequest, th, facadeInvoker, method});
            }
            kotlin.jvm.internal.i.f(rpcRequest, "p0");
            kotlin.jvm.internal.i.f(th, "p1");
            return null;
        }
    }

    public InitPayment() {
        super(TAG);
        shouldRunImmediately(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileEnvInfo generateMobileEnvInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453269706")) {
            return (MobileEnvInfo) iSurgeon.surgeon$dispatch("-1453269706", new Object[]{this});
        }
        MobileEnvInfo mobileEnvInfo = new MobileEnvInfo();
        mobileEnvInfo.tokenId = InitSecurityBridge.BLANK_STRING;
        mobileEnvInfo.clientIp = InitSecurityBridge.BLANK_STRING;
        mobileEnvInfo.terminalType = "APP";
        mobileEnvInfo.osType = "ANDROID";
        mobileEnvInfo.sourcePlatform = "AE_APP";
        mobileEnvInfo.osVersion = Build.VERSION.RELEASE;
        mobileEnvInfo.extendInfo = new HashMap();
        mobileEnvInfo.appVersion = "8.180.1";
        mobileEnvInfo.locale = LanguageUtil.getAppLanguage();
        return mobileEnvInfo;
    }

    private final RpcAppInfo getRpcAppInfoFromEnv() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844571048")) {
            return (RpcAppInfo) iSurgeon.surgeon$dispatch("844571048", new Object[]{this});
        }
        RpcAppInfo rpcAppInfo = new RpcAppInfo();
        rpcAppInfo.appId = WALLET_APP_ID;
        rpcAppInfo.appKey = "ALIPAY_WALLET_EU_ANDROID";
        rpcAppInfo.rpcGateWayUrl = isPre() ? RPC_GW_PRE : RPC_GW_PROD;
        rpcAppInfo.addHeader("workspaceId", isPre() ? "pre" : ManifestProperty.FetchType.DEFAULT);
        return rpcAppInfo;
    }

    private final boolean isPre() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1378742661") ? ((Boolean) iSurgeon.surgeon$dispatch("1378742661", new Object[]{this})).booleanValue() : ((za0.g) za0.k.d(za0.g.class)).n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$1(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728960763")) {
            iSurgeon.surgeon$dispatch("-728960763", new Object[]{eventBean});
            return;
        }
        if (eventBean == null || com.aidc.immortal.a.a == null || !"AccountEvent".equals(eventBean.getEventName())) {
            return;
        }
        int eventId = eventBean.getEventId();
        if (eventId == 102 || eventId == 103) {
            com.aliexpress.service.utils.d.a();
            com.aliexpress.service.utils.d.a();
            com.aliexpress.service.utils.d.a();
        }
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656050447")) {
            iSurgeon.surgeon$dispatch("1656050447", new Object[]{this, application, params});
            return;
        }
        dp0.p.a.a(true);
        if (application != null) {
            this.context = application;
            RpcProxyImpl rpcProxyImpl = RpcProxyImpl.getInstance(BIZ_CODE);
            kotlin.jvm.internal.i.e(rpcProxyImpl, "getInstance(...)");
            rpcProxyImpl.initialize(application, getRpcAppInfoFromEnv());
            rpcProxyImpl.setSignRequest(new b(application));
            rpcProxyImpl.addRpcInterceptor(new c());
            RPCProxyHost.setRpcProxy(rpcProxyImpl, BIZ_CODE);
        }
        EventCenter.b().e(new k(), new EventType[]{EventType.build("AccountEvent", 102), EventType.build("AccountEvent", 103)});
    }
}
