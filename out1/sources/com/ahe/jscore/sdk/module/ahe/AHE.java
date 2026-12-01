package com.ahe.jscore.sdk.module.ahe;

import androidx.room.RoomDatabase;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.jni.JSValue;
import com.ahe.jscore.sdk.api.AHEApiInfo;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.AHEModuleInfo;
import com.ahe.jscore.sdk.api.IAHEApiFailedCallBack;
import com.ahe.jscore.sdk.api.IAHEApiSuccessCallBack;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/ahe/jscore/sdk/module/ahe/AHE;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "context", CodeInputView.EMPTY_TEXT, "moduleName", "methodName", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/ahe/jscore/jni/JSValue;", "success", "fail", CodeInputView.EMPTY_TEXT, "startCall", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/jni/JSValue;Lcom/ahe/jscore/jni/JSValue;)Ljava/lang/Object;", "Lkotlin/l;", "call", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/jni/JSValue;Lcom/ahe/jscore/jni/JSValue;)V", "syncCall", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.NORMAL, name = AHEJSConstants.MODULE_AHE, priority = RoomDatabase.MAX_BIND_PARAMETER_CNT)
public final class AHE extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final Object startCall(AHEJSContext context, String moduleName, String methodName, JSONObject params, final JSValue success, final JSValue fail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2141733617")) {
            return iSurgeon.surgeon$dispatch("2141733617", new Object[]{this, context, moduleName, methodName, params, success, fail});
        }
        AHECallBackContext aHECallBackContext = new AHECallBackContext(new SoftReference(new IAHEApiSuccessCallBack() { // from class: com.ahe.jscore.sdk.module.ahe.AHE$startCall$aheCallBackContext$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.ahe.jscore.sdk.api.IAHEApiSuccessCallBack
            public void success(@Nullable JSONObject result) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1337322645")) {
                    iSurgeon2.surgeon$dispatch("1337322645", new Object[]{this, result});
                    return;
                }
                JSValue jSValue = success;
                if (jSValue == null) {
                    return;
                }
                jSValue.callAsFunction(result);
            }
        }), new SoftReference(new IAHEApiFailedCallBack() { // from class: com.ahe.jscore.sdk.module.ahe.AHE$startCall$aheCallBackContext$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.ahe.jscore.sdk.api.IAHEApiFailedCallBack
            public void fail(@Nullable JSONObject result) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1086225507")) {
                    iSurgeon2.surgeon$dispatch("1086225507", new Object[]{this, result});
                    return;
                }
                JSValue jSValue = fail;
                if (jSValue == null) {
                    return;
                }
                jSValue.callAsFunction(result);
            }
        }));
        if (moduleName == null) {
            AHECallBackContext.onResult$default(aHECallBackContext, null, Integer.valueOf(AHECallBackContext.FAIL_CODE_404), AHECallBackContext.FAIL_MSG_404, 1, null);
            return null;
        }
        if (methodName == null) {
            AHECallBackContext.onResult$default(aHECallBackContext, null, Integer.valueOf(AHECallBackContext.FAIL_CODE_404), AHECallBackContext.FAIL_MSG_404, 1, null);
            return null;
        }
        AHEModuleInfo aHEModuleInfoFindModule = context.getAHEModuleEntry().findModule(moduleName);
        if (aHEModuleInfoFindModule == null) {
            AHECallBackContext.onResult$default(aHECallBackContext, null, Integer.valueOf(AHECallBackContext.FAIL_CODE_404), AHECallBackContext.FAIL_MSG_404, 1, null);
            return null;
        }
        BaseProperty module = aHEModuleInfoFindModule.getModule();
        AHEApiInfo aHEApiInfo = aHEModuleInfoFindModule.getClassInfo().getMethods().get(methodName);
        if (aHEApiInfo == null) {
            AHECallBackContext.onResult$default(aHECallBackContext, null, Integer.valueOf(AHECallBackContext.FAIL_CODE_404), AHECallBackContext.FAIL_MSG_404, 1, null);
            return null;
        }
        try {
            return aHEApiInfo.getMethod().invoke(module, context, params, aHECallBackContext);
        } catch (Throwable th2) {
            AHECallBackContext.onResult$default(aHECallBackContext, null, Integer.valueOf(AHECallBackContext.STATUS_FAIL_EXCEPTION), th2.getMessage(), 1, null);
            return null;
        }
    }

    @JSExport
    public final void call(@NotNull AHEJSContext context, @Nullable String moduleName, @Nullable String methodName, @Nullable JSONObject params, @Nullable JSValue success, @Nullable JSValue fail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752647121")) {
            iSurgeon.surgeon$dispatch("-1752647121", new Object[]{this, context, moduleName, methodName, params, success, fail});
        } else {
            i.f(context, "context");
            startCall(context, moduleName, methodName, params, success, fail);
        }
    }

    @JSExport
    @Nullable
    public final Object syncCall(@NotNull AHEJSContext context, @Nullable String moduleName, @Nullable String methodName, @Nullable JSONObject params, @Nullable JSValue success, @Nullable JSValue fail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136983202")) {
            return iSurgeon.surgeon$dispatch("-136983202", new Object[]{this, context, moduleName, methodName, params, success, fail});
        }
        i.f(context, "context");
        return startCall(context, moduleName, methodName, params, success, fail);
    }
}
