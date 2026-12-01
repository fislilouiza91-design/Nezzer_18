package com.aliexpress.component.ahe.view.snap;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeflash.health.t;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.List;
import p4.o;
import p4.p;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHESnapScrollerLayoutWidgetNode extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEPAGESCROLLLAYOUT_AEPAGESCROLLLAYOUT = 8238234803557172226L;
    public static final long DXAELOOPVIEWLAYOUTV2_STARTLOOP = -7438709588925531183L;
    public static final long DXAELOOPVIEWLAYOUTV2_STOPLOOP = 6473672261527970920L;
    public static final long DXAEPAGESCROLLLAYOUT_AUTOSCROLL = 2581999839571595826L;
    public static final long DXAEPAGESCROLLLAYOUT_AUTOSCROLLAFTERUSERACTION = 4412851277221584432L;
    public static final long DXAEPAGESCROLLLAYOUT_AUTOSCROLLINTERVAL = 1813392374531439487L;
    public static final long DXAEPAGESCROLLLAYOUT_AUTOSCROLLOFFSET = 3148641103652034751L;
    public static final long DXAEPAGESCROLLLAYOUT_ISANIMATION = -8751205179458675577L;
    public static final long DXAEPAGESCROLLLAYOUT_ISINFINITE = -3537170322378136036L;
    public static final long DXAEPAGESCROLLLAYOUT_ISITEMCENTER = 7882298622227780056L;
    public static final long DXAEPAGESCROLLLAYOUT_ITEMPAGEENABLED = -1212572298954661146L;
    private static final String TAG = "DXSnapScrollerLayoutWidgetNode";
    private RecyclerView.Adapter adapter;
    private boolean autoScroll;
    private int autoscrollOffset;
    private com.aliexpress.component.ahe.view.snap.a.c snapListener;
    private boolean autoScrollAfterUserAction = true;
    private GravitySnapRecyclerView mRecyclerView = null;
    private AHESnapScrollerLayoutWidgetNode snapScrollerLayout = null;
    private int autoScrollInterval = SecExceptionCode.SEC_ERROR_ORANGE;
    private boolean itemPageEnabled = false;
    private final boolean needFixScrollConflict = true;
    private final int SCROLL_MSG = 1;
    private boolean isScrollEnd = false;
    private boolean isItemCenter = false;
    private boolean isScrollStart = false;
    private boolean isInfinite = false;
    private int itemCount = 0;
    protected int preSubIndex = 0;
    private Handler handler = null;
    private boolean isAnimation = false;
    private int totalScrollX = com.aliexpress.service.utils.a.i(com.aidc.immortal.a.a);
    private final LinearInterpolator linearInterpolator = new LinearInterpolator();

    @WidgetNode(id = AHESnapScrollerLayoutWidgetNode.AHEAEPAGESCROLLLAYOUT_AEPAGESCROLLLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1968784312") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1968784312", new Object[]{this, obj}) : new AHESnapScrollerLayoutWidgetNode();
        }
    }

    public class a implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1299167791")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1299167791", new Object[]{this, view, motionEvent})).booleanValue();
            }
            if (motionEvent.getX() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode = AHESnapScrollerLayoutWidgetNode.this;
                aHESnapScrollerLayoutWidgetNode.isScrollEnd = true;
                aHESnapScrollerLayoutWidgetNode.isScrollStart = false;
                aHESnapScrollerLayoutWidgetNode.getHandler().removeCallbacksAndMessages(null);
            }
            return false;
        }
    }

    public class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1773332049")) {
                iSurgeon.surgeon$dispatch("-1773332049", new Object[]{this, message});
                return;
            }
            super.handleMessage(message);
            StringBuilder sb = new StringBuilder("handleMessage mRecyclerView = ");
            AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode = AHESnapScrollerLayoutWidgetNode.this;
            sb.append(aHESnapScrollerLayoutWidgetNode.mRecyclerView);
            sb.append(", handler = ");
            sb.append(aHESnapScrollerLayoutWidgetNode.handler);
            l.a(AHESnapScrollerLayoutWidgetNode.TAG, sb.toString(), new Object[0]);
            if (message.what != 1 || aHESnapScrollerLayoutWidgetNode.mRecyclerView == null || aHESnapScrollerLayoutWidgetNode.isScrollEnd) {
                aHESnapScrollerLayoutWidgetNode.isScrollEnd = true;
                aHESnapScrollerLayoutWidgetNode.isScrollStart = false;
                aHESnapScrollerLayoutWidgetNode.handler.removeCallbacksAndMessages(null);
                return;
            }
            try {
                if (!aHESnapScrollerLayoutWidgetNode.mRecyclerView.isComputingLayout() && !aHESnapScrollerLayoutWidgetNode.mRecyclerView.isAnimating()) {
                    aHESnapScrollerLayoutWidgetNode.mRecyclerView.snapToNextPosition(Boolean.TRUE);
                    aHESnapScrollerLayoutWidgetNode.lambda$startScroll$0();
                    return;
                }
                aHESnapScrollerLayoutWidgetNode.mRecyclerView.post(new androidx.appcompat.widget.l(this, 2));
            } catch (Exception e) {
                l.a(AHESnapScrollerLayoutWidgetNode.TAG, ah1.d.a(e, new StringBuilder("handleMessage error = ")), new Object[0]);
                e.printStackTrace();
            }
        }
    }

    public static class c extends AHEScrollerLayout.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1830634540")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1830634540", new Object[]{this})).intValue();
            }
            ArrayList arrayList = ((AHEScrollerLayout.b) this).c;
            return (arrayList == null || arrayList.size() == 0) ? 0 : Integer.MAX_VALUE;
        }

        public final int getItemViewType(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1721481005")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1721481005", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            ArrayList arrayList = ((AHEScrollerLayout.b) this).c;
            if (arrayList == null || arrayList.size() == 0) {
                return 0;
            }
            ArrayList arrayList2 = ((AHEScrollerLayout.b) this).c;
            return ((AHEWidgetNode) arrayList2.get(i % arrayList2.size())).getAutoId();
        }

        public final AHEWidgetNode p(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2084166329")) {
                return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2084166329", new Object[]{this, Integer.valueOf(i)});
            }
            ArrayList arrayList = ((AHEScrollerLayout.b) this).c;
            if (arrayList == null || arrayList.size() == 0) {
                return null;
            }
            int size = i % ((AHEScrollerLayout.b) this).c.size();
            l.a(AHESnapScrollerLayoutWidgetNode.TAG, androidx.appcompat.view.menu.c.a(size, "getItem = "), new Object[0]);
            return super.p(size);
        }
    }

    public static class d implements com.aliexpress.component.ahe.view.snap.a.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final AHESnapScrollerLayoutWidgetNode a;
        public final int b;
        public AHEWidgetNode c = null;

        public d(AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode, int i) {
            this.a = aHESnapScrollerLayoutWidgetNode;
            this.b = i;
        }

        @Override // com.aliexpress.component.ahe.view.snap.a.c
        public final void a(int i) {
            AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1124492281")) {
                iSurgeon.surgeon$dispatch("1124492281", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            if (i == -1 || (aHESnapScrollerLayoutWidgetNode = this.a) == null || ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes == null || ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.size() == 0) {
                return;
            }
            try {
                int size = i > ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.size() ? i % ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.size() : i;
                l.a(AHESnapScrollerLayoutWidgetNode.TAG, "onSnap postEvent itemCount = " + this.b + " , position = " + i + ", preIndex = " + aHESnapScrollerLayoutWidgetNode.preSubIndex + " , size = " + ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.size(), new Object[0]);
                if (((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes == null || size >= ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.size()) {
                    return;
                }
                AHEWidgetNode aHEWidgetNode = this.c;
                if (aHEWidgetNode != null) {
                    aHEWidgetNode.postEvent(new q(5388973340095122049L));
                }
                AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes.get(size);
                this.c = aHEWidgetNode2;
                aHEWidgetNode2.postEvent(new q(5288671110273408574L));
                aHESnapScrollerLayoutWidgetNode.preSubIndex = i;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @NonNull
    private GravitySnapRecyclerView getGravitySnapRecyclerView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691517765")) {
            return (GravitySnapRecyclerView) iSurgeon.surgeon$dispatch("1691517765", new Object[]{this, context});
        }
        GravitySnapRecyclerView gravitySnapRecyclerView = new GravitySnapRecyclerView(context);
        gravitySnapRecyclerView.getSnapHelper().j();
        if (this.isItemCenter) {
            gravitySnapRecyclerView.getSnapHelper().i(17);
        } else {
            gravitySnapRecyclerView.getSnapHelper().i(8388611);
        }
        closeDefaultAnimator(gravitySnapRecyclerView);
        if (this.isInfinite) {
            c cVar = new c(context, this.snapScrollerLayout);
            this.adapter = cVar;
            gravitySnapRecyclerView.setAdapter(cVar);
        }
        gravitySnapRecyclerView.setNeedFixScrollConflict(getOrientation() != 0 ? 2 : 1);
        handleTouchEvent(gravitySnapRecyclerView);
        this.mRecyclerView = gravitySnapRecyclerView;
        return gravitySnapRecyclerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    public Handler getHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987914755")) {
            return (Handler) iSurgeon.surgeon$dispatch("-987914755", new Object[]{this});
        }
        if (this.handler == null) {
            this.handler = new b(Looper.getMainLooper());
        }
        return this.handler;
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
    @SuppressLint({"ClickableViewAccessibility"})
    private void handleTouchEvent(GravitySnapRecyclerView gravitySnapRecyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915217254")) {
            iSurgeon.surgeon$dispatch("-1915217254", new Object[]{this, gravitySnapRecyclerView});
        } else if (this.autoScroll) {
            gravitySnapRecyclerView.setOnTouchListener(new a());
            if (this.isAnimation) {
                gravitySnapRecyclerView.setSnapListener(new d(this.snapScrollerLayout, this.itemCount));
            }
        }
    }

    private static void sendLoopEvent(AHEWidgetNode aHEWidgetNode, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778983315")) {
            iSurgeon.surgeon$dispatch("-1778983315", new Object[]{aHEWidgetNode, Long.valueOf(j)});
            return;
        }
        if (aHEWidgetNode == null) {
            return;
        }
        List children = aHEWidgetNode.getChildren();
        for (int i = 0; i < children.size(); i++) {
            AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i);
            if (childAt != null) {
                if (childAt.getVisibility() == 0) {
                    childAt.postEvent(new q(-7438709588925531183L));
                } else {
                    childAt.postEvent(new q(6473672261527970920L));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendScrollMsg, reason: merged with bridge method [inline-methods] */
    public void lambda$startScroll$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567957023")) {
            iSurgeon.surgeon$dispatch("-567957023", new Object[]{this});
            return;
        }
        l.a(TAG, "sendScrollMsg isScrollEnd  = " + this.isScrollEnd, new Object[0]);
        if (this.isScrollEnd || !this.autoScroll) {
            getHandler().removeCallbacksAndMessages(null);
            return;
        }
        Message messageObtainMessage = getHandler().obtainMessage(1);
        messageObtainMessage.what = 1;
        getHandler().sendMessageDelayed(messageObtainMessage, this.autoScrollInterval);
    }

    private void startScroll() {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404350974")) {
            iSurgeon.surgeon$dispatch("1404350974", new Object[]{this});
        } else {
            getHandler().postDelayed(new t(this, i), 1000L);
        }
    }

    private void stopLoopEvent() {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346828601")) {
            iSurgeon.surgeon$dispatch("346828601", new Object[]{this});
            return;
        }
        AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode = this.snapScrollerLayout;
        if (aHESnapScrollerLayoutWidgetNode == null || (arrayList = ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode).itemWidgetNodes) == null) {
            return;
        }
        int size = arrayList.size();
        AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode2 = this.snapScrollerLayout;
        int i = aHESnapScrollerLayoutWidgetNode2.preSubIndex;
        if (size > i) {
            sendLoopEvent((AHEWidgetNode) ((AHEScrollLayoutBase) aHESnapScrollerLayoutWidgetNode2).itemWidgetNodes.get(i), 6473672261527970920L);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "785932321") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("785932321", new Object[]{this, obj}) : new AHESnapScrollerLayoutWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910940647")) {
            return ((Integer) iSurgeon.surgeon$dispatch("910940647", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEPAGESCROLLLAYOUT_AUTOSCROLL) {
            return 0;
        }
        if (j == DXAEPAGESCROLLLAYOUT_AUTOSCROLLINTERVAL) {
            return SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        }
        if (j == DXAEPAGESCROLLLAYOUT_ISINFINITE || j == DXAEPAGESCROLLLAYOUT_ISANIMATION || j == DXAEPAGESCROLLLAYOUT_ISITEMCENTER || j == DXAEPAGESCROLLLAYOUT_ITEMPAGEENABLED) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89926509")) {
            iSurgeon.surgeon$dispatch("89926509", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHESnapScrollerLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode = (AHESnapScrollerLayoutWidgetNode) aHEWidgetNode;
        this.itemPageEnabled = aHESnapScrollerLayoutWidgetNode.itemPageEnabled;
        this.autoScrollAfterUserAction = aHESnapScrollerLayoutWidgetNode.autoScrollAfterUserAction;
        this.autoScroll = aHESnapScrollerLayoutWidgetNode.autoScroll;
        this.isAnimation = aHESnapScrollerLayoutWidgetNode.isAnimation;
        this.autoScrollInterval = aHESnapScrollerLayoutWidgetNode.autoScrollInterval;
        this.autoscrollOffset = aHESnapScrollerLayoutWidgetNode.autoscrollOffset;
        this.isInfinite = aHESnapScrollerLayoutWidgetNode.isInfinite;
        this.isItemCenter = aHESnapScrollerLayoutWidgetNode.isItemCenter;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332170963")) {
            return (View) iSurgeon.surgeon$dispatch("-1332170963", new Object[]{this, context});
        }
        this.snapScrollerLayout = getAHERuntimeContext().b0();
        l.a(TAG, "onCreateView snapScrollerLayout = " + this.snapScrollerLayout, new Object[0]);
        return this.itemPageEnabled ? getGravitySnapRecyclerView(context) : super.onCreateView(context);
    }

    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350026385")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1350026385", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar instanceof p) {
            getHandler().removeCallbacksAndMessages(null);
        } else if (cVar instanceof o) {
            if (this.isScrollStart) {
                getHandler().removeCallbacksAndMessages(null);
            } else {
                this.isScrollStart = true;
            }
            if (this.isInfinite && this.autoScroll) {
                this.isScrollEnd = false;
            }
            startScroll();
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onEvent(cVar);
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
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659899283")) {
            iSurgeon.surgeon$dispatch("-659899283", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        this.snapScrollerLayout = (AHESnapScrollerLayoutWidgetNode) getAHERuntimeContext().b0();
        if (view instanceof GravitySnapRecyclerView) {
            GravitySnapRecyclerView gravitySnapRecyclerView = (GravitySnapRecyclerView) view;
            this.mRecyclerView = gravitySnapRecyclerView;
            com.aliexpress.component.ahe.view.snap.a.c cVar = this.snapListener;
            if (cVar != null) {
                gravitySnapRecyclerView.setSnapListener(cVar);
            }
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722882916")) {
            iSurgeon.surgeon$dispatch("-722882916", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_AUTOSCROLL) {
            this.autoScroll = i != 0;
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_AUTOSCROLLINTERVAL) {
            this.autoScrollInterval = i;
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_AUTOSCROLLAFTERUSERACTION) {
            this.autoScrollAfterUserAction = i != 0;
            return;
        }
        if (j == 3148641103652034751L) {
            this.autoscrollOffset = i;
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_ISINFINITE) {
            this.isInfinite = i != 0;
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_ISITEMCENTER) {
            this.isItemCenter = i != 0;
            return;
        }
        if (j == DXAEPAGESCROLLLAYOUT_ITEMPAGEENABLED) {
            this.itemPageEnabled = i != 0;
        } else if (j == DXAEPAGESCROLLLAYOUT_ISANIMATION) {
            this.isAnimation = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void setSnapListener(com.aliexpress.component.ahe.view.snap.a.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315418699")) {
            iSurgeon.surgeon$dispatch("315418699", new Object[]{this, cVar});
        } else {
            this.snapListener = cVar;
        }
    }

    public void stopAutoScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058099199")) {
            iSurgeon.surgeon$dispatch("2058099199", new Object[]{this});
        } else {
            this.isScrollEnd = true;
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    public GravitySnapRecyclerView getNativeView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052686011") ? (GravitySnapRecyclerView) iSurgeon.surgeon$dispatch("2052686011", new Object[]{this}) : this.mRecyclerView;
    }
}
