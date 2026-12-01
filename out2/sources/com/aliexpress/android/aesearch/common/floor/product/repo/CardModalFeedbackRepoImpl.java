package com.aliexpress.android.aesearch.common.floor.product.repo;

import b61.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import hc.e;
import hc.f;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CardModalFeedbackRepoImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.service.task.task.async.a a = new com.aliexpress.service.task.task.async.a();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/product/repo/CardModalFeedbackRepoImpl$FeedbackResponseData;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "getMsg", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aesearch/common/floor/product/repo/CardModalFeedbackRepoImpl$FeedbackResponseData$FeedMsg;", "result", "Ljava/util/List;", "getResult", "()Ljava/util/List;", "setResult", "(Ljava/util/List;)V", "Companion", "a", "FeedMsg", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FeedbackResponseData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @Nullable
        private List<FeedMsg> result;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/product/repo/CardModalFeedbackRepoImpl$FeedbackResponseData$FeedMsg;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "msg", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "Companion", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class FeedMsg implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
            private static final long serialVersionUID = 1;

            @Nullable
            private String msg;

            @Nullable
            public final String getMsg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "877039442") ? (String) iSurgeon.surgeon$dispatch("877039442", new Object[]{this}) : this.msg;
            }

            public final void setMsg(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1458000284")) {
                    iSurgeon.surgeon$dispatch("-1458000284", new Object[]{this, str});
                } else {
                    this.msg = str;
                }
            }
        }

        @Nullable
        public final String getMsg() {
            FeedMsg feedMsg;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199050349")) {
                return (String) iSurgeon.surgeon$dispatch("-199050349", new Object[]{this});
            }
            List<FeedMsg> list = this.result;
            if (list == null || (feedMsg = (FeedMsg) y.I(list)) == null) {
                return null;
            }
            return feedMsg.getMsg();
        }

        @Nullable
        public final List<FeedMsg> getResult() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "178316584") ? (List) iSurgeon.surgeon$dispatch("178316584", new Object[]{this}) : this.result;
        }

        public final void setResult(@Nullable List<FeedMsg> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1845636772")) {
                iSurgeon.surgeon$dispatch("1845636772", new Object[]{this, list});
            } else {
                this.result = list;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/product/repo/CardModalFeedbackRepoImpl$a;", "Lva0/a;", "Lcom/aliexpress/android/aesearch/common/floor/product/repo/CardModalFeedbackRepoImpl$FeedbackResponseData;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends va0.a<FeedbackResponseData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Object parseResponse(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1172393713")) {
                return (FeedbackResponseData) iSurgeon.surgeon$dispatch("-1172393713", new Object[]{this, str});
            }
            i.f(str, "response");
            Object response = super.parseResponse(str);
            i.e(response, "super.parseResponse(response)");
            return (FeedbackResponseData) response;
        }
    }

    public static void a(kv1.a aVar, l lVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434404655")) {
            iSurgeon.surgeon$dispatch("-1434404655", new Object[]{aVar, lVar, businessResult});
            return;
        }
        i.f(aVar, "$onError");
        i.f(lVar, "$onSuccess");
        if (businessResult == null) {
            aVar.invoke();
        } else {
            if (businessResult.mResultCode != 0) {
                aVar.invoke();
                return;
            }
            Object data = businessResult.getData();
            FeedbackResponseData feedbackResponseData = data instanceof FeedbackResponseData ? (FeedbackResponseData) data : null;
            lVar.invoke(feedbackResponseData != null ? feedbackResponseData.getMsg() : null);
        }
    }

    public final void b(@NotNull JSONObject jSONObject, @Nullable String str, @NotNull final kv1.a aVar, @NotNull final l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417061996")) {
            iSurgeon.surgeon$dispatch("-1417061996", new Object[]{this, str, jSONObject, lVar, aVar});
            return;
        }
        i.f(jSONObject, "extInfo");
        i.f(lVar, "onSuccess");
        i.f(aVar, "onError");
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "extInfo.toJSONString()");
        a aVar2 = new a("home_qp_feed_back", "mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", NetType.POST);
        aVar2.putRequest("appId", str);
        Object json = JSON.toJSON(h0.b(new Pair("trace", jSONString)));
        i.d(json, "null cannot be cast to non-null type com.alibaba.fastjson.JSON");
        aVar2.putRequest("params", ((JSON) json).toJSONString());
        e eVarF = f.e(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY).l(this.a).k(aVar2).j(true).g(new b(aVar, lVar) { // from class: ay.a
            public final /* synthetic */ Lambda a;
            public final /* synthetic */ Lambda b;

            {
                this.a = (Lambda) aVar;
                this.b = (Lambda) lVar;
            }

            public final void onBusinessResult(BusinessResult businessResult) {
                CardModalFeedbackRepoImpl.a(this.a, this.b, businessResult);
            }
        }).f();
        i.e(eVarF, "builder(BUSINESS_ID)\n   …            .createTask()");
        fb0.a.a().executeTask(eVarF);
    }
}
