package com.alibaba.global.payment.sdk.request;

import androidx.credentials.d1;
import androidx.p002lifecycle.LiveData;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class RequestHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f11137f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f11138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f11139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final MethodEnum f11140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f11141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f11142e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alibaba/global/payment/sdk/request/RequestHelper$UnknownException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "response", "Lmtopsdk/mtop/domain/MtopResponse;", "(Lmtopsdk/mtop/domain/MtopResponse;)V", "getResponse", "()Lmtopsdk/mtop/domain/MtopResponse;", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UnknownException extends Exception {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final MtopResponse response;

        /* JADX WARN: Illegal instructions before constructor call */
        public UnknownException() {
            MtopResponse mtopResponse = null;
            this(mtopResponse, 1, mtopResponse);
        }

        @Nullable
        public final MtopResponse getResponse() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-93281799") ? (MtopResponse) iSurgeon.surgeon$dispatch("-93281799", new Object[]{this}) : this.response;
        }

        public /* synthetic */ UnknownException(MtopResponse mtopResponse, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : mtopResponse);
        }

        public UnknownException(@Nullable MtopResponse mtopResponse) {
            this.response = mtopResponse;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RequestHelper a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "846606781")) {
                return (RequestHelper) iSurgeon.surgeon$dispatch("846606781", new Object[]{this, str});
            }
            i.f(str, "apiName");
            return new RequestHelper(str);
        }
    }

    public RequestHelper(@NotNull String str) {
        i.f(str, "apiName");
        this.f11138a = str;
        this.f11139b = "1.0";
        this.f11140c = MethodEnum.POST;
        this.f11141d = new HashMap<>();
        this.f11142e = new HashMap<>();
    }

    public static final void a(RequestHelper requestHelper, String str) {
        requestHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263060884")) {
            iSurgeon.surgeon$dispatch("263060884", new Object[]{requestHelper, str});
        } else {
            p.e(fk.a.f13387a.s(), d1.c("apiName", str));
        }
    }

    public static final void b(RequestHelper requestHelper, String str, String str2, String str3) {
        requestHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481671498")) {
            iSurgeon.surgeon$dispatch("-481671498", new Object[]{requestHelper, str, str2, str3});
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("apiName", str);
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMapC.put("retCode", str2);
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMapC.put("retMsg", str3);
        p.e(fk.a.f13387a.t(), linkedHashMapC);
    }

    @NotNull
    public final HashMap<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1344750297") ? (HashMap) iSurgeon.surgeon$dispatch("1344750297", new Object[]{this}) : this.f11141d;
    }

    @NotNull
    public final HashMap<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "518631009") ? (HashMap) iSurgeon.surgeon$dispatch("518631009", new Object[]{this}) : this.f11142e;
    }

    @NotNull
    public final RequestHelper e(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941765566")) {
            return (RequestHelper) iSurgeon.surgeon$dispatch("-941765566", new Object[]{this, map});
        }
        if (map != null) {
            this.f11142e.putAll(map);
        }
        return this;
    }

    @NotNull
    public final RequestHelper f(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988707884")) {
            return (RequestHelper) iSurgeon.surgeon$dispatch("-988707884", new Object[]{this, map});
        }
        this.f11141d.putAll(map);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.alibaba.global.payment.sdk.request.RequestHelper$request$1] */
    @NotNull
    public final LiveData<c<MtopResponse>> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491739427")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1491739427", new Object[]{this});
        }
        final ?? r6 = new l<l<? super c<? extends MtopResponse>, ? extends kotlin.l>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.request.RequestHelper$request$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements Request.a {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ l<c<? extends MtopResponse>, kotlin.l> f11145a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ RequestHelper f11146b;

                /* JADX WARN: Multi-variable type inference failed */
                public a(l<? super c<? extends MtopResponse>, kotlin.l> lVar, RequestHelper requestHelper) {
                    this.f11145a = lVar;
                    this.f11146b = requestHelper;
                }

                @Override // com.alibaba.global.payment.sdk.request.Request.a
                public final void a(@NotNull MtopResponse mtopResponse) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1752743778")) {
                        iSurgeon.surgeon$dispatch("1752743778", new Object[]{this, mtopResponse});
                    } else {
                        i.f(mtopResponse, "mtopResponse");
                        this.f11145a.invoke(new c.b(mtopResponse));
                    }
                }

                @Override // com.alibaba.global.payment.sdk.request.Request.a
                public final void b(@Nullable MtopResponse mtopResponse) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "528868157")) {
                        iSurgeon.surgeon$dispatch("528868157", new Object[]{this, mtopResponse});
                        return;
                    }
                    this.f11145a.invoke(new c.a(mtopResponse != null ? mtopResponse.getRetMsg() : null, new RequestHelper.UnknownException(mtopResponse), mtopResponse));
                    RequestHelper requestHelper = this.f11146b;
                    RequestHelper.b(requestHelper, requestHelper.f11138a, mtopResponse != null ? mtopResponse.getRetCode() : null, mtopResponse != null ? mtopResponse.getRetMsg() : null);
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super c<? extends MtopResponse>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super c<? extends MtopResponse>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1578564252")) {
                    iSurgeon2.surgeon$dispatch("-1578564252", new Object[]{this, lVar});
                    return;
                }
                i.f(lVar, "setter");
                RequestHelper requestHelper = this.this$0;
                RequestHelper.a(requestHelper, requestHelper.f11138a);
                RequestHelper requestHelper2 = this.this$0;
                String str = requestHelper2.f11138a;
                String str2 = requestHelper2.f11139b;
                HashMap<String, String> mapC = requestHelper2.c();
                HashMap<String, String> mapD = this.this$0.d();
                RequestHelper requestHelper3 = this.this$0;
                b.a(str, str2, mapC, mapD, requestHelper3.f11140c, new a(lVar, requestHelper3));
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "255392540") ? (LiveData) iSurgeon2.surgeon$dispatch("255392540", new Object[]{this, r6}) : new LiveData<c<Object>>() { // from class: com.alibaba.global.payment.sdk.request.RequestHelper$asLiveData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            @NotNull
            public final AtomicBoolean f11143l = new AtomicBoolean(false);

            @Override // androidx.p002lifecycle.LiveData
            public final void h() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2085544580")) {
                    iSurgeon3.surgeon$dispatch("-2085544580", new Object[]{this});
                } else if (this.f11143l.compareAndSet(false, true)) {
                    invoke(new l<c<Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.request.RequestHelper$asLiveData$1$onActive$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((c<Object>) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull c<Object> cVar) {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1299079262")) {
                                iSurgeon4.surgeon$dispatch("-1299079262", new Object[]{this, cVar});
                            } else {
                                i.f(cVar, "it");
                                m(cVar);
                            }
                        }
                    });
                }
            }
        };
    }

    @NotNull
    public final RequestHelper h(@NotNull DMContext dMContext, @NotNull hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542129232")) {
            return (RequestHelper) iSurgeon.surgeon$dispatch("-542129232", new Object[]{this, dMContext, aVar});
        }
        i.f(aVar, "ultronModel");
        String strAsyncRequestData = dMContext.getEngine().asyncRequestData(dMContext, aVar.getData());
        HashMap<String, String> map = this.f11141d;
        i.e(strAsyncRequestData, "param");
        map.put("params", t.p(strAsyncRequestData, "\n", CodeInputView.EMPTY_TEXT));
        return this;
    }

    @NotNull
    public final RequestHelper i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254420157")) {
            return (RequestHelper) iSurgeon.surgeon$dispatch("-254420157", new Object[]{this, str});
        }
        i.f(str, "version");
        this.f11139b = str;
        return this;
    }
}
