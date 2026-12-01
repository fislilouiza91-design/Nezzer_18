package com.ahe.jscore.sdk.api;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/ahe/jscore/sdk/api/AHECallBackContext;", CodeInputView.EMPTY_TEXT, "Ljava/lang/ref/SoftReference;", "Lcom/ahe/jscore/sdk/api/IAHEApiSuccessCallBack;", "successCallbackReference", "Lcom/ahe/jscore/sdk/api/IAHEApiFailedCallBack;", "failCallbackReference", "<init>", "(Ljava/lang/ref/SoftReference;Ljava/lang/ref/SoftReference;)V", AHEScrollableLayout.MSG_PROPERTY_data, CodeInputView.EMPTY_TEXT, "errorCode", CodeInputView.EMPTY_TEXT, AHESnapshotModel.KEY_ERROR_MSG, "Lkotlin/l;", "onResult", "(Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;)V", "Ljava/lang/ref/SoftReference;", "Companion", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AHECallBackContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int FAIL_CODE_404 = 404;

    @NotNull
    public static final String FAIL_MSG_404 = "NotFound";
    public static final int STATUS_FAIL = 10000;
    public static final int STATUS_FAIL_EXCEPTION = 30000;
    public static final int STATUS_FAIL_USER = 10001;
    public static final int STATUS_OK = 0;

    @Nullable
    private final SoftReference<IAHEApiFailedCallBack> failCallbackReference;

    @Nullable
    private final SoftReference<IAHEApiSuccessCallBack> successCallbackReference;

    public AHECallBackContext(@Nullable SoftReference<IAHEApiSuccessCallBack> softReference, @Nullable SoftReference<IAHEApiFailedCallBack> softReference2) {
        this.successCallbackReference = softReference;
        this.failCallbackReference = softReference2;
    }

    public static /* synthetic */ void onResult$default(AHECallBackContext aHECallBackContext, Object obj, Integer num, String str, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onResult");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            num = 0;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        aHECallBackContext.onResult(obj, num, str);
    }

    public void onResult(@Nullable Object data, @Nullable Integer errorCode, @Nullable String errorMsg) {
        IAHEApiFailedCallBack iAHEApiFailedCallBack;
        IAHEApiSuccessCallBack iAHEApiSuccessCallBack;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828862682")) {
            iSurgeon.surgeon$dispatch("828862682", new Object[]{this, data, errorCode, errorMsg});
            return;
        }
        if (errorCode != null && errorCode.intValue() == 0) {
            SoftReference<IAHEApiSuccessCallBack> softReference = this.successCallbackReference;
            if (softReference == null || (iAHEApiSuccessCallBack = softReference.get()) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_data, data);
            jSONObject.put("errorCode", errorCode);
            iAHEApiSuccessCallBack.success(jSONObject);
            return;
        }
        SoftReference<IAHEApiFailedCallBack> softReference2 = this.failCallbackReference;
        if (softReference2 == null || (iAHEApiFailedCallBack = softReference2.get()) == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AHEScrollableLayout.MSG_PROPERTY_data, data);
        jSONObject2.put("errorCode", errorCode);
        jSONObject2.put(AHESnapshotModel.KEY_ERROR_MSG, errorMsg);
        iAHEApiFailedCallBack.fail(jSONObject2);
    }
}
