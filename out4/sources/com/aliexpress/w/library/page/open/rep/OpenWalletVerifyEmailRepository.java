package com.aliexpress.w.library.page.open.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,88:1\n215#2,2:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository\n*L\n80#1:89,2\n*E\n"})
public class OpenWalletVerifyEmailRepository extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(OpenWalletVerifyEmailRepository$verifyEmailCode$1$1 openWalletVerifyEmailRepository$verifyEmailCode$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608556204")) {
            iSurgeon.surgeon$dispatch("-1608556204", new Object[]{openWalletVerifyEmailRepository$verifyEmailCode$1$1, obj});
        } else {
            openWalletVerifyEmailRepository$verifyEmailCode$1$1.invoke(obj);
        }
    }

    public static void h(OpenWalletVerifyEmailRepository$requestEmailCode$1$1 openWalletVerifyEmailRepository$requestEmailCode$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202644754")) {
            iSurgeon.surgeon$dispatch("1202644754", new Object[]{openWalletVerifyEmailRepository$requestEmailCode$1$1, obj});
        } else {
            openWalletVerifyEmailRepository$requestEmailCode$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<SmsResp>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815164262")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1815164262", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        ISurgeon iSurgeon2 = $surgeonFlag;
        d0Var.n(InstrumentAPI.support(iSurgeon2, "1172522384") ? (LiveData) iSurgeon2.surgeon$dispatch("1172522384", new Object[]{this, map}) : f(new l<l<? super com.alibaba.arch.c<SmsResp>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$requestCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$1\n*L\n1#1,88:1\n*E\n"})
            public static final class a extends je1.b<SmsResp> {
            }

            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,88:1\n11#2,4:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n*L\n84#1:89,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ l a;

                public b(l lVar) {
                    this.a = lVar;
                }

                public final void onBusinessResult(BusinessResult businessResult) {
                    com.alibaba.arch.b dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1661506363")) {
                        iSurgeon.surgeon$dispatch("-1661506363", new Object[]{this, businessResult});
                        return;
                    }
                    kotlin.jvm.internal.i.e(businessResult, "it");
                    int i = businessResult.mResultCode;
                    if (i != 0) {
                        dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
                    } else {
                        Object data = businessResult.getData();
                        if (!(data instanceof SmsResp)) {
                            data = null;
                        }
                        SmsResp smsResp = (SmsResp) data;
                        dVar = smsResp != null ? new com.alibaba.arch.d(businessResult, smsResp) : new com.alibaba.arch.a(businessResult);
                    }
                    this.a.invoke(dVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<SmsResp>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<SmsResp>, kotlin.l> lVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "885370194")) {
                    iSurgeon3.surgeon$dispatch("885370194", new Object[]{this, lVar});
                    return;
                }
                kotlin.jvm.internal.i.f(lVar, "setter");
                OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository = this.this$0;
                Map<String, String> map2 = map;
                a aVar = new a("mtop.aliexpress.wallet.member.sendEmailOTP", "mtop.aliexpress.wallet.member.sendEmailOTP", "1.0", 8);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar2 = kotlin.l.a;
                new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b(lVar), true).d(openWalletVerifyEmailRepository.a);
            }
        }), new com.aliexpress.android.moduleaidetail.ui.bottombar.b(new l<com.alibaba.arch.c<SmsResp>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$requestEmailCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.c<SmsResp>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.c<SmsResp> cVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-977984581")) {
                    iSurgeon3.surgeon$dispatch("-977984581", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 1));
        return d0Var;
    }

    @NotNull
    public LiveData<com.alibaba.arch.c<OpenWalletData>> j(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51587474")) {
            return (LiveData) iSurgeon.surgeon$dispatch("51587474", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$verifyCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$verifyCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$1\n*L\n1#1,88:1\n*E\n"})
            public static final class a extends je1.b<OpenWalletData> {
            }

            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,88:1\n11#2,4:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n*L\n84#1:89,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ l a;

                public b(l lVar) {
                    this.a = lVar;
                }

                public final void onBusinessResult(BusinessResult businessResult) {
                    com.alibaba.arch.b dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1132184607")) {
                        iSurgeon.surgeon$dispatch("-1132184607", new Object[]{this, businessResult});
                        return;
                    }
                    kotlin.jvm.internal.i.e(businessResult, "it");
                    int i = businessResult.mResultCode;
                    if (i != 0) {
                        dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
                    } else {
                        Object data = businessResult.getData();
                        if (!(data instanceof OpenWalletData)) {
                            data = null;
                        }
                        OpenWalletData openWalletData = (OpenWalletData) data;
                        dVar = openWalletData != null ? new com.alibaba.arch.d(businessResult, openWalletData) : new com.alibaba.arch.a(businessResult);
                    }
                    this.a.invoke(dVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "270534326")) {
                    iSurgeon2.surgeon$dispatch("270534326", new Object[]{this, lVar});
                    return;
                }
                kotlin.jvm.internal.i.f(lVar, "setter");
                OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository = this.this$0;
                Map<String, String> map2 = map;
                a aVar = new a("mtop.aliexpress.wallet.portal.asyncRegister", "mtop.aliexpress.wallet.portal.asyncRegister", "1.0", 8);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar2 = kotlin.l.a;
                new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b(lVar), true).d(openWalletVerifyEmailRepository.a);
            }
        });
    }

    @NotNull
    public final LiveData<i<OpenWalletData>> k(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464237404")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1464237404", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(j(map), new com.aliexpress.android.moduleaidetail.ui.bottombar.c(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$verifyEmailCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.c<OpenWalletData>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.c<OpenWalletData> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2089748695")) {
                    iSurgeon2.surgeon$dispatch("2089748695", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 1));
        return d0Var;
    }
}
