package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHELinearLayoutManager;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.view.AHEScrollLinearLayoutManager;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHESliderLayout extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHESLIDERLAYOUT_AVOIDINCESSANTSCROLL = 6175561478597347134L;
    public static final long AHESLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID = 4501425988663277281L;
    public static final long AHESLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER = -5411074322938787347L;
    public static final long AHESLIDERLAYOUT_INTERCEPTTOUCHEVENT = -3458159313298372122L;
    public static final int AHESLIDERLAYOUT_INTERCEPTTOUCHEVENT_NONE = 0;
    public static final long AHESLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH = -4985343460365605412L;
    public static final long AHESLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY = 2622876492584549901L;
    public static final long AHESLIDERLAYOUT_SCROLLWITHPOSTMSG = -7857363928666175735L;
    public static final long AHE_SLIDER_LAYOUT = 7645421793448373229L;
    public static final long AHE_SLIDER_LAYOUT_AUTO_SCROLL = 2618773720063865426L;
    public static final long AHE_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL = 5501313022839937951L;
    public static final long AHE_SLIDER_LAYOUT_IS_INFINITE = -3537170322378136036L;
    public static final long AHE_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED = -7107533083539416402L;
    public static final long AHE_SLIDER_LAYOUT_ON_PAGE_CHANGE = -8975195222378757716L;
    public static final long AHE_SLIDER_LAYOUT_ON_SET_PAGE_INDEX = -3492248032330035060L;
    public static final long AHE_SLIDER_LAYOUT_PAGE_INDEX = 7816489696776271262L;
    private static final String TAG = "AHESliderLayout";
    private boolean autoScroll;
    private boolean isInfinite;
    private int pageIndex;
    private boolean manualSwitchEnabled = true;
    private int autoScrollInterval = 1000;
    private int interceptTouchEvent = 0;
    private boolean avoidIncessantScroll = false;
    private boolean disablePageSelectAndstartTimeOnPreRender = false;
    private boolean avoidIndexDeltaToLarge_Android = false;
    private boolean isInterceptMultipointTouch = true;
    private boolean scrollWithPostMsg = false;
    private boolean overrideCanScrollHorizontal = false;

    @WidgetNode(id = AHESliderLayout.AHE_SLIDER_LAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1694583620") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1694583620", new Object[]{this, obj}) : new AHESliderLayout();
        }
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f5610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5611b;

        public a(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f5610a = aHENativeAutoLoopRecyclerView;
            this.f5611b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "766547739")) {
                iSurgeon.surgeon$dispatch("766547739", new Object[]{this});
            } else {
                this.f5610a.scrollToPosition(this.f5611b);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f5612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5613b;

        public b(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f5612a = aHENativeAutoLoopRecyclerView;
            this.f5613b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1040906724")) {
                iSurgeon.surgeon$dispatch("-1040906724", new Object[]{this});
            } else {
                this.f5612a.scrollToPosition(this.f5613b);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f5614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHEScrollerLayout.a f5615b;

        public c(int i10, AHEScrollerLayout.a aVar) {
            this.f5614a = i10;
            this.f5615b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1446606109")) {
                iSurgeon.surgeon$dispatch("1446606109", new Object[]{this});
                return;
            }
            int i10 = this.f5614a;
            AHEScrollerLayout.a aVar = this.f5615b;
            if (i10 == 0) {
                aVar.g(1);
                aVar.e("scrolling");
                aVar.g(0);
            }
            aVar.e("scrolling");
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f5616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5617b;

        public d(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f5616a = aHENativeAutoLoopRecyclerView;
            this.f5617b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-360848354")) {
                iSurgeon.surgeon$dispatch("-360848354", new Object[]{this});
                return;
            }
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5616a;
            int i10 = this.f5617b;
            aHENativeAutoLoopRecyclerView.scrollToPosition(i10);
            aHENativeAutoLoopRecyclerView.setCurrentIndex(i10);
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f5618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5619b;

        public e(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f5618a = aHENativeAutoLoopRecyclerView;
            this.f5619b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2126664479")) {
                iSurgeon.surgeon$dispatch("2126664479", new Object[]{this});
                return;
            }
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5618a;
            int i10 = this.f5619b;
            aHENativeAutoLoopRecyclerView.smoothScrollToPosition(i10);
            aHENativeAutoLoopRecyclerView.setCurrentIndex(i10);
        }
    }

    public class f implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHEScrollerLayout.a f5620a;

        public f(AHEScrollerLayout.a aVar) {
            this.f5620a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "319210016")) {
                iSurgeon.surgeon$dispatch("319210016", new Object[]{this});
            } else {
                this.f5620a.e("scrolling");
            }
        }
    }

    public class g implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f5621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5622b;

        public g(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f5621a = aHENativeAutoLoopRecyclerView;
            this.f5622b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1488244447")) {
                iSurgeon.surgeon$dispatch("-1488244447", new Object[]{this});
            } else {
                this.f5621a.scrollToPosition(this.f5622b);
            }
        }
    }

    public static class h extends AHEScrollerLayout.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.b, androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1089780000")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1089780000", new Object[]{this})).intValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.f5603c;
            if (arrayList == null || arrayList.size() == 0) {
                return 0;
            }
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "433071047")) {
                return ((Integer) iSurgeon.surgeon$dispatch("433071047", new Object[]{this, Integer.valueOf(i10)})).intValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.f5603c;
            return arrayList.get(i10 % arrayList.size()).getAutoId();
        }

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.b
        public final AHEWidgetNode p(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1994453189") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1994453189", new Object[]{this, Integer.valueOf(i10)}) : super.p(i10 % this.f5603c.size());
        }
    }

    public static class i implements AHENativeAutoLoopRecyclerView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHESliderLayout f5623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p4.g f5625c;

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
        @Override // com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView.b
        public final void onPageSelected(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-351192979")) {
                iSurgeon.surgeon$dispatch("-351192979", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            int i11 = this.f5624b;
            AHESliderLayout aHESliderLayout = this.f5623a;
            if (i11 == 0) {
                AHERuntimeContext aHERuntimeContext = aHESliderLayout.getAHERuntimeContext();
                TextUtils.isEmpty(aHERuntimeContext.m());
                ArrayList arrayList = new ArrayList();
                System.nanoTime();
                aHERuntimeContext.k();
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 200000);
                aVar.f5163e = androidx.appcompat.view.menu.c.a(i10, "position=");
                arrayList.add(aVar);
                return;
            }
            AHERuntimeContext aHERuntimeContext2 = aHESliderLayout.getAHERuntimeContext();
            if (aHERuntimeContext2 == null) {
                return;
            }
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) aHERuntimeContext2.K();
            if (aHENativeAutoLoopRecyclerView != null) {
                aHENativeAutoLoopRecyclerView.setSaveInstanceState(null);
                boolean z10 = aHESliderLayout.isInfinite;
                p4.g gVar = this.f5625c;
                if (z10) {
                    gVar.f(i10 % i11);
                } else {
                    gVar.f(i10);
                }
                AHEWidgetNode aHEWidgetNode = aHESliderLayout.indicatorWidgetNode;
                if (aHEWidgetNode != null) {
                    aHEWidgetNode.postEvent(gVar);
                }
                aHESliderLayout.setPageIndex(gVar.f15251d);
                aHESliderLayout.postEvent(gVar);
                return;
            }
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext2.m());
            hVar.f5155b = aHERuntimeContext2.k();
            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 200001);
            AHEWidgetNode referenceNode = aHESliderLayout.getReferenceNode();
            WeakReference<View> wRView = referenceNode != null ? referenceNode.getWRView() : null;
            StringBuilder sb2 = new StringBuilder("flattenWidgetNode is");
            sb2.append(referenceNode == null ? "null" : "notNull");
            sb2.append("weakReferenceView is");
            sb2.append(wRView == null ? "null" : "notNull");
            aVar2.f5163e = sb2.toString();
            try {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("thread info:");
                sb3.append(Thread.currentThread().getName());
                AHEWidgetNode aHEWidgetNodeB0 = aHERuntimeContext2.b0();
                if (aHEWidgetNodeB0 != null) {
                    sb3.append("expandedWT != null\n ");
                    if (aHEWidgetNodeB0.getReferenceNode() == null) {
                        sb3.append("flatten == null");
                    }
                } else {
                    sb3.append("expandedWT == null\n ");
                }
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                if (stackTrace != null) {
                    for (int i12 = 0; i12 < stackTrace.length; i12++) {
                        sb3.append(stackTrace[i12].getClassName() + Constants.Prefix.COLOR_PREFIX + stackTrace[i12].getMethodName() + " #" + stackTrace[i12].getLineNumber() + "\n");
                    }
                }
                b5.b.a(sb3.toString());
                aVar2.f5163e += sb3.toString();
                hVar.f5156c.add(aVar2);
                AHEAppMonitor.h(hVar);
            } catch (Throwable th2) {
                try {
                    n4.a.b(th2);
                } finally {
                    hVar.f5156c.add(aVar2);
                    AHEAppMonitor.h(hVar);
                }
            }
        }
    }

    public static class j extends AHEScrollerLayout.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f5626m;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AHENativeAutoLoopRecyclerView f5627a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f5628b;

            public a(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
                this.f5627a = aHENativeAutoLoopRecyclerView;
                this.f5628b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1490847109")) {
                    iSurgeon.surgeon$dispatch("-1490847109", new Object[]{this});
                } else {
                    this.f5627a.scrollToPosition(this.f5628b);
                }
            }
        }

        public j(boolean z10) {
            this.f5626m = z10;
        }

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.a, androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1300690738")) {
                iSurgeon.surgeon$dispatch("-1300690738", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i10);
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) recyclerView;
            if (i10 != 0) {
                if (iFindFirstVisibleItemPosition == 0 && iFindLastVisibleItemPosition == 1 && i10 == 1) {
                    b5.b.c(AHESliderLayout.TAG, AHESliderLayout.TAG, "first = 0 && last = 1 protect index。set current index = " + iFindFirstVisibleItemPosition);
                    aHENativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
                    if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                        aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
                        return;
                    }
                    return;
                }
                return;
            }
            int currentIndex = aHENativeAutoLoopRecyclerView.getCurrentIndex();
            p4.l lVar = this.f5589b;
            if (currentIndex == iFindFirstVisibleItemPosition || iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                return;
            }
            b5.b.c(AHESliderLayout.TAG, AHESliderLayout.TAG, "onScrollStateChanged state idle。 currentIndex = " + aHENativeAutoLoopRecyclerView.getCurrentIndex() + ";firstVisiblePosition = " + iFindFirstVisibleItemPosition + ";delta = " + (iFindFirstVisibleItemPosition - aHENativeAutoLoopRecyclerView.getCurrentIndex()));
            aHENativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
            if (this.f5626m && !s5.c.e(new a(aHENativeAutoLoopRecyclerView, iFindFirstVisibleItemPosition))) {
                b5.b.c(AHESliderLayout.TAG, AHESliderLayout.TAG, "onScrollStateChanged state idle scrollToPosition failed, position =  " + iFindFirstVisibleItemPosition);
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200004);
                aVar.f5163e = androidx.appcompat.view.menu.c.a(iFindFirstVisibleItemPosition, "onScrollStateChanged state idle scrollToPosition failed, position =  ");
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
            if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
            }
            if (d().getOrientation() == 0) {
                AHEScrollerLayout.a aVar2 = (AHEScrollerLayout.a) aHENativeAutoLoopRecyclerView.getTag(AHEScrollerLayout.AHE_TAG_HAS_SCROLL_LISTENER);
                int measuredWidth = d().getMeasuredWidth();
                if (measuredWidth == 0 || aVar2.f5594g % measuredWidth == 0) {
                    return;
                }
                if (aVar2.d() != null) {
                    ArrayList<AHEWidgetNode> arrayList = aVar2.d().itemWidgetNodes;
                }
                int measuredWidth2 = d().getMeasuredWidth() * iFindFirstVisibleItemPosition;
                aHENativeAutoLoopRecyclerView.setScrolledX(measuredWidth2);
                aHENativeAutoLoopRecyclerView.setScrolledY(0);
                aVar2.g(measuredWidth2);
                aVar2.h(0);
                f(recyclerView, lVar);
                e("scroll_end");
            }
        }
    }

    private int calculateTargetIndex(AHESliderLayout aHESliderLayout, int i10) {
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563579973")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1563579973", new Object[]{this, aHESliderLayout, Integer.valueOf(i10)})).intValue();
        }
        ArrayList<AHEWidgetNode> arrayList = aHESliderLayout.itemWidgetNodes;
        int size = arrayList != null ? arrayList.size() : 0;
        if (!aHESliderLayout.isInfinite) {
            i11 = i10;
        } else if (size != 0) {
            i11 = ((536870911 / size) * size) + i10;
        }
        StringBuilder sbB = androidx.recyclerview.widget.b.b(i11, "calculateTargetIndex = ", i10, ";pageIndex = ", ";itemCount = ");
        sbB.append(size);
        b5.b.c(TAG, TAG, sbB.toString());
        return i11;
    }

    private void scrollToIndexOnIsNotInfinite(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, AHESliderLayout aHESliderLayout, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277202626")) {
            iSurgeon.surgeon$dispatch("277202626", new Object[]{this, aHENativeAutoLoopRecyclerView, aHESliderLayout, Integer.valueOf(i10)});
            return;
        }
        if (i10 > 0) {
            if (getOrientation() != 0) {
                s5.c.e(new g(aHENativeAutoLoopRecyclerView, i10));
                return;
            }
            AHEScrollerLayout.a aVar = (AHEScrollerLayout.a) aHENativeAutoLoopRecyclerView.getTag(AHEScrollerLayout.AHE_TAG_HAS_SCROLL_LISTENER);
            aHENativeAutoLoopRecyclerView.needScrollAfterLayout(getMeasuredWidth() * i10, 0, aHESliderLayout.contentHorizontalLength, aHESliderLayout.contentVerticalLength);
            aVar.f(aHENativeAutoLoopRecyclerView, new p4.m(AHE_SLIDER_LAYOUT_ON_SET_PAGE_INDEX));
            s5.c.e(new f(aVar));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149507155") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-149507155", new Object[]{this, obj}) : new AHESliderLayout();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869967797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1869967797", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHESliderLayout)) {
            return true;
        }
        AHESliderLayout aHESliderLayout = (AHESliderLayout) aHEWidgetNode;
        if (this.isInfinite == aHESliderLayout.isInfinite && this.autoScrollInterval == aHESliderLayout.autoScrollInterval && this.autoScroll == aHESliderLayout.autoScroll && this.avoidIndexDeltaToLarge_Android == aHESliderLayout.avoidIndexDeltaToLarge_Android && this.disablePageSelectAndstartTimeOnPreRender == aHESliderLayout.disablePageSelectAndstartTimeOnPreRender) {
            return super.changed(aHEWidgetNode);
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393269285")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-393269285", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == AHE_SLIDER_LAYOUT_AUTO_SCROLL) {
            return 0;
        }
        if (j10 == AHE_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL) {
            return 1000;
        }
        if (j10 == -3537170322378136036L) {
            return 0;
        }
        if (j10 == AHE_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            return 1;
        }
        if (j10 == AHESLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER || j10 == AHE_SLIDER_LAYOUT_PAGE_INDEX) {
            return 0;
        }
        if (j10 == AHESLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            return 1;
        }
        if (j10 == AHESLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID || j10 == AHESLIDERLAYOUT_SCROLLWITHPOSTMSG) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getPageIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "355092663") ? ((Integer) iSurgeon.surgeon$dispatch("355092663", new Object[]{this})).intValue() : this.pageIndex;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase
    public int measureSpecForChild(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816538848") ? ((Integer) iSurgeon.surgeon$dispatch("-1816538848", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : i11;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    @NonNull
    public AHELinearLayoutManager newLinearLayoutManager(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2066274168") ? (AHELinearLayoutManager) iSurgeon.surgeon$dispatch("2066274168", new Object[]{this, context}) : new AHEScrollLinearLayoutManager(context, getOrientation());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public AHEScrollerLayout.a newScrollListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479687823")) {
            return (AHEScrollerLayout.a) iSurgeon.surgeon$dispatch("-479687823", new Object[]{this});
        }
        if (getAHERuntimeContext() != null) {
            getAHERuntimeContext().m();
        }
        return new j(this.avoidIndexDeltaToLarge_Android);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243716615")) {
            iSurgeon.surgeon$dispatch("-1243716615", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHESliderLayout) {
            AHESliderLayout aHESliderLayout = (AHESliderLayout) aHEWidgetNode;
            this.isInfinite = aHESliderLayout.isInfinite;
            this.pageIndex = aHESliderLayout.pageIndex;
            this.autoScrollInterval = aHESliderLayout.autoScrollInterval;
            this.autoScroll = aHESliderLayout.autoScroll;
            this.manualSwitchEnabled = aHESliderLayout.manualSwitchEnabled;
            this.disablePageSelectAndstartTimeOnPreRender = aHESliderLayout.disablePageSelectAndstartTimeOnPreRender;
            this.interceptTouchEvent = aHESliderLayout.interceptTouchEvent;
            this.avoidIncessantScroll = aHESliderLayout.avoidIncessantScroll;
            this.isInterceptMultipointTouch = aHESliderLayout.isInterceptMultipointTouch;
            this.avoidIndexDeltaToLarge_Android = aHESliderLayout.avoidIndexDeltaToLarge_Android;
            this.scrollWithPostMsg = aHESliderLayout.scrollWithPostMsg;
            this.overrideCanScrollHorizontal = aHESliderLayout.overrideCanScrollHorizontal;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "583339449") ? (View) iSurgeon.surgeon$dispatch("583339449", new Object[]{this, context}) : new AHENativeAutoLoopRecyclerView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        AHERootView aHERootViewT;
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView;
        int measuredWidth;
        int scrolledX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810058747")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1810058747", new Object[]{this, cVar})).booleanValue();
        }
        if (!super.onEvent(cVar) && (aHERootViewT = getAHERuntimeContext().T()) != null) {
            if (aHERootViewT.hasAHERootViewLifeCycle() && (aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) getAHERuntimeContext().K()) != null) {
                aHENativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(false);
                long jB = cVar.b();
                if (5288671110273408574L == jB) {
                    aHENativeAutoLoopRecyclerView.startTimer();
                    if (!aHENativeAutoLoopRecyclerView.isAutoPlay() && getOrientation() == 0 && !aHENativeAutoLoopRecyclerView.isNeedScrollAfterLayout() && (measuredWidth = getMeasuredWidth()) != 0 && (scrolledX = aHENativeAutoLoopRecyclerView.getScrolledX() % measuredWidth) != 0) {
                        int measuredWidth2 = getMeasuredWidth() / 2;
                        int scrolledX2 = aHENativeAutoLoopRecyclerView.getScrolledX() / measuredWidth;
                        if (scrolledX > measuredWidth2) {
                            aHENativeAutoLoopRecyclerView.scrollBy(measuredWidth - scrolledX, 0);
                            scrolledX2++;
                        } else {
                            aHENativeAutoLoopRecyclerView.scrollBy(-scrolledX, 0);
                        }
                        b5.b.c(TAG, TAG, "onAppear correct index。  oldIndex = " + aHENativeAutoLoopRecyclerView.getCurrentIndex() + ";newIndex = " + scrolledX2 + ";delta = " + (scrolledX2 - aHENativeAutoLoopRecyclerView.getCurrentIndex()));
                        aHENativeAutoLoopRecyclerView.setCurrentIndex(scrolledX2);
                        if (this.avoidIndexDeltaToLarge_Android && !s5.c.e(new b(aHENativeAutoLoopRecyclerView, scrolledX2))) {
                            b5.b.c(TAG, TAG, "onAppear correct index scrollToPosition failed, position =  " + scrolledX2);
                            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200005);
                            aVar.f5163e = androidx.appcompat.view.menu.c.a(scrolledX2, "onAppear correct index scrollToPosition failed, position =  ");
                            hVar.f5156c.add(aVar);
                            AHEAppMonitor.h(hVar);
                        }
                        if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                            aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(scrolledX2);
                        }
                        s5.c.e(new c(scrolledX2, (AHEScrollerLayout.a) aHENativeAutoLoopRecyclerView.getTag(AHEScrollerLayout.AHE_TAG_HAS_SCROLL_LISTENER)));
                    }
                } else if (5388973340095122049L == jB) {
                    try {
                        aHENativeAutoLoopRecyclerView.stopTimer();
                        aHENativeAutoLoopRecyclerView.setSaveInstanceState(aHENativeAutoLoopRecyclerView.getLayoutManager().onSaveInstanceState());
                        return true;
                    } catch (Throwable th2) {
                        n4.a.b(th2);
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        AHESliderLayout aHESliderLayout;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408618655")) {
            iSurgeon.surgeon$dispatch("-1408618655", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if ((view instanceof AHENativeAutoLoopRecyclerView) && (aHESliderLayout = (AHESliderLayout) getAHERuntimeContext().b0()) != null) {
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) view;
            aHENativeAutoLoopRecyclerView.setOverrideCanScrollHorizontal(this.overrideCanScrollHorizontal);
            aHENativeAutoLoopRecyclerView.setAEHybridXEngine(getAHERuntimeContext().v().e());
            aHENativeAutoLoopRecyclerView.setNestedType(this.interceptTouchEvent);
            aHENativeAutoLoopRecyclerView.setInterceptMultipointTouch(this.isInterceptMultipointTouch);
            int iCalculateTargetIndex = calculateTargetIndex(aHESliderLayout, aHESliderLayout.pageIndex);
            AHERootView aHERootViewT = getAHERuntimeContext().T();
            if (aHERootViewT == null) {
                return;
            }
            aHENativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(!aHERootViewT.hasAHERootViewLifeCycle());
            b5.b.c(TAG, TAG, "onRenderView oldIndex = " + aHENativeAutoLoopRecyclerView.getCurrentIndex() + ";newIndex = " + iCalculateTargetIndex + ";delta = " + (iCalculateTargetIndex - aHENativeAutoLoopRecyclerView.getCurrentIndex()));
            aHENativeAutoLoopRecyclerView.setCurrentIndex(iCalculateTargetIndex);
            if (aHESliderLayout.isInfinite) {
                boolean zE = s5.c.e(new a(aHENativeAutoLoopRecyclerView, iCalculateTargetIndex));
                if (this.avoidIndexDeltaToLarge_Android && !zE) {
                    b5.b.c(TAG, TAG, "onRenderView scrollToPosition failed, targetIndex = " + iCalculateTargetIndex);
                    com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200003);
                    aVar.f5163e = androidx.appcompat.view.menu.c.a(iCalculateTargetIndex, "onRenderView scrollToPosition failed, targetIndex = ");
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                }
            } else {
                scrollToIndexOnIsNotInfinite(aHENativeAutoLoopRecyclerView, aHESliderLayout, iCalculateTargetIndex);
            }
            ArrayList<AHEWidgetNode> arrayList = aHESliderLayout.itemWidgetNodes;
            int size = arrayList != null ? arrayList.size() : 0;
            i iVar = new i();
            iVar.f5625c = new p4.g(-8975195222378757716L);
            iVar.f5623a = aHESliderLayout;
            iVar.f5624b = size;
            aHENativeAutoLoopRecyclerView.setOnPageChangeListener(iVar);
            if (!this.disablePageSelectAndstartTimeOnPreRender || getAHERuntimeContext().R() != 2) {
                iVar.onPageSelected(iCalculateTargetIndex);
            }
            aHENativeAutoLoopRecyclerView.setManualSwitchEnabled(this.manualSwitchEnabled);
            aHENativeAutoLoopRecyclerView.setAvoidIncessantScroll(this.avoidIncessantScroll);
            if (!aHESliderLayout.isInfinite || (i10 = aHESliderLayout.autoScrollInterval) <= 0 || !aHESliderLayout.autoScroll || !aHESliderLayout.scrollEnabled) {
                aHENativeAutoLoopRecyclerView.stopTimer();
                aHENativeAutoLoopRecyclerView.setAutoPlay(false);
                return;
            }
            aHENativeAutoLoopRecyclerView.setInterval(i10);
            aHENativeAutoLoopRecyclerView.setAutoPlay(true);
            if (this.disablePageSelectAndstartTimeOnPreRender && getAHERuntimeContext().R() == 2) {
                return;
            }
            aHENativeAutoLoopRecyclerView.startTimer();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979868888")) {
            iSurgeon.surgeon$dispatch("-979868888", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHE_SLIDER_LAYOUT_AUTO_SCROLL) {
            this.autoScroll = i10 != 0;
            return;
        }
        if (j10 == AHE_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL) {
            this.autoScrollInterval = Math.max(0, i10);
            return;
        }
        if (j10 == AHE_SLIDER_LAYOUT_PAGE_INDEX) {
            this.pageIndex = Math.max(0, i10);
            return;
        }
        if (j10 == -3537170322378136036L) {
            this.isInfinite = i10 != 0;
            return;
        }
        if (j10 == AHE_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            this.manualSwitchEnabled = i10 != 0;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER) {
            this.disablePageSelectAndstartTimeOnPreRender = i10 != 0;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_INTERCEPTTOUCHEVENT) {
            this.interceptTouchEvent = i10;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_AVOIDINCESSANTSCROLL) {
            this.avoidIncessantScroll = i10 != 0;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID) {
            this.avoidIndexDeltaToLarge_Android = i10 != 0;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            this.isInterceptMultipointTouch = i10 != 0;
            return;
        }
        if (j10 == AHESLIDERLAYOUT_SCROLLWITHPOSTMSG) {
            this.scrollWithPostMsg = i10 != 0;
        } else if (j10 == AHESLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY) {
            this.overrideCanScrollHorizontal = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void scrollToPageIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767869221")) {
            iSurgeon.surgeon$dispatch("1767869221", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (getAHERuntimeContext().K() instanceof AHENativeAutoLoopRecyclerView) {
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) getAHERuntimeContext().K();
            AHESliderLayout aHESliderLayout = (AHESliderLayout) getAHERuntimeContext().b0();
            int iCalculateTargetIndex = calculateTargetIndex(aHESliderLayout, i10);
            if (aHESliderLayout.isInfinite) {
                s5.c.e(new d(aHENativeAutoLoopRecyclerView, iCalculateTargetIndex));
            } else {
                scrollToIndexOnIsNotInfinite(aHENativeAutoLoopRecyclerView, aHESliderLayout, iCalculateTargetIndex);
            }
            AHENativeAutoLoopRecyclerView.b onPageChangeListener = aHENativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (this.disablePageSelectAndstartTimeOnPreRender && getAHERuntimeContext().R() == 2) {
                return;
            }
            onPageChangeListener.onPageSelected(iCalculateTargetIndex);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public void setAdapter(AHEScrollerLayout aHEScrollerLayout, @NonNull RecyclerView recyclerView, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767705509")) {
            iSurgeon.surgeon$dispatch("1767705509", new Object[]{this, aHEScrollerLayout, recyclerView, context});
            return;
        }
        AHESliderLayout aHESliderLayout = (AHESliderLayout) aHEScrollerLayout;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (aHESliderLayout.isInfinite) {
            if (!(adapter instanceof h)) {
                h hVar = new h(context, aHEScrollerLayout);
                hVar.u(aHEScrollerLayout.itemWidgetNodes);
                recyclerView.setAdapter(hVar);
                return;
            } else {
                h hVar2 = (h) adapter;
                hVar2.u(aHEScrollerLayout.itemWidgetNodes);
                hVar2.x(aHESliderLayout);
                hVar2.notifyDataSetChanged();
                return;
            }
        }
        if (adapter instanceof h) {
            recyclerView.setAdapter(null);
            AHEScrollerLayout.b bVar = new AHEScrollerLayout.b(context, aHEScrollerLayout);
            bVar.setHasStableIds(true);
            bVar.u(aHEScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(bVar);
        } else if (adapter == null) {
            AHEScrollerLayout.b bVar2 = new AHEScrollerLayout.b(context, aHEScrollerLayout);
            bVar2.setHasStableIds(true);
            bVar2.u(aHEScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(bVar2);
        } else {
            AHEScrollerLayout.b bVar3 = (AHEScrollerLayout.b) recyclerView.getAdapter();
            bVar3.u(aHEScrollerLayout.itemWidgetNodes);
            bVar3.x(aHEScrollerLayout);
            if (this.pageIndex == 0) {
                ((AHENativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, aHEScrollerLayout.contentHorizontalLength, aHEScrollerLayout.contentVerticalLength, this.scrollWithPostMsg);
            }
            Parcelable saveInstanceState = ((AHENativeAutoLoopRecyclerView) recyclerView).getSaveInstanceState();
            if (saveInstanceState != null) {
                recyclerView.getLayoutManager().onRestoreInstanceState(saveInstanceState);
            }
            adapter.notifyDataSetChanged();
        }
        ((AHEScrollerLayout.b) recyclerView.getAdapter()).v();
    }

    public void setInterceptMultipointTouch(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080169949")) {
            iSurgeon.surgeon$dispatch("-1080169949", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isInterceptMultipointTouch = z10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public void setLayoutManager(Context context, AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601914135")) {
            iSurgeon.surgeon$dispatch("601914135", new Object[]{this, context, aHEScrollerLayout, recyclerView});
            return;
        }
        super.setLayoutManager(context, aHEScrollerLayout, recyclerView);
        AHEScrollLinearLayoutManager aHEScrollLinearLayoutManager = (AHEScrollLinearLayoutManager) recyclerView.getLayoutManager();
        if (getOrientation() == 1) {
            aHEScrollLinearLayoutManager.l(getHeight());
        } else {
            aHEScrollLinearLayoutManager.l(getWidth());
        }
    }

    public void setPageIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586524979")) {
            iSurgeon.surgeon$dispatch("586524979", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageIndex = i10;
        }
    }

    public void smoothScrollToPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350201039")) {
            iSurgeon.surgeon$dispatch("-1350201039", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (getAHERuntimeContext().K() instanceof AHENativeAutoLoopRecyclerView) {
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) getAHERuntimeContext().K();
            int iCalculateTargetIndex = calculateTargetIndex((AHESliderLayout) getAHERuntimeContext().b0(), i10);
            s5.c.e(new e(aHENativeAutoLoopRecyclerView, iCalculateTargetIndex));
            AHENativeAutoLoopRecyclerView.b onPageChangeListener = aHENativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (this.disablePageSelectAndstartTimeOnPreRender && getAHERuntimeContext().R() == 2) {
                return;
            }
            onPageChangeListener.onPageSelected(iCalculateTargetIndex);
        }
    }

    public void startTimer() {
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759389390")) {
            iSurgeon.surgeon$dispatch("759389390", new Object[]{this});
            return;
        }
        if ((getAHERuntimeContext().K() instanceof AHENativeAutoLoopRecyclerView) && (aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) getAHERuntimeContext().K()) != null && this.isInfinite && (i10 = this.autoScrollInterval) > 0 && this.autoScroll && this.scrollEnabled) {
            aHENativeAutoLoopRecyclerView.setInterval(i10);
            aHENativeAutoLoopRecyclerView.setAutoPlay(true);
            if (this.disablePageSelectAndstartTimeOnPreRender && getAHERuntimeContext().R() == 2) {
                return;
            }
            aHENativeAutoLoopRecyclerView.startTimer();
        }
    }

    public void stopTimer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271087222")) {
            iSurgeon.surgeon$dispatch("1271087222", new Object[]{this});
        } else if (getAHERuntimeContext().K() instanceof AHENativeAutoLoopRecyclerView) {
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) getAHERuntimeContext().K();
            aHENativeAutoLoopRecyclerView.stopTimer();
            aHENativeAutoLoopRecyclerView.setAutoPlay(false);
        }
    }
}
