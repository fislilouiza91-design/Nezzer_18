package ue1;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.setting.bean.SettingDTO;
import com.aliexpress.w.library.page.setting.rep.SettingRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SettingRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final d0 c;

    public b(@NotNull SettingRepository settingRepository) {
        this.a = settingRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        e0Var.m(new LinkedHashMap());
        this.b = e0Var;
        this.c = u0.c(e0Var, new h1.a() { // from class: ue1.a
            public final Object apply(Object obj) {
                return b.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(b bVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777370463")) {
            return (LiveData) iSurgeon.surgeon$dispatch("777370463", new Object[]{bVar, map});
        }
        i.f(bVar, "this$0");
        i.e(map, "it");
        return bVar.a.b(map);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<SettingDTO>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2111774567") ? (LiveData) iSurgeon.surgeon$dispatch("-2111774567", new Object[]{this}) : this.c;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637736494")) {
            iSurgeon.surgeon$dispatch("-1637736494", new Object[]{this});
        } else {
            e0<Map<String, String>> e0Var = this.b;
            e0Var.m(e0Var.d());
        }
    }
}
