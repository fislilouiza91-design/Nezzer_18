package rv1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f67676a;

    public b(@NotNull g gVar) {
        if (gVar != null) {
            this.f67676a = gVar;
        } else {
            Z(0);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i12) {
        String str = i12 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i12 != 1 ? 3 : 2];
        if (i12 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i12 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i12 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i12 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // rv1.a
    @NotNull
    public g getAnnotations() {
        g gVar = this.f67676a;
        if (gVar != null) {
            return gVar;
        }
        Z(1);
        throw null;
    }
}
