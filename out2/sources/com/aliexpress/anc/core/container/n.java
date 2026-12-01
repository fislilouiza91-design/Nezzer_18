package com.aliexpress.anc.core.container;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.view.ParentRecyclerView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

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
    public final void a(@NotNull Context context, @NotNull ANCContainerView aNCContainerView) {
        ANCCompositionLayout aNCCompositionLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827521315")) {
            iSurgeon.surgeon$dispatch("-1827521315", new Object[]{this, context, aNCContainerView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-677878106")) {
            aNCCompositionLayout = (ANCCompositionLayout) iSurgeon2.surgeon$dispatch("-677878106", new Object[]{this, context});
        } else {
            ANCCompositionLayout aNCCompositionLayout2 = new ANCCompositionLayout(context, null, 0, 4, null);
            aNCCompositionLayout2.setId(2131363461);
            aNCCompositionLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            d0 parentRecyclerView = new ParentRecyclerView(context, null, 0, 6, null);
            parentRecyclerView.setId(2131366109);
            aNCCompositionLayout2.addView((View) parentRecyclerView, new ViewGroup.LayoutParams(-1, -1));
            aNCCompositionLayout = aNCCompositionLayout2;
        }
        aNCContainerView.addView(aNCCompositionLayout);
    }
}
