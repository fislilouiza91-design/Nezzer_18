package ax;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import d5.g;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public final x0 b;

    @Nullable
    public final yw.a c;

    /* JADX INFO: renamed from: ax.a$a, reason: collision with other inner class name */
    public static final class C0005a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ FrameLayout c;
        public final /* synthetic */ Context d;

        public C0005a(JSONObject jSONObject, FrameLayout frameLayout, Context context) {
            this.b = jSONObject;
            this.c = frameLayout;
            this.d = context;
        }

        public final void onNotificationListener(@Nullable d5.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1610868870")) {
                iSurgeon.surgeon$dispatch("1610868870", new Object[]{this, cVar});
                return;
            }
            ArrayList arrayList = cVar.a;
            FrameLayout frameLayout = this.c;
            if (arrayList == null || arrayList.size() <= 0) {
                if (frameLayout == null) {
                    return;
                }
                frameLayout.setVisibility(8);
            } else {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) cVar.a.get(0);
                i.e(aHETemplateItem, "downloadTemplate");
                a.this.d(this.b, aHETemplateItem, frameLayout, this.d);
            }
        }
    }

    public a(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable yw.a aVar) {
        i.f(frameLayout, "container");
        this.a = frameLayout;
        this.b = x0Var;
        this.c = aVar;
        i.e(frameLayout.getContext(), "container.context");
    }

    public final void a(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865034157")) {
            iSurgeon.surgeon$dispatch("865034157", new Object[]{this, viewGroup});
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AHENativeRecyclerView childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AHENativeRecyclerView) {
                childAt.setNestedScrollingEnabled(false);
                return;
            } else {
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt);
                }
            }
        }
    }

    public final void b(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233392229")) {
            iSurgeon.surgeon$dispatch("-1233392229", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context});
            return;
        }
        x0 x0Var = this.b;
        if (x0Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        x0Var.o(new C0005a(jSONObject, frameLayout, context));
        x0Var.e(arrayList);
    }

    public final void c(@Nullable JSONObject jSONObject, @Nullable AHETemplateItem aHETemplateItem, @Nullable Context context) {
        x0 x0Var;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092852589")) {
            iSurgeon.surgeon$dispatch("-1092852589", new Object[]{this, jSONObject, aHETemplateItem, context});
            return;
        }
        if (jSONObject == null || context == null || (x0Var = this.b) == null || aHETemplateItem == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2068356678")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2068356678", new Object[]{this, aHETemplateItem})).booleanValue();
        } else if (aHETemplateItem.name == null || aHETemplateItem.templateUrl == null || aHETemplateItem.version == 0) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            aHETemplateItem = null;
        }
        if (aHETemplateItem != null) {
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            FrameLayout frameLayout = this.a;
            if (aHETemplateItemF == null) {
                b(jSONObject, aHETemplateItem, frameLayout, context);
            } else if (aHETemplateItemF.version != aHETemplateItem.version) {
                b(jSONObject, aHETemplateItem, frameLayout, context);
            } else {
                d(jSONObject, aHETemplateItemF, frameLayout, context);
            }
        }
    }

    public final void d(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451812918")) {
            iSurgeon.surgeon$dispatch("451812918", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context});
            return;
        }
        x0 x0Var = this.b;
        if (x0Var == null) {
            return;
        }
        try {
            f0 f0VarD = x0Var.d(context, frameLayout, aHETemplateItem);
            i.e(f0VarD, "engine.createView(context, rootView, templateItem)");
            if (f0VarD.a != null) {
                int iB = (int) ((1 - CommonSearchBar.STYLE_ALPHA_TRANSPARENT) * f.a.b(context));
                AHERootView aHERootView = (AHERootView) f0VarD.a;
                x0Var.h().X(context, aHERootView, aHERootView.getAHETemplateItem(), jSONObject, -1, new AHERenderOptions.a().k(View.MeasureSpec.makeMeasureSpec(iB, 1073741824)).j(this.c).a());
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                if (frameLayout != null) {
                    frameLayout.addView(aHERootView);
                }
                x0Var.h().F(aHERootView);
                View rootView = aHERootView.getRootView();
                ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
                if (viewGroup != null) {
                    a(viewGroup);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
