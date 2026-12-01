package com.alibaba.aliexpress.android.search.core.header.mindbar.ahe;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.aliexpress.android.search.core.header.mindbar.ahe.AHEViewCreator;
import com.alibaba.aliexpress.android.search.core.monitor.optimize.d;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d5.c;
import d5.g;
import java.util.ArrayList;
import k8.b;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAHEViewCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEViewCreator.kt\ncom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHEViewCreator\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,265:1\n23#2,5:266\n23#2,5:271\n23#2,5:276\n*S KotlinDebug\n*F\n+ 1 AHEViewCreator.kt\ncom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHEViewCreator\n*L\n117#1:266,5\n126#1:271,5\n130#1:276,5\n*E\n"})
public final class AHEViewCreator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final x0 f6983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f6984b = f.b(new kv1.a<x0>() { // from class: com.alibaba.aliexpress.android.search.core.header.mindbar.ahe.AHEViewCreator$engineRouter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m110invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1266754210") ? (x0) iSurgeon.surgeon$dispatch("-1266754210", new Object[]{this}) : b.f14397a.c();
        }
    });

    @SourceDebugExtension({"SMAP\nAHEViewCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEViewCreator.kt\ncom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHEViewCreator$downloadTemplate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n1855#2,2:266\n*S KotlinDebug\n*F\n+ 1 AHEViewCreator.kt\ncom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHEViewCreator$downloadTemplate$1\n*L\n88#1:266,2\n*E\n"})
    public static final class a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FrameLayout f6985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHEViewCreator f6986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHETemplateItem f6987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ JSONObject f6988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f6989e;

        public a(Context context, FrameLayout frameLayout, AHETemplateItem aHETemplateItem, AHEViewCreator aHEViewCreator, JSONObject jSONObject) {
            this.f6985a = frameLayout;
            this.f6986b = aHEViewCreator;
            this.f6987c = aHETemplateItem;
            this.f6988d = jSONObject;
            this.f6989e = context;
        }

        @Override // d5.g
        public final void onNotificationListener(@Nullable c cVar) {
            RecyclerView.Adapter adapter;
            boolean z10 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "552464696")) {
                iSurgeon.surgeon$dispatch("552464696", new Object[]{this, cVar});
                return;
            }
            ArrayList<AHETemplateItem> arrayList = cVar.f12778a;
            AHEViewCreator aHEViewCreator = this.f6986b;
            FrameLayout frameLayout = this.f6985a;
            if (arrayList != null && arrayList.size() > 0) {
                for (AHETemplateItem aHETemplateItem : arrayList) {
                    if (i.a(aHETemplateItem.name, this.f6987c.name)) {
                        aHEViewCreator.d(this.f6988d, aHETemplateItem, frameLayout, this.f6989e);
                        ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
                        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
                        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                        }
                        z10 = true;
                    }
                }
                if (!z10 && frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            } else if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            aHEViewCreator.g().w(this);
        }
    }

    public AHEViewCreator(@Nullable x0 x0Var) {
        this.f6983a = x0Var;
    }

    public static l a(final AHEViewCreator aHEViewCreator, final Context context, final FrameLayout frameLayout, final AHETemplateItem aHETemplateItem, final JSONObject jSONObject, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362331749")) {
            return (l) iSurgeon.surgeon$dispatch("362331749", new Object[]{aHEViewCreator, context, frameLayout, aHETemplateItem, jSONObject, eVar});
        }
        i.f(aHEViewCreator, "this$0");
        i.f(context, "$context");
        i.f(jSONObject, "$data");
        try {
            f0<AHERootView> f0VarD = aHEViewCreator.g().d(context, frameLayout, aHETemplateItem);
            i.e(f0VarD, "getPageAheEngine().creat…rootView, dxTemplateItem)");
            AHERootView aHERootView = f0VarD.f5124a;
            if (aHERootView != null) {
                final AHERootView aHERootView2 = aHERootView;
                final f0<AHERootView> f0VarX = aHEViewCreator.g().h().X(context, aHERootView2, aHERootView2.getAHETemplateItem(), jSONObject, -1, new AHERenderOptions.a().j(null).a());
                if (f0VarX.c()) {
                    com.aliexpress.service.utils.l.c("DXViewCreator", "Render error: " + f0VarX.a(), new Object[0]);
                }
                if (context instanceof Activity) {
                    ((Activity) context).runOnUiThread(new Runnable() { // from class: e9.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            AHETemplateItem aHETemplateItem2 = aHETemplateItem;
                            AHEViewCreator.c(context, f0VarX, frameLayout, aHERootView2, aHEViewCreator, jSONObject, aHETemplateItem2);
                        }
                    });
                }
            }
        } catch (Exception unused) {
            if (context instanceof Activity) {
                ((Activity) context).runOnUiThread(new Runnable() { // from class: e9.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AHEViewCreator.b(context, frameLayout, aHETemplateItem, aHEViewCreator, jSONObject);
                    }
                });
            }
        }
        return l.a;
    }

    public static void b(Context context, FrameLayout frameLayout, AHETemplateItem aHETemplateItem, AHEViewCreator aHEViewCreator, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193148712")) {
            iSurgeon.surgeon$dispatch("-193148712", new Object[]{context, aHEViewCreator, jSONObject, aHETemplateItem, frameLayout});
            return;
        }
        i.f(context, "$context");
        i.f(aHEViewCreator, "this$0");
        i.f(jSONObject, "$data");
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        aHEViewCreator.i(jSONObject, aHETemplateItem, frameLayout, context);
    }

    public static void c(Context context, f0 f0Var, FrameLayout frameLayout, AHERootView aHERootView, AHEViewCreator aHEViewCreator, JSONObject jSONObject, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853919919")) {
            iSurgeon.surgeon$dispatch("-853919919", new Object[]{context, f0Var, frameLayout, aHERootView, aHEViewCreator, jSONObject, aHETemplateItem});
            return;
        }
        i.f(context, "$context");
        i.f(aHEViewCreator, "this$0");
        i.f(jSONObject, "$data");
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        if (f0Var.c()) {
            aHEViewCreator.i(jSONObject, aHETemplateItem, frameLayout, context);
            return;
        }
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (frameLayout != null) {
            frameLayout.addView(aHERootView);
        }
        aHEViewCreator.g().h().F(aHERootView);
        View rootView = aHERootView != null ? aHERootView.getRootView() : null;
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup != null) {
            aHEViewCreator.e(viewGroup);
        }
    }

    public static void h(Context context, FrameLayout frameLayout, AHETemplateItem aHETemplateItem, AHEViewCreator aHEViewCreator, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992325021")) {
            iSurgeon.surgeon$dispatch("992325021", new Object[]{aHEViewCreator, jSONObject, aHETemplateItem, context, frameLayout, Boolean.FALSE, null});
            return;
        }
        if (frameLayout == null || jSONObject == null || aHETemplateItem == null || context == null || aHETemplateItem.name == null || aHETemplateItem.templateUrl == null || aHETemplateItem.version == 0) {
            return;
        }
        AHETemplateItem aHETemplateItemF = aHEViewCreator.g().f(aHETemplateItem);
        if (aHETemplateItemF == null) {
            aHEViewCreator.f(jSONObject, aHETemplateItem, frameLayout, context);
        } else if (aHETemplateItemF.version != aHETemplateItem.version) {
            aHEViewCreator.f(jSONObject, aHETemplateItem, frameLayout, context);
        } else {
            aHEViewCreator.d(jSONObject, aHETemplateItemF, frameLayout, context);
        }
    }

    public final void d(final JSONObject jSONObject, final AHETemplateItem aHETemplateItem, final FrameLayout frameLayout, final Context context) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        String string = null;
        if (InstrumentAPI.support(iSurgeon, "-388038061")) {
            iSurgeon.surgeon$dispatch("-388038061", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context, Boolean.FALSE, null});
            return;
        }
        d dVar = d.f7076a;
        String name = aHETemplateItem.getName();
        i.e(name, "dxTemplateItem.getName()");
        if (dVar.a(name, g(), frameLayout, context, jSONObject)) {
            tb.a.f16105a.a();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-1910956221") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1910956221", new Object[]{this, context, jSONObject, aHETemplateItem, Boolean.FALSE, null})).booleanValue() : false)) {
            if (!tb.a.f16105a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            i(jSONObject, aHETemplateItem, frameLayout, context);
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "783963161")) {
            iSurgeon3.surgeon$dispatch("783963161", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context, Boolean.FALSE});
            return;
        }
        try {
            RemoteImageView remoteImageView = new RemoteImageView(context);
            remoteImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, (ScreenUtil.getScreenWidth(context) * 32) / 375));
            remoteImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            JSONObject jSONObject3 = jSONObject.getJSONObject("model");
            if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject("content")) != null) {
                string = jSONObject2.getString("bgdImage");
            }
            remoteImageView.load(string);
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            if (frameLayout != null) {
                frameLayout.addView(remoteImageView);
            }
            d61.e.b().b(new d61.f.a() { // from class: e9.b
                public final Object run(d61.f.b bVar) {
                    AHETemplateItem aHETemplateItem2 = aHETemplateItem;
                    return AHEViewCreator.a(this, context, frameLayout, aHETemplateItem2, jSONObject, (d61.f.e) bVar);
                }
            });
        } catch (Exception unused) {
            i(jSONObject, aHETemplateItem, frameLayout, context);
        }
    }

    public final void e(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108991291")) {
            iSurgeon.surgeon$dispatch("1108991291", new Object[]{this, viewGroup});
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
                e((ViewGroup) childAt);
            }
            if (i10 == childCount) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void f(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134085453")) {
            iSurgeon.surgeon$dispatch("2134085453", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        g().o(new a(context, frameLayout, aHETemplateItem, this, jSONObject));
        g().e(arrayList);
    }

    public final x0 g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975592140")) {
            return (x0) iSurgeon.surgeon$dispatch("-1975592140", new Object[]{this});
        }
        x0 x0Var = this.f6983a;
        if (x0Var != null) {
            return x0Var;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1973766060") ? (x0) iSurgeon2.surgeon$dispatch("-1973766060", new Object[]{this}) : (x0) this.f6984b.getValue();
    }

    public final void i(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260081392")) {
            iSurgeon.surgeon$dispatch("260081392", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context});
            return;
        }
        try {
            f0<AHERootView> f0VarD = g().d(context, frameLayout, aHETemplateItem);
            i.e(f0VarD, "getPageAheEngine().creat…rootView, dxTemplateItem)");
            AHERootView aHERootView = f0VarD.f5124a;
            if (aHERootView != null) {
                AHERootView aHERootView2 = aHERootView;
                f0<AHERootView> f0VarX = g().h().X(context, aHERootView2, aHERootView2.getAHETemplateItem(), jSONObject, -1, new AHERenderOptions.a().j(null).a());
                if (f0VarX.c()) {
                    com.aliexpress.service.utils.l.c("DXViewCreator", "Render error: " + f0VarX.a(), new Object[0]);
                }
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                if (frameLayout != null) {
                    frameLayout.addView(aHERootView2);
                }
                g().h().F(aHERootView2);
                View rootView = aHERootView2.getRootView();
                ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
                if (viewGroup != null) {
                    e(viewGroup);
                }
            }
        } catch (Exception unused) {
        }
    }
}
