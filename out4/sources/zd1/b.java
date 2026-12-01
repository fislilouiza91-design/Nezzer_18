package zd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import lt.e;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b implements e.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    public b(@NotNull String str) {
        this.a = str;
    }

    @Nullable
    public abstract a c(@NotNull IDMComponent iDMComponent);

    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423745468")) {
            return (a) iSurgeon.surgeon$dispatch("-1423745468", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "component");
        String strB = f.b(iDMComponent);
        String str = this.a;
        if (i.a(strB, str) || str.equals(iDMComponent.getTag())) {
            return c(iDMComponent);
        }
        return null;
    }
}
