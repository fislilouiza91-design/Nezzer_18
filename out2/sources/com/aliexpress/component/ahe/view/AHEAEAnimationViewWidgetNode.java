package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bc0.o;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.widgets.LottieView;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import dh0.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEAnimationViewWidgetNode extends AHEAEImageViewWidgetNodeV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEANIMATIONVIEW_DISPLAYLASTFRAME = -1700248366687846267L;
    public static final long DXAEANIMATIONVIEW_AEANIMATIONVIEW = -1054420767915151152L;
    public static final long DXAEANIMATIONVIEW_AUTOPLAY = 1174195036188518487L;
    public static final long DXAEANIMATIONVIEW_DELAY = 17315434034580L;
    public static final long DXAEANIMATIONVIEW_DISPLAYMAXCOUNT = -2843069181647340748L;
    public static final long DXAEANIMATIONVIEW_DOWNGRADE = -7403897453598995004L;
    public static final long DXAEANIMATIONVIEW_DOWNGRADEIMAGEURL = 7816480969145813474L;
    public static final long DXAEANIMATIONVIEW_INITPLAYPROGRESS = 3215489305597642159L;
    public static final long DXAEANIMATIONVIEW_LOOP = 35880685214L;
    public static final long DXAEANIMATIONVIEW_LOTTIEURL = 2098074961106059981L;
    public static final long DXAEANIMATIONVIEW_SPEED = 19481003436246L;
    public static final long DXAEANIMATIONVIEW_TEXTDELEGATEMAP = 2077428607730261261L;
    private long delay;
    private int displayMaxCount;
    private boolean downgrade;
    private String downgradeImageUrl;
    private boolean loop;
    private String lottieUrl;
    private JSONObject textDelegateMap;
    private boolean autoPlay = true;
    private double initPlayProgress = 1.0d;
    private double speed = 1.0d;
    private boolean displayLastFrame = false;

    @WidgetNode(id = AHEAEAnimationViewWidgetNode.DXAEANIMATIONVIEW_AEANIMATIONVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1177234025") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1177234025", new Object[]{this, obj}) : new AHEAEAnimationViewWidgetNode();
        }
    }

    private boolean downgrade(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683660097")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1683660097", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        }
        if (!o.d() ? DeviceEvaluateManager.a.d() == 1003 || this.downgrade : v.a() == 2 || this.downgrade || (z && !com.aliexpress.component.monitor.launch.a.a.c())) {
            if (!TextUtils.isEmpty(this.downgradeImageUrl)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isGif(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294900384")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-294900384", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && str.endsWith(".gif");
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "144130304") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("144130304", new Object[]{this, obj}) : new AHEAEAnimationViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626602132")) {
            iSurgeon.surgeon$dispatch("-1626602132", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388679540")) {
            iSurgeon.surgeon$dispatch("-1388679540", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEAnimationViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEAnimationViewWidgetNode aHEAEAnimationViewWidgetNode = (AHEAEAnimationViewWidgetNode) aHEWidgetNode;
        this.autoPlay = aHEAEAnimationViewWidgetNode.autoPlay;
        this.displayMaxCount = aHEAEAnimationViewWidgetNode.displayMaxCount;
        this.delay = aHEAEAnimationViewWidgetNode.delay;
        this.downgrade = aHEAEAnimationViewWidgetNode.downgrade;
        this.downgradeImageUrl = aHEAEAnimationViewWidgetNode.downgradeImageUrl;
        this.initPlayProgress = aHEAEAnimationViewWidgetNode.initPlayProgress;
        this.displayLastFrame = aHEAEAnimationViewWidgetNode.displayLastFrame;
        this.loop = aHEAEAnimationViewWidgetNode.loop;
        this.lottieUrl = aHEAEAnimationViewWidgetNode.lottieUrl;
        this.speed = aHEAEAnimationViewWidgetNode.speed;
        this.textDelegateMap = aHEAEAnimationViewWidgetNode.textDelegateMap;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85678540")) {
            return (View) iSurgeon.surgeon$dispatch("85678540", new Object[]{this, context});
        }
        return (TextUtils.isEmpty(this.lottieUrl) || downgrade(false)) ? super.onCreateView(context) : new LottieView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250001741")) {
            iSurgeon.surgeon$dispatch("1250001741", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public void onRenderView(Context context, View view) {
        boolean zEquals = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "343762350")) {
            iSurgeon.surgeon$dispatch("343762350", new Object[]{this, context, view});
            return;
        }
        if (getAHERuntimeContext() != null && bc0.k.a.b()) {
            zEquals = "homepage".equals(getAHERuntimeContext().m());
        }
        if (getAHERuntimeContext() != null && view != null && isGif(getImageUrl()) && o.d() && !zEquals) {
            view.setTag(2131362102, getImageUrl());
        }
        if (view instanceof LottieView) {
            ((LottieView) view).init(getWidth(), getHeight(), this.lottieUrl, this.autoPlay, this.initPlayProgress, this.delay, this.loop, this.speed, this.downgradeImageUrl, this.textDelegateMap, this.displayMaxCount, this.displayLastFrame);
            return;
        }
        if (view != null && com.aliexpress.component.monitor.launch.a.a.c() && view.getTag(2131362102) != null) {
            setImageUrl(view.getTag(2131362102).toString());
            view.setTag(2131362102, null);
        } else if (downgrade(true)) {
            setImageUrl(this.downgradeImageUrl);
        }
        if (zEquals && !TextUtils.isEmpty(this.downgradeImageUrl)) {
            setImageUrl(this.downgradeImageUrl);
        }
        super.onRenderView(context, view);
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936801872")) {
            iSurgeon.surgeon$dispatch("-1936801872", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
            return;
        }
        if (j == 3215489305597642159L) {
            this.initPlayProgress = d;
        } else if (j == 19481003436246L) {
            this.speed = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2
    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114501819")) {
            iSurgeon.surgeon$dispatch("2114501819", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHEAEANIMATIONVIEW_DISPLAYLASTFRAME) {
            this.displayLastFrame = i != 0;
            return;
        }
        if (j == DXAEANIMATIONVIEW_AUTOPLAY) {
            this.autoPlay = i != 0;
            return;
        }
        if (j == DXAEANIMATIONVIEW_DOWNGRADE) {
            this.downgrade = i != 0;
            return;
        }
        if (j == -2843069181647340748L) {
            this.displayMaxCount = i;
        } else if (j == 35880685214L) {
            this.loop = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816233311")) {
            iSurgeon.surgeon$dispatch("-816233311", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == 17315434034580L) {
            this.delay = j2;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetLongAttribute(j, j2);
        }
    }

    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44745899")) {
            iSurgeon.surgeon$dispatch("-44745899", new Object[]{this, Long.valueOf(j), jSONObject});
        } else if (j == 2077428607730261261L) {
            this.textDelegateMap = jSONObject;
        } else {
            super.onSetMapAttribute(j, jSONObject);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135748696")) {
            iSurgeon.surgeon$dispatch("2135748696", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 7816480969145813474L) {
            this.downgradeImageUrl = str;
        } else if (j == DXAEANIMATIONVIEW_LOTTIEURL) {
            this.lottieUrl = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
