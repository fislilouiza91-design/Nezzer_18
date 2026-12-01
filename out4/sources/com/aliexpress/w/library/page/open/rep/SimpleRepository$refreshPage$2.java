package com.aliexpress.w.library.page.open.rep;

import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/aliexpress/service/task/task/BusinessResult;", "it", "Lcom/alibaba/arch/i;", "Lcom/aliexpress/w/library/page/open/bean/OpenWalletData;", "kotlin.jvm.PlatformType", AbilitySpanImpl.INVOKE, "(Lcom/aliexpress/service/task/task/BusinessResult;)Lcom/alibaba/arch/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSimpleRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleRepository.kt\ncom/aliexpress/w/library/page/open/rep/SimpleRepository$refreshPage$2\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,89:1\n11#2,4:90\n*S KotlinDebug\n*F\n+ 1 SimpleRepository.kt\ncom/aliexpress/w/library/page/open/rep/SimpleRepository$refreshPage$2\n*L\n53#1:90,4\n*E\n"})
public final class SimpleRepository$refreshPage$2 extends Lambda implements l<BusinessResult, i<? extends OpenWalletData>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SimpleRepository$refreshPage$2 INSTANCE = new SimpleRepository$refreshPage$2();

    public SimpleRepository$refreshPage$2() {
        super(1);
    }

    public final i<OpenWalletData> invoke(@NotNull BusinessResult businessResult) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091303673")) {
            return (i) iSurgeon.surgeon$dispatch("1091303673", new Object[]{this, businessResult});
        }
        kotlin.jvm.internal.i.f(businessResult, "it");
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
        return dVar.a();
    }
}
