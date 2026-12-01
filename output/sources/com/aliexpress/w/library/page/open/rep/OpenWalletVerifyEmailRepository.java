package com.aliexpress.w.library.page.open.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final eb0.a f40755a = new eb0.a();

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
    public final LiveData<i<SmsResp>> i(@NotNull final Map<String, String> params) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815164262")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1815164262", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.f11432e, null));
        ISurgeon iSurgeon2 = $surgeonFlag;
        d0Var.n(InstrumentAPI.support(iSurgeon2, "1172522384") ? (LiveData) iSurgeon2.surgeon$dispatch("1172522384", new Object[]{this, params}) : f(new l<l<? super com.alibaba.arch.c<SmsResp>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$requestCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$1\n*L\n1#1,88:1\n*E\n"})
            public static final class a extends je1.b<SmsResp> {
            }

            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,88:1\n11#2,4:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n*L\n84#1:89,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ l f40756a;

                public b(l lVar) {
                    this.f40756a = lVar;
                }

                @Override // b61.b
                public final void onBusinessResult(BusinessResult it) {
                    Object dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1661506363")) {
                        iSurgeon.surgeon$dispatch("-1661506363", new Object[]{this, it});
                        return;
                    }
                    kotlin.jvm.internal.i.e(it, "it");
                    int i12 = it.mResultCode;
                    if (i12 != 0) {
                        dVar = i12 != 2 ? new com.alibaba.arch.b(it, it.getResultMsg(), it.getException()) : new com.alibaba.arch.b(it, it.getResultMsg(), it.getException());
                    } else {
                        Object data = it.getData();
                        if (!(data instanceof SmsResp)) {
                            data = null;
                        }
                        SmsResp smsResp = (SmsResp) data;
                        dVar = smsResp != null ? new com.alibaba.arch.d(it, smsResp) : new com.alibaba.arch.a(it);
                    }
                    this.f40756a.invoke(dVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(l<? super com.alibaba.arch.c<SmsResp>, ? extends kotlin.l> lVar) {
                invoke2((l<? super com.alibaba.arch.c<SmsResp>, kotlin.l>) lVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull l<? super com.alibaba.arch.c<SmsResp>, kotlin.l> setter) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "885370194")) {
                    iSurgeon3.surgeon$dispatch("885370194", new Object[]{this, setter});
                    return;
                }
                kotlin.jvm.internal.i.f(setter, "setter");
                OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository = this.this$0;
                Map<String, String> map = params;
                String str = "mtop.aliexpress.wallet.member.sendEmailOTP";
                a aVar = new a(str, str, "1.0", 8);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar = kotlin.l.f58020a;
                new eb0.b(10001, null, aVar, new b(setter), true).d(openWalletVerifyEmailRepository.f40755a);
            }
        }), new com.aliexpress.android.moduleaidetail.ui.bottombar.b(new l<com.alibaba.arch.c<SmsResp>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$requestEmailCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(com.alibaba.arch.c<SmsResp> cVar) {
                invoke2(cVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.alibaba.arch.c<SmsResp> cVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-977984581")) {
                    iSurgeon3.surgeon$dispatch("-977984581", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, i12));
        return d0Var;
    }

    @NotNull
    public LiveData<com.alibaba.arch.c<OpenWalletData>> j(@NotNull final Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51587474")) {
            return (LiveData) iSurgeon.surgeon$dispatch("51587474", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$verifyCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$verifyCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$1\n*L\n1#1,88:1\n*E\n"})
            public static final class a extends je1.b<OpenWalletData> {
            }

            @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,88:1\n11#2,4:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n*L\n84#1:89,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ l f40757a;

                public b(l lVar) {
                    this.f40757a = lVar;
                }

                @Override // b61.b
                public final void onBusinessResult(BusinessResult it) {
                    Object dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1132184607")) {
                        iSurgeon.surgeon$dispatch("-1132184607", new Object[]{this, it});
                        return;
                    }
                    kotlin.jvm.internal.i.e(it, "it");
                    int i12 = it.mResultCode;
                    if (i12 != 0) {
                        dVar = i12 != 2 ? new com.alibaba.arch.b(it, it.getResultMsg(), it.getException()) : new com.alibaba.arch.b(it, it.getResultMsg(), it.getException());
                    } else {
                        Object data = it.getData();
                        if (!(data instanceof OpenWalletData)) {
                            data = null;
                        }
                        OpenWalletData openWalletData = (OpenWalletData) data;
                        dVar = openWalletData != null ? new com.alibaba.arch.d(it, openWalletData) : new com.alibaba.arch.a(it);
                    }
                    this.f40757a.invoke(dVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l> lVar) {
                invoke2((l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l>) lVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l> setter) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "270534326")) {
                    iSurgeon2.surgeon$dispatch("270534326", new Object[]{this, setter});
                    return;
                }
                kotlin.jvm.internal.i.f(setter, "setter");
                OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository = this.this$0;
                Map<String, String> map = params;
                String str = "mtop.aliexpress.wallet.portal.asyncRegister";
                a aVar = new a(str, str, "1.0", 8);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar = kotlin.l.f58020a;
                new eb0.b(10001, null, aVar, new b(setter), true).d(openWalletVerifyEmailRepository.f40755a);
            }
        });
    }

    @NotNull
    public final LiveData<i<OpenWalletData>> k(@NotNull Map<String, String> params) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464237404")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1464237404", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.f11432e, null));
        d0Var.n(j(params), new com.aliexpress.android.moduleaidetail.ui.bottombar.c(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$verifyEmailCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(com.alibaba.arch.c<OpenWalletData> cVar) {
                invoke2(cVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.alibaba.arch.c<OpenWalletData> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2089748695")) {
                    iSurgeon2.surgeon$dispatch("2089748695", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, i12));
        return d0Var;
    }
}
