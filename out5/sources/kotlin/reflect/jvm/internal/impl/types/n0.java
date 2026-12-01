package kotlin.reflect.jvm.internal.impl.types;

import com.uc.crashsdk.export.ExitType;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n0 extends s1 implements rw1.f, rw1.g {
    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public abstract n0 J0(boolean z);

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public abstract n0 L0(@NotNull c1 c1Var);

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<rv1.c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            kotlin.text.s.d(sb, "[", kotlin.reflect.jvm.internal.impl.renderer.m.c.x(it.next(), null), "] ");
        }
        sb.append(F0());
        if (!D0().isEmpty()) {
            kotlin.collections.y.M(D0(), sb, ", ", "<", ">", null, ExitType.UNEXP_REASON_FREEZER);
        }
        if (G0()) {
            sb.append("?");
        }
        return sb.toString();
    }
}
