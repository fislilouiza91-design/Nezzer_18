package cc0;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEOptimizeRootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHENativeLoopViewLayout;
import com.aliexpress.component.ahe.view.looper.AHELooperWrapperLayoutWidgetNode;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends AHENativeLoopViewLayout.a<AHENativeLoopViewLayout.d, AHEWidgetNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public r a;
    public ArrayList<AHEWidgetNode> b;
    public SparseArray<AHEWidgetNode> c;
    public e5.c d;

    @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79204739")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-79204739", new Object[]{this})).intValue();
        }
        ArrayList<AHEWidgetNode> arrayList = this.b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
    public final int d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457447588")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1457447588", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
    public final void e(AHENativeLoopViewLayout.d dVar, int i) {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955673238")) {
            iSurgeon.surgeon$dispatch("1955673238", new Object[]{this, dVar, Integer.valueOf(i)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "240970200")) {
            aHEWidgetNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("240970200", new Object[]{this, Integer.valueOf(i)});
        } else {
            ArrayList<AHEWidgetNode> arrayList = this.b;
            if (arrayList == null || arrayList.isEmpty()) {
                aHEWidgetNode = null;
            } else {
                ArrayList<AHEWidgetNode> arrayList2 = this.b;
                aHEWidgetNode = arrayList2.get(i % arrayList2.size());
            }
        }
        AHEWidgetNode aHEWidgetNode2 = aHEWidgetNode;
        if (aHEWidgetNode2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = dVar.a.getLayoutParams();
        e5.c cVar = this.d;
        AHENativeFrameLayout aHENativeFrameLayout = dVar.a;
        if (layoutParams != null) {
            layoutParams.width = cVar.i().getLayoutWidth();
            layoutParams.height = cVar.i().getLayoutHeight();
        } else {
            aHENativeFrameLayout.setLayoutParams(new RecyclerView.LayoutParams(cVar.i().getLayoutWidth(), cVar.i().getLayoutHeight()));
        }
        AHELooperWrapperLayoutWidgetNode aHELooperWrapperLayoutWidgetNodeI = cVar.i();
        AHEWidgetNode aHEWidgetNodeP = this.a.p(aHEWidgetNode2, aHENativeFrameLayout, 1, aHELooperWrapperLayoutWidgetNodeI.getPath(), aHELooperWrapperLayoutWidgetNodeI.getCssStyleSheet());
        this.c.put(i, aHEWidgetNodeP);
        aHEWidgetNodeP.setParentWidget(cVar.i());
        AHERuntimeContext aHERuntimeContext = aHEWidgetNode2.getAHERuntimeContext();
        AHEngine aHEngineE = aHERuntimeContext.v().e();
        if (aHEngineE == null || !aHERuntimeContext.e0()) {
            return;
        }
        AHEngine.i(aHEngineE.b(), aHERuntimeContext.k(), new ArrayList(aHERuntimeContext.f().c));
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
    @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
    public final AHENativeLoopViewLayout.d f(AHENativeLoopViewLayout aHENativeLoopViewLayout, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "617144608") ? (AHENativeLoopViewLayout.d) iSurgeon.surgeon$dispatch("617144608", new Object[]{this, aHENativeLoopViewLayout, Integer.valueOf(i)}) : new AHENativeLoopViewLayout.d(new AHEOptimizeRootView(aHENativeLoopViewLayout.getContext()));
    }

    public final AHEWidgetNode g(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207456709") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-207456709", new Object[]{this, Integer.valueOf(i)}) : this.c.get(i);
    }

    public final void h(ArrayList<AHEWidgetNode> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621533783")) {
            iSurgeon.surgeon$dispatch("1621533783", new Object[]{this, arrayList});
        } else {
            this.b = arrayList;
        }
    }
}
