package com.aliexpress.android.aesearch.srp.module.direct;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import j00.c;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import u00.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DirectJumpModule extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "direct";

    @NotNull
    public final a d = new a();

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1718116755") ? (String) iSurgeon.surgeon$dispatch("1718116755", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.aesearch.srp.module.direct.DirectJumpModule$handleDirectJump$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(@NotNull t00.a aVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359879800")) {
            iSurgeon.surgeon$dispatch("-1359879800", new Object[]{this, aVar, str});
            return;
        }
        i.f(aVar, "directModel");
        i.f(str, "keyword");
        this.d.a(aVar, str, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.direct.DirectJumpModule$handleDirectJump$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m527invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m527invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-413323405")) {
                    iSurgeon2.surgeon$dispatch("-413323405", new Object[]{this});
                } else {
                    this.this$0.k(null, "event_direct_jump_fallback");
                }
            }
        });
    }
}
