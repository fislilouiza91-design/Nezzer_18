package com.aliexpress.android.aesearch.common.ahe.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import com.aliexpress.android.aesearch.common.ahe.widget.AHEAEPlayerLayoutWidgetNodeV2;
import com.aliexpress.android.aesearch.common.ahe.widget.player.d;
import kv1.a;
import ky.b;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEPlayerLayoutWidgetNodeV2 extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEPLAYERLAYOUT_COVERURL = 1756289496339923034L;
    public static final long AHEAEPLAYERLAYOUT_DURATION = 2057626925900400238L;
    public static final long AHEAEPLAYERLAYOUT_IMGHEIGHT = 8855735055490067615L;
    public static final long AHEAEPLAYERLAYOUT_IMGWIDTH = 3520812446528883525L;
    public static final long AHEAEPLAYERLAYOUT_LOWPLAYURL = 1428398811778811941L;
    public static final long AHEAEPLAYERLAYOUT_PLAYERTYPE = -6213101223246743495L;
    public static final long AHEAEPLAYERLAYOUT_SHOWPROGRESS = -7928569865764566238L;
    public static final long AHEAEPLAYERLAYOUT_SHOWTIME = 6459922364960502360L;
    public static final long AHEAEPLAYERLAYOUT_SOUNDENABLED = 7877542278989402080L;
    public static final long AHEAEPLAYERLAYOUT_VIDEORATIO = 6628394026791687968L;
    public static final long AHEAEPLAYERLAYOUT_VIEWSCALETYPE = 3097455738585725778L;
    public static final long AHE_WIDGET_AEPLAYERLAYOUT = -2408717702002763649L;
    private String coverUrl;
    private int duration;
    private String lowPlayUrl;
    private String showProgress;
    private String showTime;
    private String videoRatio;
    private int imgWidth = 1;
    private int imgHeight = 1;
    private int viewScaleType = 0;
    private int[] ratioArray = {1, 1};
    private int playerType = 0;
    private boolean soundEnabled = false;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-877254219") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-877254219", new Object[]{this, obj}) : new AHEAEPlayerLayoutWidgetNodeV2();
        }
    }

    private boolean applyRatio(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756843609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-756843609", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        int[] iArr = this.ratioArray;
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    private boolean formatRatio(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136130404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2136130404", new Object[]{this, str})).booleanValue();
        }
        try {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 2) {
                return applyRatio(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onCreateView$2() {
        return "onCreateView coverUrl=" + this.coverUrl + ", lowPlayUrl=" + this.lowPlayUrl + ", playerType=" + this.playerType + ", soundEnabled=" + this.soundEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$onEvent$0(c cVar) {
        StringBuilder sb = new StringBuilder("onEvent eventId=");
        sb.append(cVar.b());
        sb.append(", isTap=");
        sb.append(cVar.b() == 18903999933159L);
        sb.append(", prepareBind=");
        sb.append(cVar.c());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$onEvent$1(AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        return "onEvent tap, isPlaying=" + aEUGCPlayerLayoutViewV2.isPlaying();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onRenderView$3(View view) {
        return "onRenderView lowPlayUrl=" + this.lowPlayUrl + ", isPlayerView=" + (view instanceof AEUGCPlayerLayoutViewV2);
    }

    private int parseDimension(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053770890")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1053770890", new Object[]{this, str})).intValue();
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private d resolvePlaybackHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597058448")) {
            return (d) iSurgeon.surgeon$dispatch("-1597058448", new Object[]{this});
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return null;
        }
        r0 r0VarA0 = aHERuntimeContext.a0();
        if (r0VarA0 instanceof e) {
            return ((e) r0VarA0).v();
        }
        return null;
    }

    private void updateRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610484712")) {
            iSurgeon.surgeon$dispatch("610484712", new Object[]{this});
        } else {
            if (formatRatio(this.videoRatio)) {
                return;
            }
            applyRatio(this.imgWidth, this.imgHeight);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-52063458") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-52063458", new Object[]{this, obj}) : new AHEAEPlayerLayoutWidgetNodeV2();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-180619126")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-180619126", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == AHEAEPLAYERLAYOUT_PLAYERTYPE || j == AHEAEPLAYERLAYOUT_SOUNDENABLED) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170361970")) {
            iSurgeon.surgeon$dispatch("-170361970", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002670294")) {
            iSurgeon.surgeon$dispatch("-2002670294", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEPlayerLayoutWidgetNodeV2)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEPlayerLayoutWidgetNodeV2 aHEAEPlayerLayoutWidgetNodeV2 = (AHEAEPlayerLayoutWidgetNodeV2) aHEWidgetNode;
        this.coverUrl = aHEAEPlayerLayoutWidgetNodeV2.coverUrl;
        this.duration = aHEAEPlayerLayoutWidgetNodeV2.duration;
        this.lowPlayUrl = aHEAEPlayerLayoutWidgetNodeV2.lowPlayUrl;
        this.videoRatio = aHEAEPlayerLayoutWidgetNodeV2.videoRatio;
        this.imgWidth = aHEAEPlayerLayoutWidgetNodeV2.imgWidth;
        this.imgHeight = aHEAEPlayerLayoutWidgetNodeV2.imgHeight;
        updateRatio();
        this.showProgress = aHEAEPlayerLayoutWidgetNodeV2.showProgress;
        this.showTime = aHEAEPlayerLayoutWidgetNodeV2.showTime;
        this.viewScaleType = aHEAEPlayerLayoutWidgetNodeV2.viewScaleType;
        this.playerType = aHEAEPlayerLayoutWidgetNodeV2.playerType;
        this.soundEnabled = aHEAEPlayerLayoutWidgetNodeV2.soundEnabled;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102485354")) {
            return (View) iSurgeon.surgeon$dispatch("1102485354", new Object[]{this, context});
        }
        b.c(new a() { // from class: lx.d
            public final Object invoke() {
                return this.a.lambda$onCreateView$2();
            }
        });
        String str = this.coverUrl;
        int i = this.duration;
        String str2 = this.lowPlayUrl;
        int[] iArr = this.ratioArray;
        return new AEUGCPlayerLayoutViewV2(context, str, i, str2, iArr[0], iArr[1], this.showProgress, this.showTime, this.viewScaleType, this.playerType, this.soundEnabled);
    }

    public boolean onEvent(final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747411116")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("747411116", new Object[]{this, cVar})).booleanValue();
        }
        b.c(new a() { // from class: lx.b
            public final Object invoke() {
                return AHEAEPlayerLayoutWidgetNodeV2.lambda$onEvent$0(cVar);
            }
        });
        if (cVar.b() == 18903999933159L && !cVar.c() && getAHERuntimeContext() != null) {
            View viewK = getAHERuntimeContext().K();
            if (viewK instanceof AEUGCPlayerLayoutViewV2) {
                if (viewK.getVisibility() != 8) {
                    final AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) viewK;
                    b.c(new a() { // from class: lx.c
                        public final Object invoke() {
                            return AHEAEPlayerLayoutWidgetNodeV2.lambda$onEvent$1(aEUGCPlayerLayoutViewV2);
                        }
                    });
                    d dVarResolvePlaybackHost = resolvePlaybackHost();
                    aEUGCPlayerLayoutViewV2.setPlaybackHost(dVarResolvePlaybackHost);
                    if (dVarResolvePlaybackHost != null) {
                        dVarResolvePlaybackHost.a(aEUGCPlayerLayoutViewV2, true ^ aEUGCPlayerLayoutViewV2.isPlaying());
                    }
                }
                return false;
            }
        }
        return super.onEvent(cVar);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1646012067")) {
            iSurgeon.surgeon$dispatch("-1646012067", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super.onLayout(z, i, i2, i3, i4);
        }
    }

    public void onRenderView(Context context, final View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800002512")) {
            iSurgeon.surgeon$dispatch("1800002512", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        b.c(new a() { // from class: lx.e
            public final Object invoke() {
                return this.a.lambda$onRenderView$3(view);
            }
        });
        if (!(view instanceof AEUGCPlayerLayoutViewV2) || view.getVisibility() == 8) {
            return;
        }
        AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) view;
        String str = this.coverUrl;
        int i = this.duration;
        String str2 = this.lowPlayUrl;
        int[] iArr = this.ratioArray;
        aEUGCPlayerLayoutViewV2.setAttr(str, i, str2, iArr[0], iArr[1], this.showProgress, this.showTime, this.viewScaleType, this.playerType, this.soundEnabled);
        aEUGCPlayerLayoutViewV2.setPlaybackHost(resolvePlaybackHost());
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141621927")) {
            iSurgeon.surgeon$dispatch("-2141621927", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_DURATION) {
            this.duration = i;
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_VIEWSCALETYPE) {
            this.viewScaleType = i;
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_PLAYERTYPE) {
            this.playerType = i;
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_IMGWIDTH) {
            this.imgWidth = i;
            updateRatio();
        } else if (j == AHEAEPLAYERLAYOUT_IMGHEIGHT) {
            this.imgHeight = i;
            updateRatio();
        } else if (j == AHEAEPLAYERLAYOUT_SOUNDENABLED) {
            this.soundEnabled = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935463946")) {
            iSurgeon.surgeon$dispatch("-1935463946", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 1756289496339923034L) {
            this.coverUrl = str;
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_LOWPLAYURL) {
            this.lowPlayUrl = str;
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_VIDEORATIO) {
            this.videoRatio = str;
            updateRatio();
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_IMGWIDTH) {
            this.imgWidth = parseDimension(str);
            updateRatio();
            return;
        }
        if (j == AHEAEPLAYERLAYOUT_IMGHEIGHT) {
            this.imgHeight = parseDimension(str);
            updateRatio();
        } else {
            if (j == AHEAEPLAYERLAYOUT_SHOWPROGRESS) {
                this.showProgress = str;
                return;
            }
            if (j == AHEAEPLAYERLAYOUT_SHOWTIME) {
                this.showTime = str;
            } else if (j == AHEAEPLAYERLAYOUT_SOUNDENABLED) {
                this.soundEnabled = "true".equals(str);
            } else {
                super.onSetStringAttribute(j, str);
            }
        }
    }
}
