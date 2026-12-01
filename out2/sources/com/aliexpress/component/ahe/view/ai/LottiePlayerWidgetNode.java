package com.aliexpress.component.ahe.view.ai;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import bc0.k;
import bc0.o;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2;
import com.aliexpress.component.ahe.view.widgets.LottieView;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import dh0.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LottiePlayerWidgetNode extends AHEAEImageViewWidgetNodeV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long LOTTIE_PLAYER_AUTOPLAY = 1174195175787571319L;
    public static final long LOTTIE_PLAYER_DELAY = 17315434034580L;
    public static final long LOTTIE_PLAYER_DISPLAY_MAX_COUNT = -2843069181647340748L;
    public static final long LOTTIE_PLAYER_DOWNGRADE_IMAGE_URL = 7816480969145813474L;
    public static final long LOTTIE_PLAYER_INIT_PLAY_PROGRESS = 3215489305597642159L;
    public static final long LOTTIE_PLAYER_LOOP = 35880685214L;
    public static final long LOTTIE_PLAYER_PATH = 37019259585L;
    public static final long LOTTIE_PLAYER_SPEED = 19481003436246L;
    public static final long LOTTIE_PLAYER_TEXT_DELEGATE_MAP = 2077428607730261261L;
    public static final long LOTTIE_PLAYER_WIDGET_NODE = -3262930498142045718L;
    private boolean autoPlay;
    private long delay;
    private int displayMaxCount;
    private String downgradeImageUrl;
    private boolean loop;
    private String path;
    private JSONObject textDelegateMap;
    private double initPlayProgress = 1.0d;
    private double speed = 1.0d;

    @WidgetNode(id = LottiePlayerWidgetNode.LOTTIE_PLAYER_WIDGET_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1282273596") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1282273596", new Object[]{this, obj}) : new LottiePlayerWidgetNode();
        }
    }

    private boolean downgrade(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-944061260")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-944061260", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        }
        if (!o.d() ? DeviceEvaluateManager.a.d() == 1003 : !(v.a() != 2 && (!z || com.aliexpress.component.monitor.launch.a.a.c()))) {
            if (!TextUtils.isEmpty(this.downgradeImageUrl)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isGif(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197799629")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1197799629", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && str.endsWith(".gif");
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1180890925") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1180890925", new Object[]{this, obj}) : new LottiePlayerWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566492537")) {
            iSurgeon.surgeon$dispatch("1566492537", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof LottiePlayerWidgetNode)) {
            return;
        }
        LottiePlayerWidgetNode lottiePlayerWidgetNode = (LottiePlayerWidgetNode) aHEWidgetNode;
        this.path = lottiePlayerWidgetNode.path;
        this.autoPlay = lottiePlayerWidgetNode.autoPlay;
        this.loop = lottiePlayerWidgetNode.loop;
        this.delay = lottiePlayerWidgetNode.delay;
        this.displayMaxCount = lottiePlayerWidgetNode.displayMaxCount;
        this.initPlayProgress = lottiePlayerWidgetNode.initPlayProgress;
        this.textDelegateMap = lottiePlayerWidgetNode.textDelegateMap;
        this.downgradeImageUrl = lottiePlayerWidgetNode.downgradeImageUrl;
        this.speed = lottiePlayerWidgetNode.speed;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620966201")) {
            return (View) iSurgeon.surgeon$dispatch("620966201", new Object[]{this, context});
        }
        return downgrade(false) ? super.onCreateView(context) : new LottieView(context);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public void onRenderView(Context context, View view) {
        boolean zEquals = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242189343")) {
            iSurgeon.surgeon$dispatch("-242189343", new Object[]{this, context, view});
            return;
        }
        if (getAHERuntimeContext() != null && k.a.b()) {
            zEquals = "homepage".equals(getAHERuntimeContext().m());
        }
        if (getAHERuntimeContext() != null && view != null && isGif(getImageUrl()) && o.d() && !zEquals) {
            view.setTag(2131362102, getImageUrl());
        }
        if (view instanceof LottieView) {
            ((LottieView) view).init(getWidth(), getHeight(), this.path, this.autoPlay, this.initPlayProgress, this.delay, this.loop, this.speed, this.downgradeImageUrl, this.textDelegateMap, this.displayMaxCount, true);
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
        if (InstrumentAPI.support(iSurgeon, "-87534941")) {
            iSurgeon.surgeon$dispatch("-87534941", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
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
        if (InstrumentAPI.support(iSurgeon, "-740145496")) {
            iSurgeon.surgeon$dispatch("-740145496", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == LOTTIE_PLAYER_AUTOPLAY) {
            this.autoPlay = i != 0;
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
        if (InstrumentAPI.support(iSurgeon, "884013140")) {
            iSurgeon.surgeon$dispatch("884013140", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == 17315434034580L) {
            this.delay = j2;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetLongAttribute(j, j2);
        }
    }

    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551642302")) {
            iSurgeon.surgeon$dispatch("-1551642302", new Object[]{this, Long.valueOf(j), jSONObject});
        } else if (j == 2077428607730261261L) {
            this.textDelegateMap = jSONObject;
        } else {
            super.onSetMapAttribute(j, jSONObject);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207404603")) {
            iSurgeon.surgeon$dispatch("-207404603", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == LOTTIE_PLAYER_PATH) {
            this.path = str;
        } else if (j == 7816480969145813474L) {
            this.downgradeImageUrl = str;
        }
        super.onSetStringAttribute(j, str);
    }
}
