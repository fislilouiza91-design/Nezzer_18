package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarSnapshotController {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final hw.e f17836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f17837b;

    public SearchBarSnapshotController(@NotNull hw.e eVar) {
        com.aliexpress.android.aehome.modules.searchBar.b bVar = com.aliexpress.android.aehome.modules.searchBar.b.f17830a;
        this.f17836a = eVar;
        this.f17837b = new Object();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891448956")) {
            iSurgeon.surgeon$dispatch("-891448956", new Object[]{this});
        } else {
            com.aliexpress.android.aehome.modules.searchBar.b.f17830a.c(this.f17837b);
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
            com.aliexpress.android.aehome.modules.searchBar.b.f17830a.b(this.f17837b, new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1369099553")) {
                        iSurgeon2.surgeon$dispatch("-1369099553", new Object[]{this});
                    } else {
                        this.this$0.f17836a.c(cVar);
                    }
                }
            });
        }
    }
}
