package com.aliexpress.android.aehome.modules.topBar.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase;
import kv1.l;
import lw.d;
import lw.g;
import lw.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TopBarViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TopBarUseCase a;

    @NotNull
    public final e0<i> b;

    @Nullable
    public g c;

    public TopBarViewModel(@NotNull TopBarUseCase topBarUseCase) {
        this.a = topBarUseCase;
        this.b = new e0<>(topBarUseCase.c());
    }

    @NotNull
    public final LiveData<i> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1629142679") ? (LiveData) iSurgeon.surgeon$dispatch("-1629142679", new Object[]{this}) : this.b;
    }

    @Nullable
    public final g b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744148089")) {
            return (g) iSurgeon.surgeon$dispatch("1744148089", new Object[]{this});
        }
        g gVar = this.c;
        return gVar == null ? this.a.e() : gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onGlobalCoinAmountChanged$1] */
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
    public final void c(@Nullable String str, @Nullable Long l, @Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713788777")) {
            iSurgeon.surgeon$dispatch("-1713788777", new Object[]{this, str, l, bool});
        } else {
            this.a.f(str, l, bool, new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onGlobalCoinAmountChanged$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1442049832")) {
                        iSurgeon2.surgeon$dispatch("1442049832", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209478517")) {
            iSurgeon.surgeon$dispatch("-209478517", new Object[]{this});
        } else {
            this.a.j(new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onHomeDataReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1376598336")) {
                        iSurgeon2.surgeon$dispatch("1376598336", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803146802")) {
            iSurgeon.surgeon$dispatch("1803146802", new Object[]{this});
        } else {
            this.a.j(new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onPageVisible$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1288684691")) {
                        iSurgeon2.surgeon$dispatch("-1288684691", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onPigCacheReceived$1] */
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
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231159453")) {
            iSurgeon.surgeon$dispatch("1231159453", new Object[]{this, dVar});
        } else {
            this.a.g(dVar, new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onPigCacheReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2075382603")) {
                        iSurgeon2.surgeon$dispatch("-2075382603", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onThemeChanged$1] */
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
    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830994858")) {
            iSurgeon.surgeon$dispatch("830994858", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.h(z, new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onThemeChanged$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-635908385")) {
                        iSurgeon2.surgeon$dispatch("-635908385", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onTopBarFloorDataReceived$1] */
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
    public final void h(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683915541")) {
            iSurgeon.surgeon$dispatch("1683915541", new Object[]{this, gVar});
        } else {
            this.c = gVar;
            this.a.a(gVar, new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onTopBarFloorDataReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1821216105")) {
                        iSurgeon2.surgeon$dispatch("-1821216105", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onUserAssetsUpdated$1] */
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
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666345688")) {
            iSurgeon.surgeon$dispatch("-666345688", new Object[]{this});
        } else {
            this.a.i(new l<i, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel$onUserAssetsUpdated$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull i iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1708318371")) {
                        iSurgeon2.surgeon$dispatch("1708318371", new Object[]{this, iVar});
                    } else {
                        kotlin.jvm.internal.i.f(iVar, "it");
                        this.this$0.b.j(iVar);
                    }
                }
            });
        }
    }
}
