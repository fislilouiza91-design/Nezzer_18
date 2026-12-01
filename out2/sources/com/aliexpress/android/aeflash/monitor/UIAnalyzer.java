package com.aliexpress.android.aeflash.monitor;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer;
import com.aliexpress.android.aeflash.monitor.ui.UIAnalyzerError;
import com.aliexpress.android.aeflash.monitor.ui.e;
import com.aliexpress.android.aeflash.monitor.ui.f;
import com.aliexpress.android.aeflash.monitor.ui.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class UIAnalyzer extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Activity h;

    @NotNull
    public final String i;

    @NotNull
    public final ArrayList<g> j;
    public boolean k;
    public boolean l;

    public UIAnalyzer(@NotNull Activity activity) {
        i.f(activity, "activity");
        this.h = activity;
        this.i = "UIAnalyzer";
        ArrayList<g> arrayList = new ArrayList<>();
        this.j = arrayList;
        this.k = true;
        this.l = true;
        arrayList.add(new ImageViewAnalyzer());
        arrayList.add(new com.aliexpress.android.aeflash.monitor.ui.d());
        arrayList.add(new e());
    }

    @NotNull
    public final f p() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931557065")) {
            return (f) iSurgeon.surgeon$dispatch("931557065", new Object[]{this});
        }
        ViewGroup viewGroup = (ViewGroup) this.h.findViewById(R.id.content);
        View childAt = viewGroup == null ? null : viewGroup.getChildAt(0);
        if (!(childAt instanceof ViewGroup)) {
            return this;
        }
        q(childAt);
        for (g gVar : this.j) {
            f fVarR = gVar.r();
            if (!gVar.d().isEmpty()) {
                d().addAll(fVarR.d());
            }
            if (fVarR.b()) {
                o(true);
                j(true);
            }
            if (gVar instanceof ImageViewAnalyzer) {
                if (fVarR.e() > 0) {
                    this.k = false;
                }
            } else if (gVar instanceof com.aliexpress.android.aeflash.monitor.ui.d) {
                if (fVarR.e() > 0) {
                    this.k = false;
                }
            } else if ((gVar instanceof e) && fVarR.e() > 0) {
                this.l = false;
            }
        }
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.UIAnalyzer$analysis$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m176invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m176invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-874281348")) {
                    iSurgeon2.surgeon$dispatch("-874281348", new Object[]{this});
                    return;
                }
                com.aliexpress.android.aeflash.utils.e eVar = com.aliexpress.android.aeflash.utils.e.a;
                String str = this.this$0.i;
                StringBuilder sb = new StringBuilder("analysis finished, viewCount is ");
                sb.append(this.this$0.f());
                sb.append(" and hasImage=");
                sb.append(!this.this$0.k);
                sb.append(" hasText=");
                sb.append(!this.this$0.l);
                eVar.a(str, sb.toString());
            }
        });
        if (this.k && this.l) {
            o(true);
            UIAnalyzerError uIAnalyzerError = UIAnalyzerError.NO_IMAGE_NO_TEXT;
            d().add(uIAnalyzerError);
            k(uIAnalyzerError.getErrorMsg());
        }
        if (f() == 0) {
            o(true);
            ArrayList<UIAnalyzerError> arrayListD = d();
            UIAnalyzerError uIAnalyzerError2 = UIAnalyzerError.WHITE_SCREEN_NOTHING;
            arrayListD.add(uIAnalyzerError2);
            k(uIAnalyzerError2.getErrorMsg());
        }
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.UIAnalyzer$analysis$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m177invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m177invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-745198629")) {
                    iSurgeon2.surgeon$dispatch("-745198629", new Object[]{this});
                    return;
                }
                ArrayList<UIAnalyzerError> arrayListD2 = this.this$0.d();
                UIAnalyzer uIAnalyzer = this.this$0;
                Iterator<T> it = arrayListD2.iterator();
                while (it.hasNext()) {
                    com.aliexpress.android.aeflash.utils.e.a.b(uIAnalyzer.i, i.l(((UIAnalyzerError) it.next()).getErrorMsg(), "Ui Error "));
                }
            }
        });
        ArrayList<UIAnalyzerError> arrayListD2 = d();
        if (arrayListD2.size() == 1 && y.I(arrayListD2) == UIAnalyzerError.DEFAULT_ERROR_PAGE) {
            try {
                obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(com.aliexpress.android.aeflash.ability.switcher.a.a.a("detailDefaultPassViewCount", String.valueOf(200)))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = 200;
            }
            if (f() > ((Number) obj).intValue()) {
                arrayListD2.clear();
                o(false);
                j(false);
            }
        }
        j(!d().isEmpty());
        return this;
    }

    public final void q(View view) {
        g next;
        ViewGroup viewGroup;
        int childCount;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912716568")) {
            iSurgeon.surgeon$dispatch("-1912716568", new Object[]{this, view});
            return;
        }
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) > 0) {
            while (true) {
                int i2 = i + 1;
                View childAt = viewGroup.getChildAt(i);
                i.e(childAt, "v.getChildAt(i)");
                q(childAt);
                if (i2 >= childCount) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        Iterator<g> it = this.j.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.q(view));
        g gVar = next;
        if (gVar == null) {
            return;
        }
        gVar.p(view);
        n(gVar.f() + f());
        m(gVar.e() + e());
        i(gVar.a() + a());
    }
}
