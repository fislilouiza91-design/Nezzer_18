package com.ahe.android.hybridengine.widget.recycler;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERecyclerEmptyLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f5889y = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5890v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f5891w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5892x;

    public class a extends RecyclerView.AdapterDataObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "452652110")) {
                iSurgeon.surgeon$dispatch("452652110", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                f.this.L(i10, i11);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            f fVar = f.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-105312720")) {
                iSurgeon.surgeon$dispatch("-105312720", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            try {
                if (fVar.f5905e.size() - i11 == i10) {
                    int i12 = fVar.f5892x;
                    int iMin = Math.min(fVar.f5890v + i12, fVar.f5905e.size());
                    if (iMin > i12) {
                        fVar.f5892x += fVar.f5890v;
                        fVar.f5892x = Math.min(fVar.f5905e.size(), fVar.f5892x);
                        fVar.P(i12, iMin, fVar.f5905e);
                    }
                }
            } catch (Throwable th2) {
                fVar.T(th2);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-308485598")) {
                iSurgeon.surgeon$dispatch("-308485598", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            f fVar = f.this;
            fVar.L(i10, i11);
            int i12 = fVar.f5892x;
            if (i10 > i12) {
                return;
            }
            fVar.f5892x = Math.max(0, Math.min(i12 - i10, i11));
        }
    }

    public class b implements i4.a<AHERuntimeContext> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f5894a;

        public b(c cVar) {
            this.f5894a = cVar;
        }

        @Override // i4.a
        public final void a(AHERuntimeContext aHERuntimeContext, Throwable th2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1337880763")) {
                iSurgeon.surgeon$dispatch("-1337880763", new Object[]{this, aHERuntimeContext, th2});
            } else {
                f.this.O(this.f5894a, true, aHERuntimeContext);
            }
        }

        @Override // i4.a
        public final void b(AHERuntimeContext aHERuntimeContext) {
            AHERuntimeContext aHERuntimeContext2 = aHERuntimeContext;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "38755730")) {
                iSurgeon.surgeon$dispatch("38755730", new Object[]{this, aHERuntimeContext2});
            } else {
                f.this.O(this.f5894a, false, aHERuntimeContext2);
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AHEWidgetNode f5899d;
    }

    public f(Context context, boolean z10) {
        super(context, z10);
        this.f5890v = f5889y;
        this.f5891w = new LinkedHashMap();
        this.f5892x = 0;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.h
    public final void B(ArrayList<AHEWidgetNode> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206028821")) {
            iSurgeon.surgeon$dispatch("-1206028821", new Object[]{this, arrayList});
            return;
        }
        try {
            super.B(arrayList);
            S();
            this.f5892x = this.f5890v;
            if (arrayList.isEmpty()) {
                return;
            }
            int iMin = Math.min(this.f5890v, arrayList.size());
            if (iMin > 1) {
                P(1, iMin, arrayList);
            }
            Q(0);
        } catch (Throwable th2) {
            T(th2);
        }
    }

    public final void L(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972454574")) {
            iSurgeon.surgeon$dispatch("-1972454574", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            try {
                M(i12, true);
            } catch (Throwable th2) {
                T(th2);
                return;
            }
        }
    }

    public final void M(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972438237")) {
            iSurgeon.surgeon$dispatch("-1972438237", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        LinkedHashMap linkedHashMap = this.f5891w;
        try {
            c cVar = (c) (z10 ? linkedHashMap.remove(Integer.valueOf(i10)) : linkedHashMap.get(Integer.valueOf(i10)));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1758696789")) {
                iSurgeon2.surgeon$dispatch("1758696789", new Object[]{this, cVar});
                return;
            }
            if (cVar == null) {
                return;
            }
            cVar.f5898c = true;
            if (cVar.f5897b) {
                return;
            }
            AHERuntimeContext aHERuntimeContext = cVar.f5899d.getAHERuntimeContext();
            i4.b bVarS = aHERuntimeContext.v().e().s();
            if (bVarS == null) {
                return;
            }
            bVarS.k(aHERuntimeContext);
        } catch (Throwable th2) {
            T(th2);
        }
    }

    public final int[] N(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957360782")) {
            return (int[]) iSurgeon.surgeon$dispatch("-1957360782", new Object[]{this, aHEWidgetNode});
        }
        boolean zIsFullSpan = aHEWidgetNode instanceof AHETemplateWidgetNode ? ((AHETemplateWidgetNode) aHEWidgetNode).isFullSpan() : false;
        AHERecyclerLayout aHERecyclerLayout = this.f5906f;
        if (aHERecyclerLayout == null) {
            return null;
        }
        int measuredWidth = aHERecyclerLayout.getMeasuredWidth();
        if (!zIsFullSpan) {
            measuredWidth = (((measuredWidth - (this.f5906f.getColumnGap() * (this.f5906f.getColumnCount() - 1))) - this.f5906f.getLeftGap()) - this.f5906f.getRightGap()) / this.f5906f.getColumnCount();
        } else if (this.f5906f.isEnableLeftGapWhenSingleColumn()) {
            measuredWidth = (measuredWidth - this.f5906f.getLeftGap()) - this.f5906f.getRightGap();
        }
        return new int[]{AHEWidgetNode.AHEMeasureSpec.c(measuredWidth, 1073741824), AHEWidgetNode.AHEMeasureSpec.c(8388607, 0)};
    }

    public final void O(@NonNull c cVar, boolean z10, AHERuntimeContext aHERuntimeContext) {
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60636168")) {
            iSurgeon.surgeon$dispatch("60636168", new Object[]{this, cVar, Boolean.valueOf(z10), aHERuntimeContext});
            return;
        }
        try {
            cVar.f5897b = true;
            int i10 = cVar.f5896a;
            this.f5891w.remove(Integer.valueOf(i10));
            if (cVar.f5898c || aHERuntimeContext == null || (arrayList = this.f5905e) == null || i10 < 0 || i10 >= arrayList.size()) {
                return;
            }
            AHEWidgetNode aHEWidgetNode = this.f5905e.get(i10);
            if (aHERuntimeContext.b0() == null) {
                return;
            }
            aHERuntimeContext.b0().setParentWidget(aHEWidgetNode.getParentWidget());
            this.f5905e.set(i10, aHERuntimeContext.b0());
        } catch (Throwable th2) {
            T(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:7:0x0027, B:10:0x002f, B:13:0x0043, B:15:0x004f, B:20:0x005d, B:23:0x006c, B:25:0x007e, B:27:0x0082, B:30:0x00b0), top: B:34:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:7:0x0027, B:10:0x002f, B:13:0x0043, B:15:0x004f, B:20:0x005d, B:23:0x006c, B:25:0x007e, B:27:0x0082, B:30:0x00b0), top: B:34:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:7:0x0027, B:10:0x002f, B:13:0x0043, B:15:0x004f, B:20:0x005d, B:23:0x006c, B:25:0x007e, B:27:0x0082, B:30:0x00b0), top: B:34:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #0 {all -> 0x005b, blocks: (B:7:0x0027, B:10:0x002f, B:13:0x0043, B:15:0x004f, B:20:0x005d, B:23:0x006c, B:25:0x007e, B:27:0x0082, B:30:0x00b0), top: B:34:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e A[SYNTHETIC] */
    public final void P(int i10, int i11, List list) {
        AHEWidgetNode aHEWidgetNode;
        AHERuntimeContext aHERuntimeContextU;
        AHEngine aHEngineE;
        int[] iArrN;
        AHERenderOptions aHERenderOptionsA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257506498")) {
            iSurgeon.surgeon$dispatch("-1257506498", new Object[]{this, list, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                int iMax = Math.max(0, Math.min(list.size(), i11));
                for (int iMax2 = Math.max(0, i10); iMax2 < iMax; iMax2++) {
                    LinkedHashMap linkedHashMap = this.f5891w;
                    c cVar = (c) linkedHashMap.get(Integer.valueOf(iMax2));
                    if (cVar != null) {
                        M(iMax2, true);
                        if (cVar.f5899d != list.get(iMax2)) {
                            aHEWidgetNode = (AHEWidgetNode) list.get(iMax2);
                            if (aHEWidgetNode.getStatInPrivateFlags(32)) {
                                aHERuntimeContextU = u(aHEWidgetNode);
                                aHEngineE = aHERuntimeContextU.v().e();
                                iArrN = N(aHEWidgetNode);
                                if (iArrN == null) {
                                    S();
                                    return;
                                }
                                aHEWidgetNode.setLayoutWidth(-1);
                                aHEWidgetNode.setLayoutHeight(-2);
                                aHERenderOptionsA = new AHERenderOptions.a().h(1).b(2).i(4).k(iArrN[0]).c(iArrN[1]).a();
                                if (aHEWidgetNode instanceof AHERecyclerEmptyLayout) {
                                    int i12 = iArrN[0];
                                    int i13 = iArrN[1];
                                    c cVar2 = new c();
                                    cVar2.f5896a = iMax2;
                                    cVar2.f5899d = aHEWidgetNode;
                                    linkedHashMap.put(Integer.valueOf(iMax2), cVar2);
                                    aHEngineE.O(aHERuntimeContextU, aHERenderOptionsA, new b(cVar2));
                                }
                            }
                        }
                    } else {
                        aHEWidgetNode = (AHEWidgetNode) list.get(iMax2);
                        if (aHEWidgetNode.getStatInPrivateFlags(32)) {
                            aHERuntimeContextU = u(aHEWidgetNode);
                            aHEngineE = aHERuntimeContextU.v().e();
                            iArrN = N(aHEWidgetNode);
                            if (iArrN == null) {
                                S();
                                return;
                            }
                            aHEWidgetNode.setLayoutWidth(-1);
                            aHEWidgetNode.setLayoutHeight(-2);
                            aHERenderOptionsA = new AHERenderOptions.a().h(1).b(2).i(4).k(iArrN[0]).c(iArrN[1]).a();
                            if (aHEWidgetNode instanceof AHERecyclerEmptyLayout) {
                                int i14 = iArrN[0];
                                int i15 = iArrN[1];
                                c cVar3 = new c();
                                cVar3.f5896a = iMax2;
                                cVar3.f5899d = aHEWidgetNode;
                                linkedHashMap.put(Integer.valueOf(iMax2), cVar3);
                                aHEngineE.O(aHERuntimeContextU, aHERenderOptionsA, new b(cVar3));
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                T(th2);
            }
        }
    }

    public final void Q(int i10) {
        int iMin;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042812931")) {
            iSurgeon.surgeon$dispatch("-1042812931", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = this.f5892x;
        int i12 = this.f5890v;
        if (i11 - i12 == i10 && (iMin = Math.min(i12 + i11, this.f5905e.size())) > i11) {
            this.f5892x += this.f5890v;
            this.f5892x = Math.min(this.f5905e.size(), this.f5892x);
            P(i11, iMin, this.f5905e);
        }
    }

    public final void R(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705169720")) {
            iSurgeon.surgeon$dispatch("1705169720", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 <= 0) {
            i10 = f5889y;
        }
        this.f5890v = i10;
    }

    public final void S() {
        i4.b bVarS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575229321")) {
            iSurgeon.surgeon$dispatch("1575229321", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.f5891w;
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            M(((Integer) it.next()).intValue(), false);
        }
        linkedHashMap.clear();
        AHERecyclerLayout aHERecyclerLayout = this.f5906f;
        if (aHERecyclerLayout == null || (bVarS = aHERecyclerLayout.getAHERuntimeContext().v().e().s()) == null) {
            return;
        }
        bVarS.y();
    }

    public final void T(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055056522")) {
            iSurgeon.surgeon$dispatch("2055056522", new Object[]{this, th2});
            return;
        }
        n4.a.b(th2);
        com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("recycler");
        com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 233002);
        aVar.f5163e = n4.a.a(th2);
        hVar.f5156c.add(aVar);
        AHEAppMonitor.h(hVar);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.h, com.ahe.android.hybridengine.widget.recycler.b
    public final void p(RecyclerView.ViewHolder viewHolder, int i10) {
        String templateInfo;
        boolean z10;
        AHEWidgetNode childAt;
        AHEWidgetNode childAt2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258510985")) {
            iSurgeon.surgeon$dispatch("-1258510985", new Object[]{this, viewHolder, Integer.valueOf(i10)});
            return;
        }
        if (getItemViewType(i10) != -1) {
            FalcoContainerSpan span = null;
            try {
                AHEWidgetNode aHEWidgetNodeW = w(i10);
                if (aHEWidgetNodeW instanceof AHETemplateWidgetNode) {
                    boolean zIsFullSpan = ((AHETemplateWidgetNode) aHEWidgetNodeW).isFullSpan();
                    span = ((AHETemplateWidgetNode) aHEWidgetNodeW).getSpan();
                    templateInfo = ((AHETemplateWidgetNode) aHEWidgetNodeW).getTemplateInfo();
                    z10 = zIsFullSpan;
                } else {
                    templateInfo = CodeInputView.EMPTY_TEXT;
                    z10 = false;
                }
                if (aHEWidgetNodeW != null && this.f5903c != null) {
                    c5.a.p(span, "onBindStart-cellInfo", "  pos  " + i10 + "  itemInfo  " + templateInfo + "  rlId  " + this.f5906f.getUserId());
                    h.b bVar = (h.b) viewHolder;
                    AHERuntimeContext aHERuntimeContextU = u(aHEWidgetNodeW);
                    AHEWidgetNode aHEWidgetNode = bVar.f5923a;
                    if ((aHEWidgetNode instanceof AHETemplateWidgetNode) && (childAt = aHEWidgetNode.getChildAt(0)) != null && childAt.getAHERuntimeContext() != null && childAt.getAHERuntimeContext().D() > 0 && (aHEWidgetNodeW instanceof AHETemplateWidgetNode) && (childAt2 = aHEWidgetNodeW.getChildAt(0)) != null && childAt2.getAHERuntimeContext() != null) {
                        childAt2.getAHERuntimeContext().v0(childAt.getAHERuntimeContext().D());
                    }
                    int measuredWidth = this.f5906f.getMeasuredWidth();
                    if (!z10) {
                        measuredWidth = (((measuredWidth - ((this.f5906f.getColumnCount() - 1) * this.f5906f.getColumnGap())) - this.f5906f.getLeftGap()) - this.f5906f.getRightGap()) / this.f5906f.getColumnCount();
                    } else if (this.f5906f.isEnableLeftGapWhenSingleColumn()) {
                        measuredWidth = (measuredWidth - this.f5906f.getLeftGap()) - this.f5906f.getRightGap();
                    }
                    int iC = AHEWidgetNode.AHEMeasureSpec.c(measuredWidth, 1073741824);
                    int iC2 = AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);
                    Q(i10);
                    M(i10, true);
                    aHEWidgetNodeW.setLayoutWidth(-1);
                    aHEWidgetNodeW.setLayoutHeight(-2);
                    if (aHEWidgetNodeW.getAHERuntimeContext().h0() && viewHolder != null && aHEWidgetNodeW != ((h.b) viewHolder).f5923a) {
                        aHEWidgetNodeW.updateRefreshType(0);
                        aHERuntimeContextU.B0(0);
                    }
                    this.f5903c.h(aHEWidgetNodeW, null, viewHolder.itemView, aHERuntimeContextU, new AHERenderOptions.a().b(2).i(8).k(iC).c(iC2).a());
                    if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
                        if (z10) {
                            ((StaggeredGridLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams()).setFullSpan(true);
                        } else {
                            ((StaggeredGridLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams()).setFullSpan(false);
                        }
                    }
                    if (aHERuntimeContextU.e0()) {
                        AHEAppMonitor.i(aHERuntimeContextU.f(), true);
                    }
                    bVar.f5923a = aHEWidgetNodeW;
                    q qVar = this.f5907g;
                    qVar.f(i10);
                    if (aHEWidgetNodeW.getBindingXExecutingMap() != null) {
                        aHEWidgetNodeW.getBindingXExecutingMap().clear();
                    }
                    aHEWidgetNodeW.sendBroadcastEvent(qVar);
                    this.f5906f.postEvent(qVar);
                    this.f5906f.addAppearWidget(aHEWidgetNodeW);
                    View view = viewHolder.itemView;
                    if (view == null || (!(view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0)) {
                        this.f5906f.trackError(230002, "onbindViewholder返回的view是空");
                        c5.a.n(span, "onbindViewholder返回的view是空: " + i10);
                    }
                    c5.a.o(span, System.currentTimeMillis());
                    if (aHEWidgetNodeW.getAHERuntimeContext().h0()) {
                        aHEWidgetNodeW.updateRefreshType(0);
                    }
                    c5.a.k(span);
                }
                b5.a.f("RecyclerAdapter", "get item null!");
                c5.a.n(span, "get item null!");
                c5.a.k(span);
                return;
            } catch (Throwable th2) {
                try {
                    com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("recycler");
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("AHE_RECYCLER", "AHE_RECYCLER_BIND", 200006);
                    aVar.f5163e = n4.a.a(th2);
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                    n4.a.b(th2);
                    c5.a.n(null, "onbindViewholder 发生 exception" + i10);
                } catch (Throwable th3) {
                    c5.a.k(null);
                    throw th3;
                }
            }
        }
        A(i10);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.b
    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1750395351")) {
            iSurgeon.surgeon$dispatch("-1750395351", new Object[]{this});
        } else {
            super.q();
            registerAdapterDataObserver(new a());
        }
    }
}
