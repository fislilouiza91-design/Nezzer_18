package com.alibaba.global.payment.cards;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.arch.Status;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.request.Request;
import com.alibaba.global.payment.sdk.request.RequestHelper;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class BindCardVerifyViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull Map map, @NotNull BindCardVerifyHelper$startQueryBindResult$1 bindCardVerifyHelper$startQueryBindResult$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386038543")) {
            iSurgeon.surgeon$dispatch("-386038543", new Object[]{this, map, bindCardVerifyHelper$startQueryBindResult$1});
        } else {
            b(map, bindCardVerifyHelper$startQueryBindResult$1);
        }
    }

    public final void b(@NotNull Map<String, String> map, @NotNull final l<? super i<? extends DTOBindCard>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125007559")) {
            iSurgeon.surgeon$dispatch("-2125007559", new Object[]{this, map, lVar});
            return;
        }
        q.f(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
        HashMap map2 = new HashMap();
        map2.putAll(map);
        com.alibaba.global.payment.sdk.request.b.a("mtop.aliexpress.wallet.card.applyBindingCard", "1.0", map2, new HashMap(), MethodEnum.GET, new Request.a(lVar) { // from class: com.alibaba.global.payment.cards.BindCardVerifyViewModel$asyncRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Lambda f10996a;

            {
                this.f10996a = (Lambda) lVar;
            }

            @Override // com.alibaba.global.payment.sdk.request.Request.a
            public final void a(@NotNull MtopResponse mtopResponse) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1730324372")) {
                    iSurgeon2.surgeon$dispatch("-1730324372", new Object[]{this, mtopResponse});
                    return;
                }
                kotlin.jvm.internal.i.f(mtopResponse, "mtopResponse");
                i<X> iVarB = new com.alibaba.global.payment.sdk.request.c.b(mtopResponse).b(new l<MtopResponse, DTOBindCard>() { // from class: com.alibaba.global.payment.cards.BindCardVerifyViewModel$asyncRequest$1$onSuccess$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Nullable
                    public final DTOBindCard invoke(@NotNull MtopResponse mtopResponse2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2124995302")) {
                            return (DTOBindCard) iSurgeon3.surgeon$dispatch("-2124995302", new Object[]{this, mtopResponse2});
                        }
                        kotlin.jvm.internal.i.f(mtopResponse2, "it");
                        return (DTOBindCard) JSON.parseObject(mtopResponse2.getDataJsonObject().toString(), DTOBindCard.class);
                    }
                });
                if (Status.SUCCESS == iVarB.f9329a.f9326a) {
                    q.f(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                } else {
                    q.e(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "fail")}));
                }
                this.f10996a.invoke(iVarB);
            }

            @Override // com.alibaba.global.payment.sdk.request.Request.a
            public final void b(@Nullable MtopResponse mtopResponse) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "493958855")) {
                    iSurgeon2.surgeon$dispatch("493958855", new Object[]{this, mtopResponse});
                } else {
                    this.f10996a.invoke(new com.alibaba.global.payment.sdk.request.c.a(mtopResponse != null ? mtopResponse.getRetMsg() : null, new RequestHelper.UnknownException(mtopResponse), mtopResponse).b(new l() { // from class: com.alibaba.global.payment.cards.BindCardVerifyViewModel$asyncRequest$1$onError$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Nullable
                        public final Void invoke(@NotNull MtopResponse mtopResponse2) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "294879523")) {
                                return (Void) iSurgeon3.surgeon$dispatch("294879523", new Object[]{this, mtopResponse2});
                            }
                            kotlin.jvm.internal.i.f(mtopResponse2, "it");
                            return null;
                        }
                    }));
                }
            }
        });
    }

    public final void c(@NotNull Map map, @NotNull BindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1 bindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16987306")) {
            iSurgeon.surgeon$dispatch("16987306", new Object[]{this, map, bindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1});
        } else {
            b(map, bindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1);
        }
    }
}
