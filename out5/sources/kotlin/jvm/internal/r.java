package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.4")
@SourceDebugExtension({"SMAP\nTypeParameterReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterReference.kt\nkotlin/jvm/internal/TypeParameterReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class r implements kotlin.reflect.q {

    @Nullable
    public final Object a;

    @NotNull
    public final String b;

    @NotNull
    public final KVariance c;

    @Nullable
    public volatile List<? extends kotlin.reflect.p> d;

    public r(@Nullable Object obj, @NotNull String name, @NotNull KVariance variance) {
        i.f(name, "name");
        i.f(variance, "variance");
        this.a = obj;
        this.b = name;
        this.c = variance;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (i.a(this.a, rVar.a)) {
            return i.a(this.b, rVar.b);
        }
        return false;
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final String getName() {
        return this.b;
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final List<kotlin.reflect.p> getUpperBounds() {
        List list = this.d;
        if (list != null) {
            return list;
        }
        m mVar = l.a;
        List<kotlin.reflect.p> listB = kotlin.collections.q.b(mVar.typeOf(mVar.getOrCreateKotlinClass(Object.class), Collections.EMPTY_LIST, true));
        this.d = listB;
        return listB;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final KVariance i() {
        return this.c;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = q.a[this.c.ordinal()];
        if (i == 1) {
            kotlin.l lVar = kotlin.l.a;
        } else if (i == 2) {
            sb.append("in ");
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("out ");
        }
        sb.append(this.b);
        return sb.toString();
    }
}
