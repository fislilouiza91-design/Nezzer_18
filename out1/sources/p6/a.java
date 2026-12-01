package p6;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray<View> f15281f;

    public a() {
        throw null;
    }

    @Override // p6.b, androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450402108")) {
            iSurgeon.surgeon$dispatch("1450402108", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
        }
    }

    public final boolean h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602640065")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-602640065", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return this.f15281f.get(i10) != null;
    }

    public final String i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148620926") ? (String) iSurgeon.surgeon$dispatch("-1148620926", new Object[]{this, Integer.valueOf(i10)}) : c.a(i10, "LazyViewPagerAdapter:");
    }

    @Override // p6.b, androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup viewGroup, int i10) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509844706")) {
            return iSurgeon.surgeon$dispatch("1509844706", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "668070552")) {
            view = (View) iSurgeon2.surgeon$dispatch("668070552", new Object[]{this, Integer.valueOf(i10)});
        } else {
            List<AHEWidgetNode> list = this.f15283b;
            if (list == null || this.f15284c == null) {
                view = null;
            } else {
                AHEWidgetNode aHEWidgetNode = list.get(i10);
                AHENativeFrameLayout aHENativeFrameLayout = new AHENativeFrameLayout(this.f15285d);
                AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
                h hVar = new h(aHERuntimeContextB.m());
                hVar.f5155b = aHERuntimeContextB.k();
                aHERuntimeContextB.m0(hVar);
                view = aHENativeFrameLayout;
            }
        }
        this.f15281f.put(i10, view);
        return view;
    }

    @Override // p6.b, androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047591343")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1047591343", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }

    public final void j(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111246328")) {
            return;
        }
        if (viewGroup.findViewWithTag(i(i10)) == null) {
            SparseArray<View> sparseArray = this.f15281f;
            View view = sparseArray.get(i10);
            int iC = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredWidth(), 1073741824);
            int iC2 = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredHeight(), 1073741824);
            AHEWidgetNode aHEWidgetNode = this.f15283b.get(i10);
            AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
            if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
                aHEWidgetNode.setLayoutWidth(-1);
                aHEWidgetNode.setLayoutHeight(-1);
            }
            this.f15284c.g(aHEWidgetNode, null, view, aHERuntimeContextB, iC, iC2, i10);
            this.f15286e.put(Integer.valueOf(i10), view);
            try {
                e(i10, view, viewGroup);
            } catch (Exception e10) {
                n4.a.b(e10);
            }
            view.setTag(i(i10));
            sparseArray.remove(i10);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void setPrimaryItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475851450")) {
            iSurgeon.surgeon$dispatch("475851450", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
        } else {
            j(viewGroup, i10);
        }
    }
}
