package p6;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEViewPager;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEViewPager f15282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<AHEWidgetNode> f15283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f15284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f15285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap<Integer, View> f15286e = new LinkedHashMap<>();

    public b(AHEViewPager aHEViewPager, List<AHEWidgetNode> list, Context context) {
        this.f15282a = aHEViewPager;
        this.f15283b = list;
        UUID uuidRandomUUID = UUID.randomUUID();
        g gVarV = aHEViewPager.getAHERuntimeContext().v();
        uuidRandomUUID.toString();
        this.f15284c = new k0(gVarV, false);
        this.f15285d = context;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004235344")) {
            iSurgeon.surgeon$dispatch("1004235344", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
        } else {
            viewGroup.removeView((View) obj);
        }
    }

    public final void e(int i10, View view, ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750640901")) {
            iSurgeon.surgeon$dispatch("750640901", new Object[]{this, viewGroup, Integer.valueOf(i10), view});
            return;
        }
        if (i10 == viewGroup.getChildCount()) {
            viewGroup.addView(view, i10, new ViewGroup.LayoutParams(-2, -2));
            return;
        }
        if (i10 < viewGroup.getChildCount()) {
            viewGroup.removeViewAt(i10);
            viewGroup.addView(view, i10, new ViewGroup.LayoutParams(-2, -2));
            return;
        }
        int childCount = i10 - viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            viewGroup.addView(new View(this.f15285d), new ViewGroup.LayoutParams(-2, -2));
        }
        viewGroup.addView(view, i10, new ViewGroup.LayoutParams(-2, -2));
    }

    public final void f(AHEViewPager aHEViewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606347207")) {
            iSurgeon.surgeon$dispatch("-1606347207", new Object[]{this, aHEViewPager});
            return;
        }
        this.f15282a = aHEViewPager;
        getCount();
        for (Map.Entry<Integer, View> entry : this.f15286e.entrySet()) {
            AHEWidgetNode aHEWidgetNode = this.f15283b.get(entry.getKey().intValue());
            View value = entry.getValue();
            AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
            int iC = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredWidth(), 1073741824);
            int iC2 = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredHeight(), 1073741824);
            if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
                aHEWidgetNode.setLayoutWidth(-1);
                aHEWidgetNode.setLayoutHeight(-1);
            }
            this.f15284c.g(aHEWidgetNode, null, value, aHERuntimeContextB, iC, iC2, entry.getKey().intValue());
        }
    }

    public final void g(List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1297293491")) {
            iSurgeon.surgeon$dispatch("-1297293491", new Object[]{this, list});
        } else {
            this.f15283b = list;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299681127")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1299681127", new Object[]{this})).intValue();
        }
        List<AHEWidgetNode> list = this.f15283b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615407794")) {
            return iSurgeon.surgeon$dispatch("-1615407794", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        List<AHEWidgetNode> list = this.f15283b;
        if (list == null || this.f15284c == null) {
            return null;
        }
        AHEWidgetNode aHEWidgetNode = list.get(i10);
        AHENativeFrameLayout aHENativeFrameLayout = new AHENativeFrameLayout(this.f15285d);
        AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
        h hVar = new h(aHERuntimeContextB.m());
        hVar.f5155b = aHERuntimeContextB.k();
        aHERuntimeContextB.m0(hVar);
        int iC = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredWidth(), 1073741824);
        int iC2 = AHEWidgetNode.AHEMeasureSpec.c(this.f15282a.getMeasuredHeight(), 1073741824);
        if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
            aHEWidgetNode.setLayoutWidth(-1);
            aHEWidgetNode.setLayoutHeight(-1);
        }
        this.f15284c.g(aHEWidgetNode, null, aHENativeFrameLayout, aHERuntimeContextB, iC, iC2, i10);
        this.f15286e.put(Integer.valueOf(i10), aHENativeFrameLayout);
        try {
            e(i10, aHENativeFrameLayout, viewGroup);
            return aHENativeFrameLayout;
        } catch (Exception e10) {
            n4.a.b(e10);
            return aHENativeFrameLayout;
        }
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784889155")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-784889155", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }
}
