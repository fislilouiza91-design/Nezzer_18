package com.lazada.msg.ui.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSpmPageTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpmPageTrackHelper.kt\ncom/lazada/msg/ui/util/SpmPageTrackHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Context.kt\ncom/lazada/msg/ui/util/ContextKt\n*L\n1#1,84:1\n1#2:85\n16#3,8:86\n*S KotlinDebug\n*F\n+ 1 SpmPageTrackHelper.kt\ncom/lazada/msg/ui/util/SpmPageTrackHelper\n*L\n58#1:86,8\n*E\n"})
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k0 a = new k0();

    @Nullable
    public static androidx.collection.a<View, ke.f> b;

    @JvmStatic
    @Nullable
    public static final ke.f b(@NotNull View view) {
        ke.f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415130897")) {
            return (ke.f) iSurgeon.surgeon$dispatch("-415130897", new Object[]{view});
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        Context context = view.getContext();
        Context context2 = null;
        if (context != null) {
            Context baseContext = context;
            while (!(baseContext instanceof Activity)) {
                baseContext = baseContext instanceof ContextWrapper ? ((ContextWrapper) baseContext).getBaseContext() : null;
                if (baseContext == null) {
                    baseContext = null;
                    break;
                }
            }
            FragmentActivity fragmentActivity = (Activity) baseContext;
            if (fragmentActivity == null) {
                while (!(context instanceof ke.f)) {
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                    if (context == null) {
                        return (ke.f) context2;
                    }
                }
                context2 = context;
                return (ke.f) context2;
            }
            if (fragmentActivity instanceof FragmentActivity) {
                k0 k0Var = a;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1386409496")) {
                    fVar = (ke.f) iSurgeon2.surgeon$dispatch("1386409496", new Object[]{k0Var, view, fragmentActivity2});
                } else {
                    androidx.collection.a<View, ke.f> aVar = b;
                    if (aVar == null) {
                        aVar = new androidx.collection.a<>();
                        b = aVar;
                    }
                    aVar.clear();
                    k0Var.a(fragmentActivity2.getSupportFragmentManager().c.f(), aVar);
                    View viewFindViewById = fragmentActivity2.findViewById(R.id.content);
                    ke.f fVar2 = null;
                    while (!view.equals(viewFindViewById) && (fVar2 = (ke.f) aVar.get(view)) == null && (view.getParent() instanceof View)) {
                        Object parent = view.getParent();
                        kotlin.jvm.internal.i.d(parent, "null cannot be cast to non-null type android.view.View");
                        view = (View) parent;
                    }
                    fVar = fVar2;
                    aVar.clear();
                }
                if (fVar != null) {
                    return fVar;
                }
            }
            if (fragmentActivity instanceof ke.f) {
                return (ke.f) fragmentActivity;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final ke.f c(@NotNull Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577458705")) {
            return (ke.f) iSurgeon.surgeon$dispatch("577458705", new Object[]{fragment});
        }
        kotlin.jvm.internal.i.f(fragment, "fragment");
        if (fragment instanceof ke.f) {
            ke.f fVar = (ke.f) fragment;
            if (fVar.needTrack()) {
                return fVar;
            }
        }
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment != null) {
            return c(parentFragment);
        }
        ke.f activity = fragment.getActivity();
        if (activity instanceof ke.f) {
            return activity;
        }
        return null;
    }

    public final void a(Collection collection, androidx.collection.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132347402")) {
            iSurgeon.surgeon$dispatch("-1132347402", new Object[]{this, collection, aVar});
            return;
        }
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ke.f fVar = (Fragment) it.next();
            View view = fVar.getView();
            if (view != null) {
                if ((fVar instanceof ke.f) && fVar.needTrack()) {
                    aVar.put(view, fVar);
                }
                a(fVar.getChildFragmentManager().c.f(), aVar);
            }
        }
    }
}
