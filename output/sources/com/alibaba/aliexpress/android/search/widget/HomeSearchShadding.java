package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import android.view.ViewGroup;
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.w;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.widget.ISearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HomeSearchShadding implements ISearchBar, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void attatchParent(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069219137")) {
            iSurgeon.surgeon$dispatch("-1069219137", new Object[]{this, viewGroup});
        }
    }

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843193901")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("843193901", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void offsetHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99327670")) {
            iSurgeon.surgeon$dispatch("99327670", new Object[]{this, Integer.valueOf(i12)});
        }
    }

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
    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void onDestroy(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052741984")) {
            iSurgeon.surgeon$dispatch("2052741984", new Object[]{this, context});
            return;
        }
        try {
            if (context instanceof x) {
                ((x) context).getLifecycle().c(this);
            }
        } catch (Exception e12) {
            ph.e.i("HomeSearchShadding", a8.a.a("", e12));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806222757")) {
            iSurgeon.surgeon$dispatch("-1806222757", new Object[]{this});
        }
    }

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void removeFromParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529130193")) {
            iSurgeon.surgeon$dispatch("-1529130193", new Object[]{this});
        }
    }

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void showNewHomeSearchBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744054942")) {
            iSurgeon.surgeon$dispatch("1744054942", new Object[]{this});
        }
    }

    @Override // com.aliexpress.module.search.service.widget.ISearchBar
    public final void showNewHomeSearchBar(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768825866")) {
            iSurgeon.surgeon$dispatch("-1768825866", new Object[]{this, Boolean.valueOf(z12)});
        }
    }
}
