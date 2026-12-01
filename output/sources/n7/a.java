package n7;

import com.alibaba.ability.a;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T extends com.alibaba.ability.a> implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<T> f62768a;

    @JvmOverloads
    public a(@NotNull Class<T> abilityClass) {
        i.g(abilityClass, "abilityClass");
        this.f62768a = abilityClass;
    }
}
