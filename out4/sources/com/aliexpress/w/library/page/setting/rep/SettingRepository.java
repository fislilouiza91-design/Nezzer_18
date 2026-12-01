package com.aliexpress.w.library.page.setting.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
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

    @NotNull
    public final SettingDataSource a;

    public SettingRepository(@NotNull SettingDataSource settingDataSource) {
        this.a = settingDataSource;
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
    public final LiveData<i<SettingDTO>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361800972")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1361800972", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.i(map), new q0(new l<c<SettingDTO>, kotlin.l>() { // from class: com.aliexpress.w.library.page.setting.rep.SettingRepository$getStartData$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((c<SettingDTO>) obj);
                return kotlin.l.a;
            }

            public final void invoke(c<SettingDTO> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1270354263")) {
                    iSurgeon2.surgeon$dispatch("-1270354263", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 1));
        return d0Var;
    }
}
