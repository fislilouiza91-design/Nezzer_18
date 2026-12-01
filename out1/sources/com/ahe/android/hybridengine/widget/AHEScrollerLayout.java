package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.c1;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHELinearLayoutManager;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEScrollerLayout extends AHEScrollLayoutBase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHESCROLLERLAYOUT_ANDROIDFIXSCROLLVERTICALCONFLICT = 3042866685285795334L;
    public static final long AHESCROLLERLAYOUT_DISABLECONTENTOFFSETRESET = -7541569833091285454L;
    public static final long AHESCROLLERLAYOUT_IGNOREREPEATRENDER = -1510047720479239593L;
    public static final long AHESCROLLERLAYOUT_OPENSCROLLERANIMATION = -7123870390816445523L;
    public static final long AHE_SCROLLER_LAYOUT = 5192418215958133202L;
    public static final long AHE_SCROLLER_LAYOUT_CONTENT_OFFSET = 1750803361827314031L;
    public static final long AHE_SCROLLER_LAYOUT_ITEM_PREFETCH = 3722067687195294700L;
    public static final int AHE_TAG_HAS_SCROLL_LISTENER = 2131362112;
    private boolean itemPrefetch = true;
    protected int contentOffset = -1;
    private boolean openScrollerAnimation = false;
    private boolean ignoreRepeatRender = false;
    private boolean disableContentOffsetReset = false;
    private boolean androidFixScrollVerticalConflict = false;

    @WidgetNode(id = AHEScrollerLayout.AHE_SCROLLER_LAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-82471651") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-82471651", new Object[]{this, obj}) : new AHEScrollerLayout();
        }
    }

    public static class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHEScrollerLayout f5588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p4.l f5589b = new p4.l(5288751146867425108L);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p4.l f5590c = new p4.l(9144262755562405950L);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p4.l f5591d = new p4.l(2691126191158604142L);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c1 f5592e = new c1();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final c1 f5593f = new c1();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f5595h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public AHERootView f5596i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public JSONObject f5597j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public JSONObject f5598k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public com.ahe.android.hybridengine.g f5599l;

        /* JADX INFO: renamed from: com.ahe.android.hybridengine.widget.AHEScrollerLayout$a$a, reason: collision with other inner class name */
        public class RunnableC0057a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0057a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-11770687")) {
                    iSurgeon.surgeon$dispatch("-11770687", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                aVar.f5589b.k(aVar.f5594g);
                aVar.f5589b.l(aVar.f5595h);
                AHEWidgetNode aHEWidgetNode = aVar.f5588a.indicatorWidgetNode;
                if (aHEWidgetNode != null) {
                    aHEWidgetNode.postEvent(aVar.f5589b);
                }
                aVar.f5588a.postEvent(aVar.f5589b);
            }
        }

        public static void b(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "519548043")) {
                iSurgeon.surgeon$dispatch("519548043", new Object[]{aVar});
                return;
            }
            if (aVar.f5588a.openScrollerAnimation) {
                JSONObject jSONObject = new JSONObject();
                aVar.f5597j = jSONObject;
                jSONObject.put("type", (Object) "BNAHE");
                JSONObject jSONObject2 = new JSONObject();
                aVar.f5598k = jSONObject2;
                aVar.f5597j.put("params", (Object) jSONObject2);
                aVar.f5598k.put("widget", (Object) aVar.f5588a);
                aVar.f5596i = aVar.f5588a.getAHERuntimeContext().T();
                aVar.f5599l = aVar.f5588a.getAHERuntimeContext().v();
            }
        }

        public final void c(RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-996809915")) {
                iSurgeon.surgeon$dispatch("-996809915", new Object[]{this, recyclerView});
            } else if (recyclerView instanceof AHENativeRecyclerView) {
                AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) recyclerView;
                g(aHENativeRecyclerView.getScrolledX());
                h(aHENativeRecyclerView.getScrolledY());
                new Handler(Looper.getMainLooper()).post(new RunnableC0057a());
            }
        }

        public final AHEScrollerLayout d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1586785075") ? (AHEScrollerLayout) iSurgeon.surgeon$dispatch("-1586785075", new Object[]{this}) : this.f5588a;
        }

        public final void e(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-331221392")) {
                iSurgeon.surgeon$dispatch("-331221392", new Object[]{this, str});
                return;
            }
            if (this.f5588a.openScrollerAnimation) {
                this.f5598k.put("offsetX", (Object) Integer.valueOf(this.f5594g));
                this.f5598k.put("offsetY", (Object) Integer.valueOf(this.f5595h));
                this.f5598k.put("action", (Object) str);
                this.f5598k.put("sourceId", (Object) this.f5588a.getUserId());
                this.f5599l.f(this.f5596i, this.f5597j);
            }
        }

        public final void f(RecyclerView recyclerView, p4.l lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1299786589")) {
                iSurgeon.surgeon$dispatch("-1299786589", new Object[]{this, recyclerView, lVar});
                return;
            }
            lVar.k(this.f5594g);
            lVar.l(this.f5595h);
            if (this.f5588a.getOrientation() == 0) {
                this.f5588a.contentOffset = this.f5594g;
            } else {
                this.f5588a.contentOffset = this.f5595h;
            }
            AHEWidgetNode aHEWidgetNode = this.f5588a.indicatorWidgetNode;
            if (aHEWidgetNode != null) {
                aHEWidgetNode.postEvent(lVar);
            }
            this.f5588a.postEvent(lVar);
        }

        public final void g(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-452038533")) {
                iSurgeon.surgeon$dispatch("-452038533", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f5594g = i10;
            }
        }

        public final void h(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-451115012")) {
                iSurgeon.surgeon$dispatch("-451115012", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f5595h = i10;
            }
        }

        public final void i(AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "425709016")) {
                iSurgeon.surgeon$dispatch("425709016", new Object[]{this, aHEScrollerLayout, recyclerView});
                return;
            }
            this.f5588a = aHEScrollerLayout;
            int orientation = aHEScrollerLayout.getOrientation();
            p4.l lVar = this.f5591d;
            p4.l lVar2 = this.f5590c;
            p4.l lVar3 = this.f5589b;
            c1 c1Var = this.f5593f;
            if (orientation == 0) {
                c1Var.f5046a = aHEScrollerLayout.contentHorizontalLength;
                aHEScrollerLayout.getMeasuredHeight();
                lVar3.j(c1Var);
                lVar2.j(c1Var);
                lVar.j(c1Var);
            } else {
                c1Var.f5046a = aHEScrollerLayout.getMeasuredWidth();
                lVar3.j(c1Var);
                lVar2.j(c1Var);
                lVar.j(c1Var);
            }
            int measuredWidth = aHEScrollerLayout.getMeasuredWidth();
            c1 c1Var2 = this.f5592e;
            c1Var2.f5046a = measuredWidth;
            aHEScrollerLayout.getMeasuredHeight();
            lVar3.n(c1Var2);
            lVar2.n(c1Var2);
            lVar.n(c1Var2);
            lVar3.m(recyclerView);
            lVar2.m(recyclerView);
            lVar.m(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1044347592")) {
                iSurgeon.surgeon$dispatch("1044347592", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            if (i10 == 1) {
                f(recyclerView, this.f5590c);
                e("scroll_beigin");
            } else if (i10 == 0) {
                f(recyclerView, this.f5591d);
                e("scroll_end");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-281625513")) {
                iSurgeon.surgeon$dispatch("-281625513", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            this.f5594g += i10;
            this.f5595h += i11;
            f(recyclerView, this.f5589b);
            e("scrolling");
        }
    }

    public static class b extends RecyclerView.Adapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k0 f5601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f5602b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AHEScrollerLayout f5604d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<AHEWidgetNode> f5603c = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5605e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5606f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p4.q f5607g = new p4.q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p4.q f5608h = new p4.q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);

        public static class a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public AHEWidgetNode f5609a;
        }

        public b(Context context, AHEScrollerLayout aHEScrollerLayout) {
            this.f5601a = aHEScrollerLayout.pipeline;
            this.f5602b = context;
            this.f5604d = aHEScrollerLayout;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1060211308")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1060211308", new Object[]{this})).intValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.f5603c;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1777012200") ? ((Long) iSurgeon.surgeon$dispatch("-1777012200", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            AHERuntimeContext aHERuntimeContextB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "75670245")) {
                iSurgeon.surgeon$dispatch("75670245", new Object[]{this, viewHolder, Integer.valueOf(i10)});
                return;
            }
            AHEWidgetNode aHEWidgetNodeP = p(i10);
            a aVar = (a) viewHolder;
            if (this.f5606f) {
                ViewGroup.LayoutParams layoutParams = aVar.itemView.getLayoutParams();
                if (layoutParams instanceof RecyclerView.LayoutParams) {
                    w(i10, (RecyclerView.LayoutParams) layoutParams);
                } else {
                    RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(this.f5604d.getMeasuredWidth(), this.f5604d.getMeasuredHeight());
                    aVar.itemView.setLayoutParams(layoutParams2);
                    w(i10, layoutParams2);
                }
            }
            AHEWidgetNode aHEWidgetNode = aVar.f5609a;
            p4.q qVar = this.f5607g;
            if (aHEWidgetNode == aHEWidgetNodeP && !this.f5604d.ignoreRepeatRender && !aVar.f5609a.getStatInPrivateFlags(AHEWidgetNode.AHE_WIDGET_NODE_FORCE_LAYOUT)) {
                qVar.f(i10);
                if (aHEWidgetNodeP.getBindingXExecutingMap() != null) {
                    aHEWidgetNodeP.getBindingXExecutingMap().clear();
                }
                aHEWidgetNodeP.sendBroadcastEvent(qVar);
                this.f5604d.postEvent(qVar);
                this.f5604d.addAppearWidget(aHEWidgetNodeP);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1549991074")) {
                aHERuntimeContextB = (AHERuntimeContext) iSurgeon2.surgeon$dispatch("1549991074", new Object[]{this, aHEWidgetNodeP});
            } else {
                aHERuntimeContextB = aHEWidgetNodeP.getAHERuntimeContext().b(aHEWidgetNodeP);
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContextB.m());
                hVar.f5155b = aHERuntimeContextB.k();
                aHERuntimeContextB.m0(hVar);
            }
            AHERuntimeContext aHERuntimeContext = aHERuntimeContextB;
            this.f5601a.g(aHEWidgetNodeP, null, viewHolder.itemView, aHERuntimeContext, this.f5604d.getOldWidthMeasureSpec(), this.f5604d.getOldHeightMeasureSpec(), i10);
            if (aHERuntimeContext.e0()) {
                AHEAppMonitor.i(aHERuntimeContext.f(), true);
            }
            aVar.f5609a = aHEWidgetNodeP;
            qVar.f(i10);
            if (aHEWidgetNodeP.getBindingXExecutingMap() != null) {
                aHEWidgetNodeP.getBindingXExecutingMap().clear();
            }
            aHEWidgetNodeP.sendBroadcastEvent(qVar);
            this.f5604d.postEvent(qVar);
            this.f5604d.addAppearWidget(aHEWidgetNodeP);
            if (aVar.itemView.getWidth() > 0 || aVar.itemView.getHeight() > 0) {
                AHEScrollerLayout aHEScrollerLayout = this.f5604d;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-471909433")) {
                    iSurgeon3.surgeon$dispatch("-471909433", new Object[]{this, aHEScrollerLayout});
                    return;
                }
                if (aHEScrollerLayout.getAHERuntimeContext().W() != null && !this.f5605e) {
                    aHEScrollerLayout.getAHERuntimeContext().W().a(aHEScrollerLayout.getClass().getSimpleName() + aHEScrollerLayout.userId, false);
                }
                this.f5605e = true;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1896150193")) {
                return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1896150193", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            k0 k0Var = this.f5601a;
            Context context = this.f5602b;
            return new a(k0Var == null ? new AHENativeFrameLayout(context) : k0Var.f(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1924400246")) {
                iSurgeon.surgeon$dispatch("1924400246", new Object[]{this, viewHolder});
                return;
            }
            p4.q qVar = this.f5608h;
            qVar.f(viewHolder.getAdapterPosition());
            this.f5604d.postEvent(qVar);
            a aVar = (a) viewHolder;
            AHEWidgetNode aHEWidgetNode = aVar.f5609a;
            if (aHEWidgetNode != null) {
                aHEWidgetNode.sendBroadcastEvent(qVar);
                this.f5604d.removeAppearWidget(aVar.f5609a);
            }
        }

        public AHEWidgetNode p(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "615063727") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("615063727", new Object[]{this, Integer.valueOf(i10)}) : this.f5603c.get(i10);
        }

        public final int q() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1871935562")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1871935562", new Object[]{this})).intValue();
            }
            return t() ? this.f5604d.getPaddingLeft() : this.f5604d.getPaddingRight();
        }

        public final int s() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "305474703")) {
                return ((Integer) iSurgeon.surgeon$dispatch("305474703", new Object[]{this})).intValue();
            }
            return t() ? this.f5604d.getPaddingRight() : this.f5604d.getPaddingLeft();
        }

        public final boolean t() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798717977")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-798717977", new Object[]{this})).booleanValue();
            }
            return this.f5604d.getDirection() == 1;
        }

        public final void u(ArrayList<AHEWidgetNode> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1016279086")) {
                iSurgeon.surgeon$dispatch("1016279086", new Object[]{this, arrayList});
            } else {
                this.f5603c = arrayList;
                this.f5605e = false;
            }
        }

        public final void v() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1074616729")) {
                iSurgeon.surgeon$dispatch("-1074616729", new Object[]{this, Boolean.FALSE});
            } else {
                this.f5606f = false;
            }
        }

        public final void w(int i10, RecyclerView.LayoutParams layoutParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1166046257")) {
                iSurgeon.surgeon$dispatch("1166046257", new Object[]{this, Integer.valueOf(i10), layoutParams});
                return;
            }
            if (this.f5604d.getOrientation() != 0) {
                if (i10 == 0) {
                    layoutParams.setMargins(s(), this.f5604d.getPaddingTop(), q(), 0);
                    return;
                } else if (i10 == this.f5603c.size() - 1) {
                    layoutParams.setMargins(s(), 0, q(), this.f5604d.getPaddingBottom());
                    return;
                } else {
                    layoutParams.setMargins(s(), 0, q(), 0);
                    return;
                }
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f5604d.getPaddingTop();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f5604d.getPaddingBottom();
            if (i10 == 0) {
                if (t()) {
                    layoutParams.setMargins(0, this.f5604d.getPaddingTop(), this.f5604d.getPaddingLeft(), this.f5604d.getPaddingBottom());
                    return;
                } else {
                    layoutParams.setMargins(this.f5604d.getPaddingLeft(), this.f5604d.getPaddingTop(), 0, this.f5604d.getPaddingBottom());
                    return;
                }
            }
            if (i10 != this.f5603c.size() - 1) {
                layoutParams.setMargins(0, this.f5604d.getPaddingTop(), 0, this.f5604d.getPaddingBottom());
            } else if (t()) {
                layoutParams.setMargins(this.f5604d.getPaddingRight(), this.f5604d.getPaddingTop(), 0, this.f5604d.getPaddingBottom());
            } else {
                layoutParams.setMargins(0, this.f5604d.getPaddingTop(), this.f5604d.getPaddingRight(), 0);
            }
        }

        public final void x(AHEScrollerLayout aHEScrollerLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1057090907")) {
                iSurgeon.surgeon$dispatch("1057090907", new Object[]{this, aHEScrollerLayout});
            } else {
                this.f5604d = aHEScrollerLayout;
                this.f5601a = aHEScrollerLayout.pipeline;
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "628811398") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("628811398", new Object[]{this, obj}) : new AHEScrollerLayout();
    }

    public void closeDefaultAnimator(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553767313")) {
            iSurgeon.surgeon$dispatch("-1553767313", new Object[]{this, recyclerView});
            return;
        }
        try {
            recyclerView.getItemAnimator().setAddDuration(0L);
            recyclerView.getItemAnimator().setChangeDuration(0L);
            recyclerView.getItemAnimator().setMoveDuration(0L);
            recyclerView.getItemAnimator().setRemoveDuration(0L);
            ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        } catch (Throwable unused) {
        }
    }

    public int getContentOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1463801035") ? ((Integer) iSurgeon.surgeon$dispatch("-1463801035", new Object[]{this})).intValue() : this.contentOffset;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955490850")) {
            return ((Integer) iSurgeon.surgeon$dispatch("955490850", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == AHESCROLLERLAYOUT_DISABLECONTENTOFFSETRESET) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public boolean isItemPrefetch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "930599304") ? ((Boolean) iSurgeon.surgeon$dispatch("930599304", new Object[]{this})).booleanValue() : this.itemPrefetch;
    }

    @NonNull
    public AHELinearLayoutManager newLinearLayoutManager(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1571064191") ? (AHELinearLayoutManager) iSurgeon.surgeon$dispatch("1571064191", new Object[]{this, context}) : new AHELinearLayoutManager(context);
    }

    public a newScrollListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-35290824") ? (a) iSurgeon.surgeon$dispatch("-35290824", new Object[]{this}) : new a();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455054994")) {
            iSurgeon.surgeon$dispatch("455054994", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEScrollerLayout) {
            AHEScrollerLayout aHEScrollerLayout = (AHEScrollerLayout) aHEWidgetNode;
            this.contentOffset = aHEScrollerLayout.contentOffset;
            this.itemPrefetch = aHEScrollerLayout.itemPrefetch;
            this.openScrollerAnimation = aHEScrollerLayout.openScrollerAnimation;
            this.ignoreRepeatRender = aHEScrollerLayout.ignoreRepeatRender;
            this.disableContentOffsetReset = aHEScrollerLayout.disableContentOffsetReset;
            this.androidFixScrollVerticalConflict = aHEScrollerLayout.androidFixScrollVerticalConflict;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248417070")) {
            return (View) iSurgeon.surgeon$dispatch("-248417070", new Object[]{this, context});
        }
        AHENativeRecyclerView aHENativeRecyclerView = new AHENativeRecyclerView(context);
        closeDefaultAnimator(aHENativeRecyclerView);
        return aHENativeRecyclerView;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        AHEScrollerLayout aHEScrollerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423266968")) {
            iSurgeon.surgeon$dispatch("-1423266968", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if ((view instanceof RecyclerView) && (aHEScrollerLayout = (AHEScrollerLayout) getAHERuntimeContext().b0()) != null) {
            AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) view;
            aHENativeRecyclerView.setNeedFixScrollConflict(this.androidFixScrollVerticalConflict ? 1 : 0);
            setLayoutManager(context, aHEScrollerLayout, aHENativeRecyclerView);
            int i10 = aHEScrollerLayout.contentOffset;
            if (i10 > -1) {
                if (getOrientation() == 1) {
                    aHENativeRecyclerView.needScrollAfterLayout(0, i10, aHEScrollerLayout.contentHorizontalLength, aHEScrollerLayout.contentVerticalLength);
                } else {
                    aHENativeRecyclerView.needScrollAfterLayout(i10, 0, aHEScrollerLayout.contentHorizontalLength, aHEScrollerLayout.contentVerticalLength);
                }
            }
            setAdapter(aHEScrollerLayout, aHENativeRecyclerView, context);
            setScrollListener(aHEScrollerLayout, aHENativeRecyclerView);
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null || arrayList.isEmpty() || getAHERuntimeContext() == null || getAHERuntimeContext().W() == null) {
                return;
            }
            getAHERuntimeContext().W().c(getClass().getSimpleName() + this.userId);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137369793")) {
            iSurgeon.surgeon$dispatch("1137369793", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHE_SCROLLER_LAYOUT_CONTENT_OFFSET) {
            this.contentOffset = i10;
            return;
        }
        if (j10 == AHE_SCROLLER_LAYOUT_ITEM_PREFETCH) {
            this.itemPrefetch = i10 != 0;
            return;
        }
        if (j10 == AHESCROLLERLAYOUT_OPENSCROLLERANIMATION) {
            this.openScrollerAnimation = i10 == 1;
            return;
        }
        if (j10 == AHESCROLLERLAYOUT_IGNOREREPEATRENDER) {
            this.ignoreRepeatRender = i10 != 0;
            return;
        }
        if (j10 == AHESCROLLERLAYOUT_DISABLECONTENTOFFSETRESET) {
            this.disableContentOffsetReset = i10 == 1;
        } else if (j10 == AHESCROLLERLAYOUT_ANDROIDFIXSCROLLVERTICALCONFLICT) {
            this.androidFixScrollVerticalConflict = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void setAdapter(AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355762430")) {
            iSurgeon.surgeon$dispatch("1355762430", new Object[]{this, aHEScrollerLayout, recyclerView, context});
            return;
        }
        b bVar = (b) recyclerView.getAdapter();
        if (bVar == null) {
            b bVar2 = new b(context, aHEScrollerLayout);
            bVar2.setHasStableIds(true);
            bVar2.u(aHEScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(bVar2);
            return;
        }
        bVar.u(aHEScrollerLayout.itemWidgetNodes);
        bVar.x(aHEScrollerLayout);
        if (!this.disableContentOffsetReset && this.contentOffset <= -1) {
            ((AHENativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, aHEScrollerLayout.contentHorizontalLength, aHEScrollerLayout.contentVerticalLength);
        }
        bVar.notifyDataSetChanged();
    }

    public void setContentOffset(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1255914613")) {
            iSurgeon.surgeon$dispatch("1255914613", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.contentOffset = i10;
        }
    }

    public void setItemPrefetch(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161918482")) {
            iSurgeon.surgeon$dispatch("-161918482", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.itemPrefetch = z10;
        }
    }

    public void setLayoutManager(Context context, AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980554672")) {
            iSurgeon.surgeon$dispatch("980554672", new Object[]{this, context, aHEScrollerLayout, recyclerView});
            return;
        }
        AHELinearLayoutManager aHELinearLayoutManagerNewLinearLayoutManager = (AHELinearLayoutManager) recyclerView.getLayoutManager();
        if (aHELinearLayoutManagerNewLinearLayoutManager == null) {
            aHELinearLayoutManagerNewLinearLayoutManager = newLinearLayoutManager(context);
            recyclerView.setLayoutManager(aHELinearLayoutManagerNewLinearLayoutManager);
        }
        if (getOrientation() == 1) {
            aHELinearLayoutManagerNewLinearLayoutManager.setOrientation(1);
        } else {
            aHELinearLayoutManagerNewLinearLayoutManager.setOrientation(0);
        }
        aHELinearLayoutManagerNewLinearLayoutManager.setItemPrefetchEnabled(aHEScrollerLayout.itemPrefetch);
        aHELinearLayoutManagerNewLinearLayoutManager.k(aHEScrollerLayout.scrollEnabled);
    }

    public void setScrollListener(AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713062350")) {
            iSurgeon.surgeon$dispatch("1713062350", new Object[]{this, aHEScrollerLayout, recyclerView});
            return;
        }
        int i10 = AHE_TAG_HAS_SCROLL_LISTENER;
        a aVar = (a) recyclerView.getTag(i10);
        if (aVar != null) {
            aVar.i(aHEScrollerLayout, recyclerView);
            aVar.c(recyclerView);
            a.b(aVar);
        } else {
            a aVarNewScrollListener = newScrollListener();
            aVarNewScrollListener.i(aHEScrollerLayout, recyclerView);
            recyclerView.addOnScrollListener(aVarNewScrollListener);
            recyclerView.setTag(i10, aVarNewScrollListener);
            aVarNewScrollListener.c(recyclerView);
            a.b(aVarNewScrollListener);
        }
    }
}
