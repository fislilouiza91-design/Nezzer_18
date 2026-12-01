package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchTitleAHEPreloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchTitleAHEPreloadManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/optimize/SearchTitleAHEPreloadManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f7076a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<Integer, ConcurrentHashMap<String, a>> f7077b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f7078c;

    static {
        new Handler(Looper.getMainLooper());
        f7078c = true;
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
    public final boolean a(@NotNull String str, @Nullable x0 x0Var, @Nullable FrameLayout frameLayout, @Nullable Context context, @NotNull JSONObject jSONObject) {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435610842")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-435610842", new Object[]{this, str, x0Var, frameLayout, context, jSONObject, null})).booleanValue();
        }
        i.f(jSONObject, AHEScrollableLayout.MSG_PROPERTY_data);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "177682761") ? ((Boolean) iSurgeon2.surgeon$dispatch("177682761", new Object[]{this})).booleanValue() : f7078c) {
            try {
                ConcurrentHashMap<Integer, ConcurrentHashMap<String, a>> concurrentHashMap = f7077b;
                ConcurrentHashMap<String, a> concurrentHashMap2 = concurrentHashMap.get(context != null ? Integer.valueOf(context.hashCode()) : null);
                a aVar = concurrentHashMap2 != null ? concurrentHashMap2.get(str) : null;
                if (i.a(JSON.toJSONString(jSONObject), aVar != null ? aVar.a() : null)) {
                    if ((aVar != null ? aVar.b() : null) != null) {
                        if (frameLayout != null) {
                            frameLayout.removeAllViews();
                        }
                        if (frameLayout != null) {
                            frameLayout.addView(aVar.b());
                        }
                        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
                            aHEngineH.F(aVar.b());
                        }
                        AHERootView aHERootViewB = aVar.b();
                        View rootView = aHERootViewB != null ? aHERootViewB.getRootView() : null;
                        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
                        if (viewGroup != null) {
                            f7076a.b(viewGroup);
                        }
                        return true;
                    }
                } else {
                    ConcurrentHashMap<String, a> concurrentHashMap3 = concurrentHashMap.get(context != null ? Integer.valueOf(context.hashCode()) : null);
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.clear();
                    }
                    concurrentHashMap.remove(Integer.valueOf(context != null ? context.hashCode() : 0));
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void b(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077909475")) {
            iSurgeon.surgeon$dispatch("2077909475", new Object[]{this, viewGroup});
            return;
        }
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof AHENativeRecyclerView) {
                ((AHENativeRecyclerView) childAt).setNestedScrollingEnabled(false);
                return;
            }
            if (childAt instanceof ViewGroup) {
                b((ViewGroup) childAt);
            }
            if (i10 == childCount) {
                return;
            } else {
                i10++;
            }
        }
    }
}
