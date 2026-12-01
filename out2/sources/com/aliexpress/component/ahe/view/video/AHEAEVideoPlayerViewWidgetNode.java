package com.aliexpress.component.ahe.view.video;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.alibaba.aliexpress.res.widget.view.DowngradeAstudioLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHELoopViewLayoutWidgetNode;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import com.aliexpress.service.utils.l;
import ib0.a;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEVideoPlayerViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEVIDEOPLAYERVIEW_AEVIDEOPLAYERVIEW = -134334233889058922L;
    public static final long DXAEVIDEOPLAYERVIEW_BIZCODE = 4692571841309926215L;
    public static final long DXAEVIDEOPLAYERVIEW_COVERURL = 1756289496339923034L;
    public static final long DXAEVIDEOPLAYERVIEW_PLAYURL = 5213366851683709680L;
    public static final String TAG = "AHEAEVideoPlayerViewWidgetNode";
    private String coverUrl;
    private String lowPlayUrl;
    private int viewScaleType = 2;
    private int playerType = 1;
    private String bizCode = "A_STUDIO_VIDEO";
    private boolean isOnlyPlayOnWifi = true;
    public final boolean isUgcInstalled = UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled();

    @WidgetNode(id = AHEAEVideoPlayerViewWidgetNode.DXAEVIDEOPLAYERVIEW_AEVIDEOPLAYERVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-247689118") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-247689118", new Object[]{this, obj}) : new AHEAEVideoPlayerViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1933571787") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1933571787", new Object[]{this, obj}) : new AHEAEVideoPlayerViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5884863")) {
            iSurgeon.surgeon$dispatch("-5884863", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672106903")) {
            iSurgeon.surgeon$dispatch("1672106903", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEVideoPlayerViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEVideoPlayerViewWidgetNode aHEAEVideoPlayerViewWidgetNode = (AHEAEVideoPlayerViewWidgetNode) aHEWidgetNode;
        this.coverUrl = aHEAEVideoPlayerViewWidgetNode.coverUrl;
        this.lowPlayUrl = aHEAEVideoPlayerViewWidgetNode.lowPlayUrl;
        this.viewScaleType = aHEAEVideoPlayerViewWidgetNode.viewScaleType;
        this.playerType = aHEAEVideoPlayerViewWidgetNode.playerType;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969243735")) {
            return (View) iSurgeon.surgeon$dispatch("969243735", new Object[]{this, context});
        }
        l.a(TAG, "onCreateView: ", new Object[0]);
        return this.isUgcInstalled ? new AHEAstudioVideo(context, this.lowPlayUrl, this.coverUrl, getWidth(), getHeight(), this.viewScaleType, this.playerType) : new DowngradeAstudioLayout(context, this.lowPlayUrl, this.coverUrl, getWidth(), getHeight(), this.viewScaleType, this.playerType);
    }

    public boolean onEvent(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825717913")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1825717913", new Object[]{this, cVar})).booleanValue();
        }
        if (super.onEvent(cVar)) {
            return true;
        }
        l.a(TAG, "onEvent: ", new Object[0]);
        View viewK = getAHERuntimeContext().K();
        if (viewK instanceof AHEAstudioVideo) {
            AHEAstudioVideo aHEAstudioVideo = (AHEAstudioVideo) viewK;
            try {
                NetWorkUtil.ConnectType connectTypeC = NetWorkUtil.c(aHEAstudioVideo.getContext());
                boolean zA = a.c().a("setting_switch_play_video", true);
                if ((connectTypeC == NetWorkUtil.ConnectType.CONNECT_TYPE_WIFI && zA) || !this.isOnlyPlayOnWifi) {
                    long jB = cVar.b();
                    if (jB != 5288671110273408574L && jB != AHELoopViewLayoutWidgetNode.AHELOOPVIEWLAYOUT_ONPAGEAPPEAR) {
                        if (jB == 5388973340095122049L || jB == AHELoopViewLayoutWidgetNode.AHELOOPVIEWLAYOUT_ONPAGEDISAPPEAR) {
                            aHEAstudioVideo.pause();
                            return true;
                        }
                    }
                    aHEAstudioVideo.activeItem();
                    aHEAstudioVideo.onPlayRender();
                    return true;
                }
            } catch (Exception e) {
                l.d(TAG, e, new Object[0]);
            }
        }
        return super.onEvent(cVar);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135490472")) {
            iSurgeon.surgeon$dispatch("-1135490472", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964479619")) {
            iSurgeon.surgeon$dispatch("1964479619", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        l.a(TAG, "onRenderView: ", new Object[0]);
        if (view instanceof AHEAstudioVideo) {
            ((AHEAstudioVideo) view).setAttr(this.lowPlayUrl, this.coverUrl, getWidth(), getHeight(), this.viewScaleType, this.playerType);
        } else if (view instanceof DowngradeAstudioLayout) {
            ((DowngradeAstudioLayout) view).setAttr(this.lowPlayUrl, this.coverUrl, getWidth(), getHeight(), this.viewScaleType, this.playerType);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132876515")) {
            iSurgeon.surgeon$dispatch("132876515", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 4692571841309926215L) {
            this.bizCode = str;
            return;
        }
        if (j == 1756289496339923034L) {
            this.coverUrl = str;
        } else if (j == DXAEVIDEOPLAYERVIEW_PLAYURL) {
            this.lowPlayUrl = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
