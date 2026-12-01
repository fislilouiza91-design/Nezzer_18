package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class s1 extends z {
    @NotNull
    public abstract s1 m0();

    @Override // kotlinx.coroutines.z
    @NotNull
    public String toString() {
        s1 s1VarM0;
        String str;
        ax1.b bVar = q0.f60131a;
        s1 s1Var = kotlinx.coroutines.internal.u.f60092a;
        if (this == s1Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                s1VarM0 = s1Var.m0();
            } catch (UnsupportedOperationException unused) {
                s1VarM0 = null;
            }
            str = this == s1VarM0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + g0.a(this);
    }
}
