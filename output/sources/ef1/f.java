package ef1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf1.b f52181b = new uf1.b();

    @Nullable
    public final <T> T b(@NonNull e<T> eVar) {
        uf1.b bVar = this.f52181b;
        return bVar.containsKey(eVar) ? (T) bVar.get(eVar) : eVar.f52177a;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f52181b.equals(((f) obj).f52181b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.f52181b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f52181b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        for (int i12 = 0; i12 < this.f52181b.size(); i12++) {
            e eVar = (e) this.f52181b.keyAt(i12);
            V vValueAt = this.f52181b.valueAt(i12);
            e.b<T> bVar = eVar.f52178b;
            if (eVar.f52180d == null) {
                eVar.f52180d = eVar.f52179c.getBytes(c.f52174a);
            }
            bVar.a(eVar.f52180d, vValueAt, messageDigest);
        }
    }
}
