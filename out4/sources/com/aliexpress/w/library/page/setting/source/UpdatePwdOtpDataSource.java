package com.aliexpress.w.library.page.setting.source;

import androidx.lifecycle.LiveData;
import com.alibaba.arch.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.aliexpress.w.library.page.open.source.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nUpdatePwdOtpDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,70:1\n215#2,2:71\n*S KotlinDebug\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource\n*L\n62#1:71,2\n*E\n"})
public final class UpdatePwdOtpDataSource extends BaseDataSource implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<c<OpenWalletData>> b(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806580081")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1806580081", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.setting.source.UpdatePwdOtpDataSource$verifySmsCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$verifySmsCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nUpdatePwdOtpDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$1\n*L\n1#1,70:1\n*E\n"})
            public static final class a extends je1.b<OpenWalletData> {
            }

            @SourceDebugExtension({"SMAP\nUpdatePwdOtpDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,70:1\n11#2,4:71\n*S KotlinDebug\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$3\n*L\n66#1:71,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ l a;

                public b(l lVar) {
                    this.a = lVar;
                }

                public final void onBusinessResult(BusinessResult businessResult) {
                    com.alibaba.arch.b dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1971946554")) {
                        iSurgeon.surgeon$dispatch("-1971946554", new Object[]{this, businessResult});
                        return;
                    }
                    i.e(businessResult, "it");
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
                invoke((l<? super c<OpenWalletData>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super c<OpenWalletData>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-230202575")) {
                    iSurgeon2.surgeon$dispatch("-230202575", new Object[]{this, lVar});
                    return;
                }
                i.f(lVar, "setter");
                UpdatePwdOtpDataSource updatePwdOtpDataSource = this.this$0;
                Map<String, String> map2 = map;
                a aVar = new a("mtop.aliexpress.wallet.portal.asyncRegister", "mtop.aliexpress.wallet.portal.asyncRegister", "1.0", 8);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar2 = kotlin.l.a;
                new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b(lVar), true).d(updatePwdOtpDataSource.a);
            }
        });
    }

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<c<SmsResp>> e(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351441005")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-351441005", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super c<SmsResp>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.setting.source.UpdatePwdOtpDataSource$requestSmsCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestSmsCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nUpdatePwdOtpDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$1\n*L\n1#1,70:1\n*E\n"})
            public static final class a extends je1.b<SmsResp> {
            }

            @SourceDebugExtension({"SMAP\nUpdatePwdOtpDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,70:1\n11#2,4:71\n*S KotlinDebug\n*F\n+ 1 UpdatePwdOtpDataSource.kt\ncom/aliexpress/w/library/page/setting/source/UpdatePwdOtpDataSource$requestData$3\n*L\n66#1:71,4\n*E\n"})
            public static final class b implements b61.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ l a;

                public b(l lVar) {
                    this.a = lVar;
                }

                public final void onBusinessResult(BusinessResult businessResult) {
                    com.alibaba.arch.b dVar;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "671512962")) {
                        iSurgeon.surgeon$dispatch("671512962", new Object[]{this, businessResult});
                        return;
                    }
                    i.e(businessResult, "it");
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
                invoke((l<? super c<SmsResp>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super c<SmsResp>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1062872587")) {
                    iSurgeon2.surgeon$dispatch("-1062872587", new Object[]{this, lVar});
                    return;
                }
                i.f(lVar, "setter");
                UpdatePwdOtpDataSource updatePwdOtpDataSource = this.this$0;
                Map<String, String> map2 = map;
                a aVar = new a("mtop.aliexpress.wallet.member.sendOTP", "mtop.aliexpress.wallet.member.sendOTP", "1.0", 8);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVar.putRequest(entry.getKey(), entry.getValue());
                }
                kotlin.l lVar2 = kotlin.l.a;
                new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b(lVar), true).d(updatePwdOtpDataSource.a);
            }
        });
    }
}
