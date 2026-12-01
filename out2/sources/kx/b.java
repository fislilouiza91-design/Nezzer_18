package kx;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    public b(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    public final void a(@NotNull List list, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360776452")) {
            iSurgeon.surgeon$dispatch("1360776452", new Object[]{this, map, list});
            return;
        }
        i.f(map, "templateMap");
        i.f(list, "forceTemplateList");
        a.a.b(this.a, map, list);
    }

    @Nullable
    public final Long b(long j, @NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1833071356")) {
            return (Long) iSurgeon.surgeon$dispatch("-1833071356", new Object[]{this, str, Long.valueOf(j)});
        }
        i.f(str, "templateName");
        x0 x0Var = this.a;
        if (x0Var == null) {
            return null;
        }
        try {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = str;
            aHETemplateItem.version = j;
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            obj = Result.constructor-impl(aHETemplateItemF != null ? Long.valueOf(aHETemplateItemF.version) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (Long) (Result.isFailure-impl(obj) ? null : obj);
    }
}
