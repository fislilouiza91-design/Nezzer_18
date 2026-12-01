package te1;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.setting.rep.SettingRepository;
import i2.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import ue1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SettingRepository a;

    public a(@NotNull SettingRepository settingRepository) {
        this.a = settingRepository;
    }

    public final /* synthetic */ v0 a(Class cls, c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880337818")) {
            return (T) iSurgeon.surgeon$dispatch("880337818", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new b(this.a);
    }
}
