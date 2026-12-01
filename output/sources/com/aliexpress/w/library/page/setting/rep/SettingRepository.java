package com.aliexpress.w.library.page.setting.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import com.alibaba.arch.c;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.global.payment.ui.viewholder2.q0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.setting.bean.SettingDTO;
import com.aliexpress.w.library.page.setting.source.SettingDataSource;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SettingRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SettingDataSource f40885a;

    public SettingRepository(@NotNull SettingDataSource settingDataSource) {
        this.f40885a = settingDataSource;
    }

    public static void a(SettingRepository$getStartData$1$1 settingRepository$getStartData$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1503480788")) {
            iSurgeon.surgeon$dispatch("-1503480788", new Object[]{settingRepository$getStartData$1$1, obj});
        } else {
            settingRepository$getStartData$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<SettingDTO>> b(@NotNull Map<String, String> params) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361800972")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1361800972", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.f11432e, null));
        d0Var.n(this.f40885a.i(params), new q0(new l<c<SettingDTO>, kotlin.l>() { // from class: com.aliexpress.w.library.page.setting.rep.SettingRepository$getStartData$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(c<SettingDTO> cVar) {
                invoke2(cVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(c<SettingDTO> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1270354263")) {
                    iSurgeon2.surgeon$dispatch("-1270354263", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, i12));
        return d0Var;
    }
}
