package com.aliexpress.w.library.page.setting.source;

import androidx.lifecycle.LiveData;
import com.alibaba.arch.b;
import com.alibaba.arch.c;
import com.alibaba.arch.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.setting.bean.SettingDTO;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSettingDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingDataSource.kt\ncom/aliexpress/w/library/page/setting/source/SettingDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,48:1\n215#2,2:49\n11#3,4:51\n*S KotlinDebug\n*F\n+ 1 SettingDataSource.kt\ncom/aliexpress/w/library/page/setting/source/SettingDataSource\n*L\n41#1:49,2\n45#1:51,4\n*E\n"})
public final class SettingDataSource extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835360737")) {
            iSurgeon.surgeon$dispatch("835360737", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof SettingDTO)) {
                data = null;
            }
            SettingDTO settingDTO = (SettingDTO) data;
            dVar = settingDTO != null ? new d(businessResult, settingDTO) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void h(SettingDataSource settingDataSource, Map map, final l lVar) {
        settingDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643296402")) {
            iSurgeon.surgeon$dispatch("-643296402", new Object[]{settingDataSource, map, lVar});
            return;
        }
        se1.a aVar = new se1.a();
        for (Map.Entry entry : map.entrySet()) {
            aVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b61.b() { // from class: com.aliexpress.w.library.page.setting.source.a
            public final void onBusinessResult(BusinessResult businessResult) {
                SettingDataSource.g(businessResult, lVar);
            }
        }, true).d(settingDataSource.a);
    }

    @NotNull
    public final LiveData<c<SettingDTO>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765308728")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1765308728", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super c<SettingDTO>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.setting.source.SettingDataSource$requestSetting$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super c<SettingDTO>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super c<SettingDTO>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1721270970")) {
                    iSurgeon2.surgeon$dispatch("-1721270970", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    SettingDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
