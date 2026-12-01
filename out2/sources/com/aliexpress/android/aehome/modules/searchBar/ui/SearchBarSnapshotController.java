package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarSnapshotController {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hw.e a;

    @NotNull
    public final Object b;

    public SearchBarSnapshotController(@NotNull hw.e eVar) {
        com.aliexpress.android.aehome.modules.searchBar.b bVar = com.aliexpress.android.aehome.modules.searchBar.b.a;
        this.a = eVar;
        this.b = new Object();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891448956")) {
            iSurgeon.surgeon$dispatch("-891448956", new Object[]{this});
        } else {
            com.aliexpress.android.aehome.modules.searchBar.b.a.c(this.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1] */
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
    public final void b(@NotNull final iw.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031106975")) {
            iSurgeon.surgeon$dispatch("-2031106975", new Object[]{this, cVar});
        } else {
            com.aliexpress.android.aehome.modules.searchBar.b.a.b(this.b, new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m237invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m237invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1369099553")) {
                        iSurgeon2.surgeon$dispatch("-1369099553", new Object[]{this});
                    } else {
                        this.this$0.a.c(cVar);
                    }
                }
            });
        }
    }
}
