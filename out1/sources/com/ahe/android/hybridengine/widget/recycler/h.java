package com.ahe.android.hybridengine.widget.recycler;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.recycler.loadmore.AHEAbsOnLoadMoreView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class h extends com.ahe.android.hybridengine.widget.recycler.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f5903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5904d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AHERecyclerLayout f5906f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f5910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f5911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AHEAbsOnLoadMoreView f5912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ProgressBar f5913m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<AHEWidgetNode> f5905e = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f5907g = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f5908h = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f5914n = "太火爆啦，点我再尝试下吧";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5915o = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f5916p = "亲，已经到底了哦";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5917q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5918r = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5921u = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f5919s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f5920t = new HashMap();

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1560616367")) {
                iSurgeon.surgeon$dispatch("-1560616367", new Object[]{this, view});
            } else {
                h.t(h.this, view);
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHEWidgetNode f5923a;
    }

    public h(Context context, boolean z10) {
        this.f5904d = context;
        this.f5909i = z10;
        View viewA = n6.b.a(2131558665, context);
        this.f5911k = viewA;
        this.f5910j = (TextView) viewA.findViewById(2131366219);
        this.f5913m = (ProgressBar) viewA.findViewById(2131366218);
    }

    public static void t(h hVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553929317")) {
            iSurgeon.surgeon$dispatch("553929317", new Object[]{hVar, view});
        } else if (3 == hVar.f5921u) {
            hVar.A(-1);
        }
    }

    public final void A(int i10) {
        int i11;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557487920")) {
            iSurgeon.surgeon$dispatch("557487920", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (!this.f5909i || (i11 = this.f5921u) == 2 || i11 == 5 || y() || this.f5906f == null || (i12 = this.f5921u) == 6 || i12 == 2) {
            return;
        }
        if (i10 < 0) {
            K(2);
            this.f5906f.onLoadMore();
        } else {
            if (i10 <= 0 || getItemCount() - (i10 + 1) > this.f5906f.getEndReachedThreshold()) {
                return;
            }
            K(2);
            this.f5906f.onLoadMore();
        }
    }

    public void B(ArrayList<AHEWidgetNode> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919733780")) {
            iSurgeon.surgeon$dispatch("1919733780", new Object[]{this, arrayList});
        } else {
            this.f5905e = arrayList;
            s();
        }
    }

    public final void C(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156852799")) {
            iSurgeon.surgeon$dispatch("156852799", new Object[]{this, str});
        } else {
            this.f5914n = str;
        }
    }

    public final void D(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606296469")) {
            iSurgeon.surgeon$dispatch("-1606296469", new Object[]{this, str});
        } else {
            this.f5915o = str;
        }
    }

    public final void E(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689536035")) {
            iSurgeon.surgeon$dispatch("-1689536035", new Object[]{this, str});
        } else {
            this.f5916p = str;
        }
    }

    public final void F(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894976047")) {
            iSurgeon.surgeon$dispatch("894976047", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5917q = i10;
        }
    }

    public final void H(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117902801")) {
            iSurgeon.surgeon$dispatch("117902801", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5918r = i10;
        }
    }

    public final void I(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711752930")) {
            iSurgeon.surgeon$dispatch("-1711752930", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5909i = z10;
        }
    }

    public final void J(AHERecyclerLayout aHERecyclerLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177176991")) {
            iSurgeon.surgeon$dispatch("-177176991", new Object[]{this, aHERecyclerLayout});
            return;
        }
        this.f5906f = aHERecyclerLayout;
        if (this.f5903c == null) {
            UUID uuidRandomUUID = UUID.randomUUID();
            com.ahe.android.hybridengine.g gVarV = aHERecyclerLayout.getAHERuntimeContext().v();
            uuidRandomUUID.toString();
            this.f5903c = new k0(gVarV, aHERecyclerLayout.isEnableVideoControl());
            if (aHERecyclerLayout.getAHERuntimeContext().v().d() == null || aHERecyclerLayout.getAHERuntimeContext().v().d().a() == null) {
                return;
            }
            this.f5912l = aHERecyclerLayout.getAHERuntimeContext().v().d().a().c(aHERecyclerLayout.getUserId());
        }
    }

    public final void K(int i10) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528089201")) {
            iSurgeon.surgeon$dispatch("1528089201", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.f5921u == i10) {
            return;
        }
        this.f5921u = i10;
        int i11 = this.f5917q;
        TextView textView = this.f5910j;
        if (i11 != 0) {
            textView.setTextColor(i11);
        }
        int i12 = this.f5918r;
        if (i12 != 0) {
            textView.setTextSize(0, i12);
        }
        ProgressBar progressBar = this.f5913m;
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        if (i10 == 6) {
                            progressBar.setVisibility(8);
                            textView.setText(CodeInputView.EMPTY_TEXT);
                        }
                    } else if (this.f5912l != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("load_more_title", (Object) this.f5916p);
                        this.f5912l.onLoadMoreStatusUpdate(i10, jSONObject);
                    } else {
                        progressBar.setVisibility(8);
                        textView.setVisibility(0);
                        textView.setText(this.f5916p);
                    }
                } else if (this.f5912l != null) {
                    this.f5912l.onLoadMoreStatusUpdate(i10, com.aliexpress.android.aeaicart.ui.a.a("load_more_title", CodeInputView.EMPTY_TEXT));
                } else {
                    progressBar.setVisibility(8);
                    textView.setVisibility(0);
                    textView.setText(CodeInputView.EMPTY_TEXT);
                }
            } else if (this.f5912l != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("load_more_title", (Object) this.f5914n);
                this.f5912l.onLoadMoreStatusUpdate(i10, jSONObject2);
            } else {
                progressBar.setVisibility(8);
                textView.setVisibility(0);
                textView.setText(this.f5914n);
            }
        } else if (this.f5912l != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("load_more_title", (Object) this.f5915o);
            this.f5912l.onLoadMoreStatusUpdate(i10, jSONObject3);
        } else {
            progressBar.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(this.f5915o);
        }
        if (this.f5906f == null || (view = this.f5911k) == null) {
            return;
        }
        b5.a.f("RLLoadMore", "HitRLLoadMoreGone");
        if (i10 == 6 || i10 == 4 || (i10 == 5 && TextUtils.isEmpty(this.f5916p))) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final boolean a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490091021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1490091021", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        AHEWidgetNode aHEWidgetNodeW = w(i10);
        if (aHEWidgetNodeW instanceof AHETemplateWidgetNode) {
            return ((AHETemplateWidgetNode) aHEWidgetNodeW).isSticky();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final int d(int i10) {
        int iF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913146165")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-913146165", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        if (a(i10)) {
            AHEWidgetNode aHEWidgetNodeW = w(i10);
            if (aHEWidgetNodeW instanceof AHETemplateWidgetNode) {
                return ((AHETemplateWidgetNode) aHEWidgetNodeW).getStickyOffset();
            }
        } else if (j(i10) && (iF = f(i10)) >= 0) {
            AHEWidgetNode aHEWidgetNodeW2 = w(iF);
            if (aHEWidgetNodeW2 instanceof AHETemplateWidgetNode) {
                return ((AHETemplateWidgetNode) aHEWidgetNodeW2).getStickyOffset();
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775172102")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1775172102", new Object[]{this})).intValue();
        }
        ArrayList<AHEWidgetNode> arrayList = this.f5905e;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        return v() + this.f5905e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343120898")) {
            return ((Long) iSurgeon.surgeon$dispatch("-343120898", new Object[]{this, Integer.valueOf(i10)})).longValue();
        }
        if (z(i10)) {
            return 2147483647L;
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408863327")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1408863327", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        if (z(i10)) {
            return -1;
        }
        AHEWidgetNode aHEWidgetNodeW = w(i10);
        boolean z10 = aHEWidgetNodeW instanceof AHETemplateWidgetNode;
        HashMap map = this.f5920t;
        HashMap map2 = this.f5919s;
        if (!z10) {
            if (map2.containsKey("default")) {
                return ((Integer) map2.get("default")).intValue();
            }
            int size = map2.size();
            map2.put("default", Integer.valueOf(size));
            map.put(Integer.valueOf(size), "default");
            return size;
        }
        AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) aHEWidgetNodeW;
        String reuseIdentifier = !TextUtils.isEmpty(aHETemplateWidgetNode.getReuseIdentifier()) ? aHETemplateWidgetNode.getReuseIdentifier() : aHETemplateWidgetNode.getTemplateInfo();
        if (map2.containsKey(reuseIdentifier)) {
            return ((Integer) map2.get(reuseIdentifier)).intValue();
        }
        int size2 = map2.size();
        map2.put(reuseIdentifier, Integer.valueOf(size2));
        map.put(Integer.valueOf(size2), reuseIdentifier);
        return size2;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final void o(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741047738")) {
            iSurgeon.surgeon$dispatch("-741047738", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        AHEWidgetNode aHEWidgetNodeW = w(i10);
        if (aHEWidgetNodeW instanceof AHETemplateWidgetNode) {
            ((AHETemplateWidgetNode) aHEWidgetNodeW).triggerOnStickyChange(i10, z10);
        }
        this.f5906f.triggerOnStickyChange(i10, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        k0 k0Var;
        int stickyHeight = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147642857")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-147642857", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        Context context = this.f5904d;
        if (i10 != -1) {
            View aHENativeFrameLayout = (!this.f5906f.isEnableVideoControl() || (k0Var = this.f5903c) == null) ? new AHENativeFrameLayout(context) : k0Var.f(context);
            aHENativeFrameLayout.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-2, -2));
            return new b(aHENativeFrameLayout);
        }
        RelativeLayout relativeLayout = new RelativeLayout(context);
        AHEAbsOnLoadMoreView aHEAbsOnLoadMoreView = this.f5912l;
        if (aHEAbsOnLoadMoreView != null) {
            relativeLayout.addView(aHEAbsOnLoadMoreView, new ViewGroup.LayoutParams(-1, -2));
        } else {
            View view = this.f5911k;
            if (view != null) {
                relativeLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
            }
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-2, -2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "157526682")) {
            stickyHeight = ((Integer) iSurgeon2.surgeon$dispatch("157526682", new Object[]{this})).intValue();
        } else {
            AHERecyclerLayout aHERecyclerLayout = this.f5906f;
            if (aHERecyclerLayout != null && aHERecyclerLayout.getAHERuntimeContext() != null && this.f5906f.getAHERuntimeContext().T() != null && this.f5906f.getAHERuntimeContext().T().getAHENestedScrollerView() != null && this.f5906f.getAHERuntimeContext().T().getAHENestedScrollerView().getmChildList() != null) {
                stickyHeight = this.f5906f.getAHERuntimeContext().T().getAHENestedScrollerView().getStickyHeight();
            }
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = stickyHeight;
        layoutParams.setFullSpan(true);
        relativeLayout.setLayoutParams(layoutParams);
        b bVar = new b(relativeLayout);
        relativeLayout.setOnClickListener(new a());
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131978532")) {
            iSurgeon.surgeon$dispatch("-131978532", new Object[]{this, viewHolder});
            return;
        }
        q qVar = this.f5908h;
        qVar.f(viewHolder.getAdapterPosition());
        this.f5906f.postEvent(qVar);
        b bVar = (b) viewHolder;
        AHEWidgetNode aHEWidgetNode = bVar.f5923a;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.sendBroadcastEvent(qVar);
            this.f5906f.removeAppearWidget(bVar.f5923a);
            if (bVar.f5923a.getAHERuntimeContext() == null || bVar.f5923a.getAHERuntimeContext().v() == null || bVar.f5923a.getAHERuntimeContext().v().e() == null || bVar.f5923a.getAHERuntimeContext().v().e().n() == null) {
                return;
            }
            l5.a aVarN = bVar.f5923a.getAHERuntimeContext().v().e().n();
            bVar.f5923a.getAHERuntimeContext().D();
            aVarN.destroy();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ahe.android.hybridengine.widget.recycler.b
    public void p(RecyclerView.ViewHolder viewHolder, int i10) {
        String templateInfo;
        boolean z10;
        AHEWidgetNode childAt;
        AHEWidgetNode childAt2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115269536")) {
            iSurgeon.surgeon$dispatch("1115269536", new Object[]{this, viewHolder, Integer.valueOf(i10)});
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
                FalcoContainerSpan falcoContainerSpan = span;
                if (aHEWidgetNodeW != null) {
                    try {
                        if (this.f5903c != null) {
                            c5.a.p(falcoContainerSpan, "onBindStart-cellInfo", "  pos  " + i10 + "  itemInfo  " + templateInfo + "  rlId  " + this.f5906f.getUserId());
                            b bVar = (b) viewHolder;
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
                            aHEWidgetNodeW.setLayoutWidth(-1);
                            aHEWidgetNodeW.setLayoutHeight(-2);
                            if (aHEWidgetNodeW.getAHERuntimeContext().h0() && viewHolder != null && aHEWidgetNodeW != ((b) viewHolder).f5923a) {
                                aHEWidgetNodeW.updateRefreshType(0);
                                aHERuntimeContextU.B0(0);
                            }
                            this.f5903c.g(aHEWidgetNodeW, null, viewHolder.itemView, aHERuntimeContextU, iC, iC2, i10);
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
                                c5.a.n(falcoContainerSpan, "onbindViewholder返回的view是空: " + i10);
                            }
                            c5.a.o(falcoContainerSpan, System.currentTimeMillis());
                            if (aHEWidgetNodeW.getAHERuntimeContext().h0()) {
                                aHEWidgetNodeW.updateRefreshType(0);
                            }
                            c5.a.k(falcoContainerSpan);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        span = falcoContainerSpan;
                        try {
                            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("recycler");
                            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("AHE_RECYCLER", "AHE_RECYCLER_BIND", 200006);
                            aVar.f5163e = n4.a.a(th);
                            hVar.f5156c.add(aVar);
                            AHEAppMonitor.h(hVar);
                            n4.a.b(th);
                            c5.a.n(span, "onbindViewholder 发生 exception" + i10);
                            c5.a.k(span);
                        } catch (Throwable th3) {
                            c5.a.k(span);
                            throw th3;
                        }
                    }
                }
                b5.a.f("RecyclerAdapter", "get item null!");
                c5.a.n(falcoContainerSpan, "get item null!");
                c5.a.k(falcoContainerSpan);
                return;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        A(i10);
    }

    @NonNull
    public final AHERuntimeContext u(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310807176")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1310807176", new Object[]{this, aHEWidgetNode});
        }
        AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
        com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContextB.m());
        hVar.f5155b = aHERuntimeContextB.k();
        aHERuntimeContextB.m0(hVar);
        return aHERuntimeContextB;
    }

    public final int v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830520249")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1830520249", new Object[]{this})).intValue();
        }
        return (!this.f5909i || y()) ? 0 : 1;
    }

    public final AHEWidgetNode w(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656417941")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1656417941", new Object[]{this, Integer.valueOf(i10)});
        }
        ArrayList<AHEWidgetNode> arrayList = this.f5905e;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
            return null;
        }
        return this.f5905e.get(i10);
    }

    public final AHERecyclerLayout x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-252146495") ? (AHERecyclerLayout) iSurgeon.surgeon$dispatch("-252146495", new Object[]{this}) : this.f5906f;
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742696189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1742696189", new Object[]{this})).booleanValue();
        }
        ArrayList<AHEWidgetNode> arrayList = this.f5905e;
        return arrayList == null || arrayList.isEmpty();
    }

    public final boolean z(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686165124")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("686165124", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return this.f5909i && i10 >= getItemCount() - v();
    }
}
