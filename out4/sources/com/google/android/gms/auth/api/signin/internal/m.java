package com.google.android.gms.auth.api.signin.internal;

import androidx.fragment.app.FragmentActivity;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements j2.a.a {
    public final /* synthetic */ SignInHubActivity a;

    public /* synthetic */ m(SignInHubActivity signInHubActivity) {
        this.a = signInHubActivity;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.google.android.gms.auth.api.signin.internal.SignInHubActivity] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final /* bridge */ /* synthetic */ void b(k2.c cVar, Object obj) {
        ?? r2 = this.a;
        r2.setResult(r2.d, r2.e);
        r2.finish();
    }

    public final k2.c c(int i) {
        FragmentActivity fragmentActivity = this.a;
        Set set = com.google.android.gms.common.api.e.a;
        synchronized (set) {
        }
        return new d(fragmentActivity, set);
    }

    public final void a(k2.c cVar) {
    }
}
