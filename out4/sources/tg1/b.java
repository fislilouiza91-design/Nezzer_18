package tg1;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.ml.ModelManager;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {

    @NotNull
    public static final HashMap m = i0.g(new Pair[]{new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias")});

    @NotNull
    public final a a;

    @NotNull
    public final a b;

    @NotNull
    public final a c;

    @NotNull
    public final a d;

    @NotNull
    public final a e;

    @NotNull
    public final a f;

    @NotNull
    public final a g;

    @NotNull
    public final a h;

    @NotNull
    public final a i;

    @NotNull
    public final a j;

    @NotNull
    public final a k;

    @NotNull
    public final HashMap l;

    public b() {
        throw null;
    }

    public b(HashMap map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.a = (a) obj;
        int i = e.a;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.b = e.l((a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.c = e.l((a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.d = e.l((a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.e = (a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f = (a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.g = (a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.h = e.k((a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.i = e.k((a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.j = (a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.k = (a) obj11;
        this.l = new HashMap();
        for (String str : o.A(new String[]{ModelManager.Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager.Task.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strL = i.l(".weight", str);
            String strL2 = i.l(".bias", str);
            a aVar = (a) map.get(strL);
            a aVar2 = (a) map.get(strL2);
            if (aVar != null) {
                this.l.put(strL, e.k(aVar));
            }
            if (aVar2 != null) {
                this.l.put(strL2, aVar2);
            }
        }
    }

    @Nullable
    public final a a(@NotNull a aVar, @NotNull String[] strArr, @NotNull String str) {
        if (!dh1.a.b(this)) {
            try {
                i.f(str, "task");
                int i = e.a;
                a aVarC = e.c(e.e(strArr, this.a), this.b);
                e.a(aVarC, this.e);
                e.i(aVarC);
                a aVarC2 = e.c(aVarC, this.c);
                e.a(aVarC2, this.f);
                e.i(aVarC2);
                a aVarG = e.g(aVarC2, 2);
                a aVarC3 = e.c(aVarG, this.d);
                e.a(aVarC3, this.g);
                e.i(aVarC3);
                a aVarG2 = e.g(aVarC, aVarC.a[1]);
                a aVarG3 = e.g(aVarG, aVarG.a[1]);
                a aVarG4 = e.g(aVarC3, aVarC3.a[1]);
                e.f(aVarG2);
                e.f(aVarG3);
                e.f(aVarG4);
                a aVarD = e.d(e.b(new a[]{aVarG2, aVarG3, aVarG4, aVar}), this.h, this.j);
                e.i(aVarD);
                a aVarD2 = e.d(aVarD, this.i, this.k);
                e.i(aVarD2);
                HashMap map = this.l;
                a aVar2 = (a) map.get(i.l(".weight", str));
                a aVar3 = (a) map.get(i.l(".bias", str));
                if (aVar2 != null && aVar3 != null) {
                    a aVarD3 = e.d(aVarD2, aVar2, aVar3);
                    e.j(aVarD3);
                    return aVarD3;
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }
}
