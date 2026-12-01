package com.aliexpress.adc.module.embedview.videoview;

import android.content.Context;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.aemediaplayer.AEMediaPlayerTextureView;
import com.aliexpress.component.aemediaplayer.c;
import com.uc.webview.export.extension.EmbedViewConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0003R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010*R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00103\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010*R\u0016\u00104\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0014\u00105\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u0010*R\u0014\u00106\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u0010*R\u0014\u00107\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u0010*R\u0014\u00108\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u0010*R\u0014\u00109\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010*R\u0014\u0010:\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010*R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0016R\"\u0010J\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010H\"\u0004\bL\u0010\u0016R\u0017\u0010N\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q¨\u0006R"}, d2 = {"Lcom/aliexpress/adc/module/embedview/videoview/AEVideoPlayerView;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "initDefaultParams", "(Ljava/util/Map;)V", "pause", "stop", "play", "destroy", "realDestroy", "generateVideoView", InitSecurityBridge.BLANK_STRING, "adcPlayerDegradeToggle", "()Z", InitSecurityBridge.BLANK_STRING, "time", "logPlayTime", "(J)V", InitSecurityBridge.BLANK_STRING, "getViewType", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/view/View;", "generateView", "(Landroid/content/Context;)Landroid/view/View;", "action", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "onDestroy", "onDetachedFromWebView", "Lcom/aliexpress/component/aemediaplayer/AEMediaPlayerTextureView;", "mediaPlayerView", "Lcom/aliexpress/component/aemediaplayer/AEMediaPlayerTextureView;", "METHOD_PAUSE", "Ljava/lang/String;", "METHOD_STOP", "METHOD_PLAY", "METHOD_DESTROY", "playUrl", "isMute", "Z", "repeat", "autoPlay", "coverUrl", "isRecycle", "PARAMS_MUTE", "PARAMS_PLAY_URL", "PARAMS_COVER_URL", "PARAMS_REPEAT", "PARAMS_AUTO_PLAY", "PARAMS_IS_RECYCLE", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "coverImageView", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Landroid/widget/FrameLayout;", "containerLayout", "Landroid/widget/FrameLayout;", "fullContainer", "Landroid/view/View;", "containerContext", "Landroid/content/Context;", "startPlayTime", "J", "getStartPlayTime", "()J", "setStartPlayTime", "endPlayTime", "getEndPlayTime", "setEndPlayTime", "Lcom/aliexpress/component/aemediaplayer/c;", "listener", "Lcom/aliexpress/component/aemediaplayer/c;", "getListener", "()Lcom/aliexpress/component/aemediaplayer/c;", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAEVideoPlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEVideoPlayerView.kt\ncom/aliexpress/adc/module/embedview/videoview/AEVideoPlayerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
public class AEVideoPlayerView extends BaseEmbedView {

    @Nullable
    private Context containerContext;

    @Nullable
    private FrameLayout containerLayout;

    @Nullable
    private RemoteImageView coverImageView;
    private long endPlayTime;

    @Nullable
    private View fullContainer;

    @Nullable
    private AEMediaPlayerTextureView mediaPlayerView;
    private long startPlayTime;

    @NotNull
    private final String METHOD_PAUSE = "pause";

    @NotNull
    private final String METHOD_STOP = "stop";

    @NotNull
    private final String METHOD_PLAY = "play";

    @NotNull
    private final String METHOD_DESTROY = "destroy";

    @NotNull
    private String playUrl = InitSecurityBridge.BLANK_STRING;
    private boolean isMute = true;
    private boolean repeat = true;
    private boolean autoPlay = true;

    @NotNull
    private String coverUrl = InitSecurityBridge.BLANK_STRING;
    private boolean isRecycle = true;

    @NotNull
    private final String PARAMS_MUTE = "mute";

    @NotNull
    private final String PARAMS_PLAY_URL = "playUrl";

    @NotNull
    private final String PARAMS_COVER_URL = "coverUrl";

    @NotNull
    private final String PARAMS_REPEAT = "repeat";

    @NotNull
    private final String PARAMS_AUTO_PLAY = "autoPlay";

    @NotNull
    private final String PARAMS_IS_RECYCLE = "isRecycle";

    @NotNull
    private final c listener = new b();

    public static final class a implements ViewGroup.OnHierarchyChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(@Nullable View view, @Nullable View view2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1876948728")) {
                iSurgeon.surgeon$dispatch("-1876948728", new Object[]{this, view, view2});
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(@Nullable View view, @Nullable View view2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-858192664")) {
                iSurgeon.surgeon$dispatch("-858192664", new Object[]{this, view, view2});
                return;
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            if (aEVideoPlayerView.coverImageView == null) {
                return;
            }
            FrameLayout frameLayout = aEVideoPlayerView.containerLayout;
            Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getChildCount()) : null;
            i.c(numValueOf);
            if (numValueOf.intValue() <= 0) {
                aEVideoPlayerView.realDestroy();
                aEVideoPlayerView.mediaPlayerView = null;
                RemoteImageView remoteImageView = aEVideoPlayerView.coverImageView;
                if (remoteImageView == null) {
                    return;
                }
                remoteImageView.setVisibility(0);
            }
        }
    }

    public static final class b implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final boolean a(long j, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-518064252")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-518064252", new Object[]{this, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            return true;
        }

        public final void onBuffering(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "174064870")) {
                iSurgeon.surgeon$dispatch("174064870", new Object[]{this, Boolean.valueOf(z)});
            }
        }

        public final void onPlayStatusChanged(int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2013834719")) {
                iSurgeon.surgeon$dispatch("-2013834719", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
                return;
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            if ((i2 == -1 || i2 == 4) && aEVideoPlayerView.getStartPlayTime() != 0) {
                aEVideoPlayerView.setEndPlayTime(System.currentTimeMillis());
                aEVideoPlayerView.logPlayTime(aEVideoPlayerView.getEndPlayTime() - aEVideoPlayerView.getStartPlayTime());
            }
            if (i2 == 3) {
                aEVideoPlayerView.setStartPlayTime(System.currentTimeMillis());
            }
        }

        public final void onVideoRender() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1973146687")) {
                iSurgeon.surgeon$dispatch("1973146687", new Object[]{this});
                return;
            }
            RemoteImageView remoteImageView = AEVideoPlayerView.this.coverImageView;
            if (remoteImageView == null) {
                return;
            }
            remoteImageView.setVisibility(8);
        }

        public final void onVideoSizeChanged(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-477573918")) {
                iSurgeon.surgeon$dispatch("-477573918", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            }
        }
    }

    private final boolean adcPlayerDegradeToggle() {
        return tq.a.a.a();
    }

    private final void destroy() {
        RemoteImageView remoteImageView = this.coverImageView;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        realDestroy();
    }

    private final void generateVideoView() {
        Context applicationContext;
        if (adcPlayerDegradeToggle()) {
            return;
        }
        if (this.isRecycle) {
            Context context = this.containerContext;
            AEMediaPlayerTextureView aEMediaPlayerTextureViewB = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : com.aliexpress.adc.module.embedview.videoview.a.a.b(applicationContext);
            ViewParent parent = aEMediaPlayerTextureViewB != null ? aEMediaPlayerTextureViewB.getParent() : null;
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeAllViews();
            }
            if (aEMediaPlayerTextureViewB != null) {
                aEMediaPlayerTextureViewB.registerMediaPlayerInfoListener(this.listener);
            }
            this.mediaPlayerView = aEMediaPlayerTextureViewB;
        } else {
            Context context2 = this.containerContext;
            this.mediaPlayerView = context2 != null ? new AEMediaPlayerTextureView(context2) : null;
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
        if (aEMediaPlayerTextureView != null) {
            aEMediaPlayerTextureView.setMute(this.isMute);
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView2 = this.mediaPlayerView;
        if (aEMediaPlayerTextureView2 != null) {
            aEMediaPlayerTextureView2.setLoop(this.repeat);
        }
        FrameLayout frameLayout = this.containerLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.mediaPlayerView);
        }
    }

    private final void initDefaultParams(Map<Object, Object> params) {
        if (params.get(this.PARAMS_MUTE) == null) {
            params.put(this.PARAMS_MUTE, "true");
        }
        if (params.get(this.PARAMS_REPEAT) == null) {
            params.put(this.PARAMS_REPEAT, "true");
        }
        if (params.get(this.PARAMS_AUTO_PLAY) == null) {
            params.put(this.PARAMS_AUTO_PLAY, "true");
        }
        if (params.get(this.PARAMS_IS_RECYCLE) == null) {
            params.put(this.PARAMS_IS_RECYCLE, "true");
        }
        if (params.get(this.PARAMS_PLAY_URL) == null) {
            params.put(this.PARAMS_PLAY_URL, InitSecurityBridge.BLANK_STRING);
        }
        if (params.get(this.PARAMS_COVER_URL) == null) {
            params.put(this.PARAMS_COVER_URL, InitSecurityBridge.BLANK_STRING);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPlayTime(long time) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("playDuration", String.valueOf(time));
        linkedHashMap.put("playUrl", this.playUrl);
        ke.i.t("adcMediaPlayer", "adcPlayer_play_data", linkedHashMap);
    }

    private final void pause() {
        RemoteImageView remoteImageView = this.coverImageView;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
        if (aEMediaPlayerTextureView != null) {
            aEMediaPlayerTextureView.pause();
        }
    }

    private final void play() {
        if (this.mediaPlayerView == null) {
            generateVideoView();
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
        if (aEMediaPlayerTextureView != null) {
            aEMediaPlayerTextureView.start(this.playUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void realDestroy() {
        if (this.isRecycle) {
            AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
            if (aEMediaPlayerTextureView != null) {
                com.aliexpress.adc.module.embedview.videoview.a.a.a(aEMediaPlayerTextureView);
                return;
            }
            return;
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView2 = this.mediaPlayerView;
        if (aEMediaPlayerTextureView2 != null) {
            aEMediaPlayerTextureView2.destroy();
        }
    }

    private final void stop() {
        RemoteImageView remoteImageView = this.coverImageView;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
        if (aEMediaPlayerTextureView != null) {
            aEMediaPlayerTextureView.stop();
        }
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        try {
            if (i.a(action, this.METHOD_PAUSE)) {
                pause();
            } else if (i.a(action, this.METHOD_DESTROY)) {
                destroy();
            } else if (i.a(action, this.METHOD_STOP)) {
                stop();
            } else if (i.a(action, this.METHOD_PLAY)) {
                play();
            }
            if (callback != null) {
                callback.success();
                return true;
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            if (callback != null) {
                callback.error();
            }
        }
        return true;
    }

    @NotNull
    public View generateView(@NotNull Context context) {
        i.f(context, "context");
        this.containerContext = context;
        try {
            EmbedViewConfig embedViewConfig = ((BaseEmbedView) this).params;
            if (embedViewConfig.mObjectParam == null) {
                embedViewConfig.mObjectParam = new HashMap();
            }
            Map<Object, Object> map = ((BaseEmbedView) this).params.mObjectParam;
            i.e(map, "params.mObjectParam");
            initDefaultParams(map);
            this.isMute = Boolean.parseBoolean(String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_MUTE)));
            this.playUrl = String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_PLAY_URL));
            this.coverUrl = String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_COVER_URL));
            this.repeat = Boolean.parseBoolean(String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_REPEAT)));
            this.autoPlay = Boolean.parseBoolean(String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_AUTO_PLAY)));
            this.isRecycle = Boolean.parseBoolean(String.valueOf(((BaseEmbedView) this).params.mObjectParam.get(this.PARAMS_IS_RECYCLE)));
            l lVar = null;
            View viewInflate = LayoutInflater.from(context).inflate(2131558542, (ViewGroup) null);
            this.fullContainer = viewInflate;
            this.coverImageView = viewInflate != null ? (RemoteImageView) viewInflate.findViewById(2131366159) : null;
            View view = this.fullContainer;
            this.containerLayout = view != null ? (FrameLayout) view.findViewById(2131363487) : null;
            RemoteImageView remoteImageView = this.coverImageView;
            if (remoteImageView != null) {
                remoteImageView.load(this.coverUrl);
            }
            if (this.autoPlay) {
                generateVideoView();
                AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
                if (aEMediaPlayerTextureView != null) {
                    aEMediaPlayerTextureView.start(this.playUrl);
                }
            }
            FrameLayout frameLayout = this.containerLayout;
            if (frameLayout != null) {
                frameLayout.setOnHierarchyChangeListener(new a());
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        View view2 = this.fullContainer;
        return view2 == null ? new View(this.containerContext) : view2;
    }

    public final long getEndPlayTime() {
        return this.endPlayTime;
    }

    @NotNull
    public final c getListener() {
        return this.listener;
    }

    public final long getStartPlayTime() {
        return this.startPlayTime;
    }

    @NotNull
    public String getViewType() {
        return "AEPhaMediaPlayer";
    }

    public void onDestroy() {
        super.onDestroy();
        realDestroy();
    }

    public void onDetachedFromWebView() {
        super.onDetachedFromWebView();
        AEMediaPlayerTextureView aEMediaPlayerTextureView = this.mediaPlayerView;
        if (aEMediaPlayerTextureView != null) {
            aEMediaPlayerTextureView.pause();
        }
    }

    public final void setEndPlayTime(long j) {
        this.endPlayTime = j;
    }

    public final void setStartPlayTime(long j) {
        this.startPlayTime = j;
    }
}
