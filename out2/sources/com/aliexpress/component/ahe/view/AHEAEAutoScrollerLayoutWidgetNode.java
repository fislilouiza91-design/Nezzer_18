package com.aliexpress.component.ahe.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import p4.o;
import p4.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEAutoScrollerLayoutWidgetNode extends AHEAEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEAUTOSCROLLERLAYOUT_AEAUTOSCROLLERLAYOUT = -3781038920049806345L;
    public static final long DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLDELAYINTERVAL = 7801303531015766675L;
    public static final long DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLENABLE = 3137301305419848863L;
    public static final long DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLINTERVAL = 5501313022839937951L;
    public static final long DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLOFFSET = 3148641103652034751L;
    public static final long DXAEAUTOSCROLLERLAYOUT_NEEDFIXSCROLLCONFLICT = 4261404676164785785L;
    private int autoscrollDelayInterval;
    private int autoscrollInterval;
    private int autoscrollOffset;

    @SuppressLint({"HandlerLeak"})
    private Handler handler;
    private boolean autoscrollEnable = false;
    private boolean needFixScrollConflict = true;
    private AHENativeRecyclerView recyclerView = null;
    private int totalScrollX = com.aliexpress.service.utils.a.i(com.aidc.immortal.a.a);
    private boolean isScrollEnd = false;
    private boolean isScrollStart = false;
    private int SCROLL_MSG = 1;
    private boolean isFromCache = false;

    @WidgetNode(id = AHEAEAutoScrollerLayoutWidgetNode.DXAEAUTOSCROLLERLAYOUT_AEAUTOSCROLLERLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1877210387") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1877210387", new Object[]{this, obj}) : new AHEAEAutoScrollerLayoutWidgetNode();
        }
    }

    public class a implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2081196374")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2081196374", new Object[]{this, view, motionEvent})).booleanValue();
            }
            if (motionEvent.getX() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                AHEAEAutoScrollerLayoutWidgetNode aHEAEAutoScrollerLayoutWidgetNode = AHEAEAutoScrollerLayoutWidgetNode.this;
                aHEAEAutoScrollerLayoutWidgetNode.isScrollEnd = true;
                aHEAEAutoScrollerLayoutWidgetNode.isScrollStart = false;
                aHEAEAutoScrollerLayoutWidgetNode.getHandler().removeCallbacksAndMessages(null);
            }
            return false;
        }
    }

    public class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2026938954")) {
                iSurgeon.surgeon$dispatch("2026938954", new Object[]{this, message});
                return;
            }
            super.handleMessage(message);
            int i = message.what;
            AHEAEAutoScrollerLayoutWidgetNode aHEAEAutoScrollerLayoutWidgetNode = AHEAEAutoScrollerLayoutWidgetNode.this;
            if (i != aHEAEAutoScrollerLayoutWidgetNode.SCROLL_MSG || aHEAEAutoScrollerLayoutWidgetNode.isScrollEnd || aHEAEAutoScrollerLayoutWidgetNode.recyclerView == null) {
                aHEAEAutoScrollerLayoutWidgetNode.isScrollEnd = true;
                aHEAEAutoScrollerLayoutWidgetNode.isScrollStart = false;
                aHEAEAutoScrollerLayoutWidgetNode.handler.removeCallbacksAndMessages(null);
                return;
            }
            try {
                final int i2 = aHEAEAutoScrollerLayoutWidgetNode.autoscrollOffset;
                if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a)) {
                    i2 = -i2;
                }
                AHEAEAutoScrollerLayoutWidgetNode.access$612(aHEAEAutoScrollerLayoutWidgetNode, i2);
                if (aHEAEAutoScrollerLayoutWidgetNode.totalScrollX >= ((AHEScrollLayoutBase) aHEAEAutoScrollerLayoutWidgetNode).contentHorizontalLength + 10) {
                    aHEAEAutoScrollerLayoutWidgetNode.totalScrollX = ((AHEScrollLayoutBase) aHEAEAutoScrollerLayoutWidgetNode).contentHorizontalLength;
                    aHEAEAutoScrollerLayoutWidgetNode.isScrollStart = false;
                    aHEAEAutoScrollerLayoutWidgetNode.isScrollEnd = true;
                }
                if (!aHEAEAutoScrollerLayoutWidgetNode.recyclerView.isComputingLayout() && !aHEAEAutoScrollerLayoutWidgetNode.recyclerView.isAnimating()) {
                    aHEAEAutoScrollerLayoutWidgetNode.recyclerView.smoothScrollBy(i2, 0, new LinearInterpolator());
                    aHEAEAutoScrollerLayoutWidgetNode.lambda$startScroll$0();
                    return;
                }
                aHEAEAutoScrollerLayoutWidgetNode.recyclerView.post(new Runnable() { // from class: com.aliexpress.component.ahe.view.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AHEAEAutoScrollerLayoutWidgetNode aHEAEAutoScrollerLayoutWidgetNode2 = AHEAEAutoScrollerLayoutWidgetNode.this;
                        aHEAEAutoScrollerLayoutWidgetNode2.recyclerView.smoothScrollBy(i2, 0, new LinearInterpolator());
                        aHEAEAutoScrollerLayoutWidgetNode2.lambda$startScroll$0();
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ int access$612(AHEAEAutoScrollerLayoutWidgetNode aHEAEAutoScrollerLayoutWidgetNode, int i) {
        int i2 = aHEAEAutoScrollerLayoutWidgetNode.totalScrollX + i;
        aHEAEAutoScrollerLayoutWidgetNode.totalScrollX = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler getHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279869144")) {
            return (Handler) iSurgeon.surgeon$dispatch("279869144", new Object[]{this});
        }
        if (this.handler == null) {
            this.handler = new b();
        }
        return this.handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendScrollMsg, reason: merged with bridge method [inline-methods] */
    public void lambda$startScroll$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375836348")) {
            iSurgeon.surgeon$dispatch("1375836348", new Object[]{this});
            return;
        }
        if (this.isScrollEnd || !this.autoscrollEnable) {
            getHandler().removeCallbacksAndMessages(null);
            return;
        }
        Message messageObtainMessage = getHandler().obtainMessage(this.SCROLL_MSG);
        messageObtainMessage.what = this.SCROLL_MSG;
        getHandler().sendMessageDelayed(messageObtainMessage, this.autoscrollInterval);
    }

    private void startScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333749145")) {
            iSurgeon.surgeon$dispatch("333749145", new Object[]{this});
        } else {
            getHandler().postDelayed(new com.aliexpress.anc.core.container.f(this, 2), this.autoscrollDelayInterval);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1309383804") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1309383804", new Object[]{this, obj}) : new AHEAEAutoScrollerLayoutWidgetNode();
    }

    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495000262")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1495000262", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004998420")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2004998420", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLENABLE) {
            return 0;
        }
        if (j == DXAEAUTOSCROLLERLAYOUT_NEEDFIXSCROLLCONFLICT) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095576976")) {
            iSurgeon.surgeon$dispatch("-1095576976", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17191688")) {
            iSurgeon.surgeon$dispatch("17191688", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEAutoScrollerLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEAutoScrollerLayoutWidgetNode aHEAEAutoScrollerLayoutWidgetNode = (AHEAEAutoScrollerLayoutWidgetNode) aHEWidgetNode;
        this.autoscrollDelayInterval = aHEAEAutoScrollerLayoutWidgetNode.autoscrollDelayInterval;
        this.autoscrollEnable = aHEAEAutoScrollerLayoutWidgetNode.autoscrollEnable;
        this.autoscrollInterval = aHEAEAutoScrollerLayoutWidgetNode.autoscrollInterval;
        this.autoscrollOffset = aHEAEAutoScrollerLayoutWidgetNode.autoscrollOffset;
        this.needFixScrollConflict = aHEAEAutoScrollerLayoutWidgetNode.needFixScrollConflict;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "379903048") ? (View) iSurgeon.surgeon$dispatch("379903048", new Object[]{this, context}) : super.onCreateView(context);
    }

    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196141686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-196141686", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar instanceof p) {
            getHandler().removeCallbacksAndMessages(null);
        } else if (cVar instanceof o) {
            if (this.isScrollStart) {
                getHandler().removeCallbacksAndMessages(null);
            } else {
                this.isScrollStart = true;
            }
            startScroll();
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onEvent(cVar);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316228165")) {
            iSurgeon.surgeon$dispatch("-1316228165", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode*/.onLayout(z, i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810812873")) {
            iSurgeon.surgeon$dispatch("1810812873", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEScrollLayoutBase*/.onMeasure(i, i2);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEScrollerLayout
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874787506")) {
            iSurgeon.surgeon$dispatch("874787506", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view instanceof AHENativeRecyclerView) {
            AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) view;
            this.recyclerView = aHENativeRecyclerView;
            if (this.needFixScrollConflict) {
                aHENativeRecyclerView.setNeedFixScrollConflict(getOrientation() == 0 ? 1 : 2);
            } else {
                aHENativeRecyclerView.setNeedFixScrollConflict(0);
            }
            if (this.autoscrollEnable) {
                this.recyclerView.setOnTouchListener(new a());
            }
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEScrollerLayout
    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76533047")) {
            iSurgeon.surgeon$dispatch("76533047", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLDELAYINTERVAL) {
            this.autoscrollDelayInterval = i;
            return;
        }
        if (j == DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLENABLE) {
            this.autoscrollEnable = i != 0;
            return;
        }
        if (j == DXAEAUTOSCROLLERLAYOUT_AUTOSCROLLINTERVAL) {
            this.autoscrollInterval = i;
            return;
        }
        if (j == 3148641103652034751L) {
            this.autoscrollOffset = i;
        } else if (j == DXAEAUTOSCROLLERLAYOUT_NEEDFIXSCROLLCONFLICT) {
            this.needFixScrollConflict = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }
}
