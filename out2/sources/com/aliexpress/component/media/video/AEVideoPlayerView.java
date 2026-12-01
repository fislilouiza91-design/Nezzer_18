package com.aliexpress.component.media.video;

import ad0.a;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.NetworkInfo;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.manager.AEVideoPlayerManager;
import com.aliexpress.service.utils.l;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ¡\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¢\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\fH\u0017¢\u0006\u0004\b'\u0010\u0018J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010%J\u000f\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010\u001aJ\u000f\u0010/\u001a\u00020+H\u0016¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020+H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020+H\u0016¢\u0006\u0004\b3\u0010-J\u000f\u00104\u001a\u00020+H\u0016¢\u0006\u0004\b4\u0010-J\u000f\u00105\u001a\u00020+H\u0016¢\u0006\u0004\b5\u0010-J\u000f\u00106\u001a\u00020+H\u0016¢\u0006\u0004\b6\u0010-J\u000f\u00107\u001a\u00020+H\u0016¢\u0006\u0004\b7\u0010-J\u000f\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b8\u0010-J\u000f\u00109\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010-J\u000f\u0010:\u001a\u00020+H\u0016¢\u0006\u0004\b:\u0010-J\u000f\u0010;\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010-J\u000f\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b<\u0010-J\u000f\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020+H\u0016¢\u0006\u0004\bC\u0010-J\u000f\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bD\u0010-J\u000f\u0010E\u001a\u00020+H\u0016¢\u0006\u0004\bE\u0010-J\u000f\u0010F\u001a\u00020\fH\u0016¢\u0006\u0004\bF\u0010@J\u000f\u0010G\u001a\u00020\u001bH\u0016¢\u0006\u0004\bG\u0010>J\u000f\u0010H\u001a\u00020\fH\u0016¢\u0006\u0004\bH\u0010@J\u000f\u0010I\u001a\u00020\u001bH\u0016¢\u0006\u0004\bI\u0010>J'\u0010L\u001a\u00020\u00132\u0006\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00132\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010\u001aJ\r\u0010S\u001a\u00020\u0013¢\u0006\u0004\bS\u0010\u001aJ\u0017\u0010V\u001a\u00020\u00132\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010\u001aJ)\u0010]\u001a\u00020\u00132\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\fH\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u00020\u00132\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010a\u001a\u00020+2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\ba\u0010bJ)\u0010c\u001a\u00020\u00132\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\fH\u0016¢\u0006\u0004\bc\u0010^R.\u0010l\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010d8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010t\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR$\u0010|\u001a\u0004\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R)\u0010\u0084\u0001\u001a\u0004\u0018\u00010}8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010 \u0001\u001a\u00020+8\u0006¢\u0006\u000f\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010-¨\u0006£\u0001"}, d2 = {"Lcom/aliexpress/component/media/video/AEVideoPlayerView;", "Landroid/widget/FrameLayout;", "Lyc0/d;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroidx/lifecycle/w;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "headers", "Lkotlin/l;", "setUp", "(Ljava/lang/String;Ljava/util/Map;)V", "type", "setPlayerType", "(I)V", "start", "()V", InitSecurityBridge.BLANK_STRING, "position", "(J)V", "resume", "pause", "seekTo", "forward", InitSecurityBridge.BLANK_STRING, "scale", "setVideoVolume", "(F)V", "volume", "setStreamVolume", "speed", "setSpeed", "enterFullScreen", InitSecurityBridge.BLANK_STRING, "exitFullScreen", "()Z", "enterTinyWindow", "exitTinyWindow", "isContinue", "continueFromLastPosition", "(Z)V", "isIdle", "isDataWarning", "isPreparing", "isPrepared", "isBufferingPlaying", "isBufferingPaused", "isPlaying", "isPaused", "isError", "isCompleted", "getCurrentPosition", "()J", "getVolume", "()I", "getSpeed", "(F)F", "isFullScreen", "isTinyWindow", "isNormal", "getMaxVolume", "getDuration", "getBufferPercentage", "getTcpSpeed", INoCaptchaComponent.status, "level", "onBatteryStatus", "(III)V", "Landroid/net/NetworkInfo;", "activeNetworkInfo", "onNetworkChange", "(Landroid/net/NetworkInfo;)V", "releasePlayer", "destroy", "Landroidx/lifecycle/x;", "owner", "onDestroy", "(Landroidx/lifecycle/x;)V", "release", "Landroid/graphics/SurfaceTexture;", "surface", "width", "height", "onSurfaceTextureSizeChanged", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onSurfaceTextureAvailable", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "value", "p", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "getMController", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "setMController", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;)V", "mController", "Lad0/a;", "q", "Lad0/a;", "getMPositionStore", "()Lad0/a;", "setMPositionStore", "(Lad0/a;)V", "mPositionStore", "Landroid/media/MediaPlayer$OnCompletionListener;", "r", "Landroid/media/MediaPlayer$OnCompletionListener;", "getOnCompletionListener", "()Landroid/media/MediaPlayer$OnCompletionListener;", "setOnCompletionListener", "(Landroid/media/MediaPlayer$OnCompletionListener;)V", "onCompletionListener", "Landroid/media/MediaPlayer$OnPreparedListener;", "s", "Landroid/media/MediaPlayer$OnPreparedListener;", "getOnPreparedListener", "()Landroid/media/MediaPlayer$OnPreparedListener;", "setOnPreparedListener", "(Landroid/media/MediaPlayer$OnPreparedListener;)V", "onPreparedListener", "Landroid/media/MediaPlayer$OnErrorListener;", "t", "Landroid/media/MediaPlayer$OnErrorListener;", "getOnErrorListener", "()Landroid/media/MediaPlayer$OnErrorListener;", "setOnErrorListener", "(Landroid/media/MediaPlayer$OnErrorListener;)V", "onErrorListener", "Landroid/media/MediaPlayer$OnInfoListener;", "u", "Landroid/media/MediaPlayer$OnInfoListener;", "getOnInfoListener", "()Landroid/media/MediaPlayer$OnInfoListener;", "setOnInfoListener", "(Landroid/media/MediaPlayer$OnInfoListener;)V", "onInfoListener", "Lwc0/a;", "v", "Lwc0/a;", "getTrackInfoListener", "()Lwc0/a;", "setTrackInfoListener", "(Lwc0/a;)V", "trackInfoListener", "w", "Z", "getDestroyDoStop", "destroyDoStop", "Companion", "a", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class AEVideoPlayerView extends FrameLayout implements yc0.d, TextureView.SurfaceTextureListener, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_IJK = 111;
    public static final int TYPE_NATIVE = 222;
    public final e A;
    public final b B;
    public final c C;
    public AudioManager a;
    public int b;
    public MediaPlayer c;
    public FrameLayout d;
    public SimpleVideoTextureView e;
    public SurfaceTexture f;
    public Surface g;
    public String h;
    public Map<String, String> i;
    public int j;
    public boolean k;
    public long l;
    public int m;
    public int n;
    public long o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AEBaseVideoControllerView mController;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public a mPositionStore;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public MediaPlayer.OnCompletionListener onCompletionListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public MediaPlayer.OnPreparedListener onPreparedListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public MediaPlayer.OnErrorListener onErrorListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public MediaPlayer.OnInfoListener onInfoListener;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public wc0.a trackInfoListener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final boolean destroyDoStop;
    public final f x;
    public final g y;
    public final d z;

    public static final class b implements MediaPlayer.OnBufferingUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "35485978")) {
                iSurgeon.surgeon$dispatch("35485978", new Object[]{this, mediaPlayer, Integer.valueOf(i)});
            } else {
                AEVideoPlayerView.this.j = i;
            }
        }
    }

    public static final class c implements MediaPlayer.OnCompletionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            a mPositionStore;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1684824291")) {
                iSurgeon.surgeon$dispatch("1684824291", new Object[]{this, mediaPlayer});
                return;
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            String str = aEVideoPlayerView.h;
            if (str != null && (mPositionStore = aEVideoPlayerView.getMPositionStore()) != null) {
                Context context = aEVideoPlayerView.getContext();
                i.b(context, "context");
                mPositionStore.x(context, str);
            }
            aEVideoPlayerView.m = 7;
            AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
            if (mController != null) {
                mController.onPlayStateChanged(aEVideoPlayerView.m);
            }
            MediaPlayer.OnCompletionListener onCompletionListener = aEVideoPlayerView.getOnCompletionListener();
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(mediaPlayer);
            }
            aEVideoPlayerView.o = Math.max(aEVideoPlayerView.o, aEVideoPlayerView.getDuration());
            l.a("AEVideoPlayer", "onCompletion --> STATE_COMPLETED", new Object[0]);
            aEVideoPlayerView.d.setKeepScreenOn(false);
        }
    }

    public static final class d implements MediaPlayer.OnErrorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1018606835")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1018606835", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
            if (mController != null ? mController.onErrorMessage(i, i2) : false) {
                return true;
            }
            aEVideoPlayerView.m = -1;
            AEBaseVideoControllerView mController2 = aEVideoPlayerView.getMController();
            if (mController2 != null) {
                mController2.onPlayStateChanged(aEVideoPlayerView.m);
            }
            MediaPlayer.OnErrorListener onErrorListener = aEVideoPlayerView.getOnErrorListener();
            if (onErrorListener != null) {
                onErrorListener.onError(mediaPlayer, i, i2);
            }
            wc0.b.a.c(aEVideoPlayerView.h, aEVideoPlayerView.getTrackInfoListener(), i, i2);
            l.a("AEVideoPlayer", androidx.emoji2.text.flatbuffer.d.a(i, i2, "onError --> STATE_ERROR -- what: ", ", extra: "), new Object[0]);
            return true;
        }
    }

    public static final class e implements MediaPlayer.OnInfoListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1665673067")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1665673067", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            if (i == 3) {
                aEVideoPlayerView.m = 3;
                AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
                if (mController != null) {
                    mController.onPlayStateChanged(aEVideoPlayerView.m);
                }
                l.a("AEVideoPlayer", "onInfo -> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING", new Object[0]);
            } else if (i == 801) {
                l.a("AEVideoPlayer", "onInfo --> Video cannot seek to, Live show", new Object[0]);
            } else if (i == 701) {
                if (aEVideoPlayerView.m == 4 || aEVideoPlayerView.m == 6) {
                    aEVideoPlayerView.m = 6;
                    l.a("AEVideoPlayer", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED", new Object[0]);
                } else {
                    aEVideoPlayerView.m = 5;
                    l.a("AEVideoPlayer", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING", new Object[0]);
                }
                AEBaseVideoControllerView mController2 = aEVideoPlayerView.getMController();
                if (mController2 != null) {
                    mController2.onPlayStateChanged(aEVideoPlayerView.m);
                }
            } else if (i != 702) {
                l.a("AEVideoPlayer", androidx.emoji2.text.flatbuffer.d.a(i, i2, "onInfo --> what: ", ", extra: "), new Object[0]);
            } else {
                if (aEVideoPlayerView.m == 5) {
                    aEVideoPlayerView.m = 3;
                    AEBaseVideoControllerView mController3 = aEVideoPlayerView.getMController();
                    if (mController3 != null) {
                        mController3.onPlayStateChanged(aEVideoPlayerView.m);
                    }
                    l.a("AEVideoPlayer", "onInfo --> MEDIA_INFO_BUFFERING_END: STATE_PLAYING", new Object[0]);
                }
                if (aEVideoPlayerView.m == 6) {
                    aEVideoPlayerView.m = 4;
                    AEBaseVideoControllerView mController4 = aEVideoPlayerView.getMController();
                    if (mController4 != null) {
                        mController4.onPlayStateChanged(aEVideoPlayerView.m);
                    }
                    l.a("AEVideoPlayer", "onInfo --> MEDIA_INFO_BUFFERING_END: STATE_PAUSED", new Object[0]);
                }
            }
            MediaPlayer.OnInfoListener onInfoListener = aEVideoPlayerView.getOnInfoListener();
            if (onInfoListener != null) {
                onInfoListener.onInfo(mediaPlayer, i, i2);
            }
            return true;
        }
    }

    public static final class f implements MediaPlayer.OnPreparedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            String str;
            long jT;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1071817051")) {
                iSurgeon.surgeon$dispatch("-1071817051", new Object[]{this, mediaPlayer});
                return;
            }
            AEVideoPlayerView aEVideoPlayerView = AEVideoPlayerView.this;
            aEVideoPlayerView.m = 2;
            AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
            if (mController != null) {
                mController.onPlayStateChanged(aEVideoPlayerView.m);
            }
            MediaPlayer.OnPreparedListener onPreparedListener = aEVideoPlayerView.getOnPreparedListener();
            if (onPreparedListener != null) {
                onPreparedListener.onPrepared(mediaPlayer);
            }
            l.a("AEVideoPlayer", "onPrepared -> STATE_PREPARED", new Object[0]);
            aEVideoPlayerView.b = mediaPlayer != null ? mediaPlayer.getDuration() : 0;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            wc0.b.a.b(aEVideoPlayerView.h, aEVideoPlayerView.getTrackInfoListener());
            if (aEVideoPlayerView.k && (str = aEVideoPlayerView.h) != null) {
                a mPositionStore = aEVideoPlayerView.getMPositionStore();
                if (mPositionStore != null) {
                    Context context = aEVideoPlayerView.getContext();
                    i.b(context, "context");
                    jT = mPositionStore.t(context, str);
                } else {
                    jT = 0;
                }
                mediaPlayer.seekTo((int) jT);
            }
            if (aEVideoPlayerView.l != 0) {
                mediaPlayer.seekTo((int) aEVideoPlayerView.l);
            }
        }
    }

    public static final class g implements MediaPlayer.OnVideoSizeChangedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(@NotNull MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-342175237")) {
                iSurgeon.surgeon$dispatch("-342175237", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            i.g(mediaPlayer, "<anonymous parameter 0>");
            SimpleVideoTextureView simpleVideoTextureView = AEVideoPlayerView.this.e;
            if (simpleVideoTextureView != null) {
                simpleVideoTextureView.adaptVideoSize(i, i2);
            }
            l.a("AEVideoPlayer", androidx.emoji2.text.flatbuffer.d.a(i, i2, "onVideoSizeChanged: width: ", ", height: "), new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEVideoPlayerView(@NotNull Context context) {
        Object obj;
        Lifecycle lifecycle;
        super(context);
        i.g(context, "context");
        this.d = new FrameLayout(getContext());
        this.k = true;
        this.n = 10;
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "media_destroy_stop", "true");
            obj = Result.constructor-impl(Boolean.valueOf(config != null ? Boolean.parseBoolean(config) : true));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        this.destroyDoStop = bool != null ? bool.booleanValue() : true;
        this.d.setBackgroundColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        addView(this.d, new FrameLayout.LayoutParams(-1, -1));
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.x = new f();
        this.y = new g();
        this.z = new d();
        this.A = new e();
        this.B = new b();
        this.C = new c();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215943557")) {
            iSurgeon.surgeon$dispatch("1215943557", new Object[]{this});
        } else {
            this.d.removeView(this.e);
            this.d.addView(this.e, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void b() throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977871261")) {
            iSurgeon.surgeon$dispatch("977871261", new Object[]{this});
            return;
        }
        Object systemService = getContext().getSystemService("audio");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        this.a = (AudioManager) systemService;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674649873")) {
            iSurgeon.surgeon$dispatch("1674649873", new Object[]{this});
            return;
        }
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer == null) {
            mediaPlayer = new MediaPlayer();
        }
        this.c = mediaPlayer;
        mediaPlayer.reset();
        MediaPlayer mediaPlayer2 = this.c;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setAudioStreamType(3);
        }
    }

    public void continueFromLastPosition(boolean isContinue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582909792")) {
            iSurgeon.surgeon$dispatch("-582909792", new Object[]{this, Boolean.valueOf(isContinue)});
        } else {
            this.k = isContinue;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521259190")) {
            iSurgeon.surgeon$dispatch("521259190", new Object[]{this});
            return;
        }
        if (this.e == null) {
            Context context = getContext();
            i.b(context, "context");
            SimpleVideoTextureView simpleVideoTextureView = new SimpleVideoTextureView(context);
            this.e = simpleVideoTextureView;
            simpleVideoTextureView.setSurfaceTextureListener(this);
        }
    }

    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139922260")) {
            iSurgeon.surgeon$dispatch("-139922260", new Object[]{this});
            return;
        }
        Context context = getContext();
        if (!(context instanceof x)) {
            context = null;
        }
        x xVar = (x) context;
        if (xVar != null) {
            onDestroy(xVar);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14404405")) {
            iSurgeon.surgeon$dispatch("-14404405", new Object[]{this});
            return;
        }
        this.d.setKeepScreenOn(true);
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(this.x);
            mediaPlayer.setOnVideoSizeChangedListener(this.y);
            mediaPlayer.setOnCompletionListener(this.C);
            mediaPlayer.setOnErrorListener(this.z);
            mediaPlayer.setOnInfoListener(this.A);
            mediaPlayer.setOnBufferingUpdateListener(this.B);
        }
        try {
            MediaPlayer mediaPlayer2 = this.c;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setDataSource(this.h);
            }
            Surface surface = this.g;
            if (surface == null) {
                surface = new Surface(this.f);
            }
            this.g = surface;
            MediaPlayer mediaPlayer3 = this.c;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setSurface(surface);
            }
            MediaPlayer mediaPlayer4 = this.c;
            if (mediaPlayer4 != null) {
                mediaPlayer4.prepareAsync();
            }
            this.m = 1;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.onPlayStateChanged(1);
            }
            l.e("AEVideoPlayer", "Opening Player Data Source", new Object[0]);
        } catch (Exception e2) {
            l.b("AEVideoPlayer", "Unable to open: " + this.h, e2, new Object[0]);
            ToastUtil.b(getContext(), 1, InitSecurityBridge.BLANK_STRING);
            this.m = -1;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.onPlayStateChanged(-1);
            }
        }
    }

    @Override // yc0.d
    public void enterFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177609165")) {
            iSurgeon.surgeon$dispatch("-1177609165", new Object[]{this});
            return;
        }
        if (this.n == 11) {
            return;
        }
        Context context = getContext();
        i.b(context, "context");
        Activity activityG = xc0.a.g(context);
        ViewGroup viewGroup = activityG != null ? (ViewGroup) activityG.findViewById(R.id.content) : null;
        if (viewGroup != null) {
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null && aEBaseVideoControllerView.getModifyActionBarWhenFullScreen()) {
                Context context2 = getContext();
                i.b(context2, "context");
                xc0.a.f(context2);
            }
            Context context3 = getContext();
            i.b(context3, "context");
            xc0.a.a(context3);
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer != null && mediaPlayer.getVideoHeight() < mediaPlayer.getVideoWidth()) {
                Context context4 = getContext();
                i.b(context4, "context");
                Activity activityG2 = xc0.a.g(context4);
                if (activityG2 != null) {
                    activityG2.setRequestedOrientation(0);
                }
            }
            if (this.n == 12) {
                viewGroup.removeView(this.d);
            } else {
                removeView(this.d);
            }
            viewGroup.addView(this.d, new FrameLayout.LayoutParams(-1, -1));
            this.n = 11;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.onPlayModeChanged(11);
            }
            wc0.b.a.e(this.h, this.trackInfoListener, this.n);
            l.a("AEVideoPlayer", "MODE_FULL_SCREEN", new Object[0]);
        }
    }

    public void enterTinyWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440016674")) {
            iSurgeon.surgeon$dispatch("-440016674", new Object[]{this});
            return;
        }
        if (this.n == 12) {
            return;
        }
        Context context = getContext();
        i.b(context, "context");
        Activity activityG = xc0.a.g(context);
        ViewGroup viewGroup = activityG != null ? (ViewGroup) activityG.findViewById(R.id.content) : null;
        if (viewGroup != null) {
            removeView(this.d);
            Context context2 = getContext();
            i.b(context2, "context");
            int iE = (int) (xc0.a.e(context2) * 0.6f);
            Context context3 = getContext();
            i.b(context3, "context");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iE, (int) (((xc0.a.e(context3) * 0.6f) * 9.0f) / 16.0f));
            layoutParams.gravity = 8388661;
            layoutParams.rightMargin = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
            layoutParams.bottomMargin = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
            viewGroup.addView(this.d, layoutParams);
            this.n = 12;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.onPlayModeChanged(12);
            }
            l.a("AEVideoPlayer", "MODE_TINY_WINDOW", new Object[0]);
        }
    }

    @Override // yc0.d
    public boolean exitFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282667857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-282667857", new Object[]{this})).booleanValue();
        }
        if (this.n == 11) {
            Context context = getContext();
            i.b(context, "context");
            Activity activityG = xc0.a.g(context);
            ViewGroup viewGroup = activityG != null ? (ViewGroup) activityG.findViewById(R.id.content) : null;
            if (viewGroup != null) {
                AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
                if (aEBaseVideoControllerView != null && aEBaseVideoControllerView.getModifyActionBarWhenFullScreen()) {
                    Context context2 = getContext();
                    i.b(context2, "context");
                    xc0.a.h(context2);
                }
                Context context3 = getContext();
                i.b(context3, "context");
                xc0.a.b(context3);
                Context context4 = getContext();
                i.b(context4, "context");
                Activity activityG2 = xc0.a.g(context4);
                if (activityG2 != null) {
                    activityG2.setRequestedOrientation(1);
                }
                viewGroup.removeView(this.d);
                addView(this.d, new FrameLayout.LayoutParams(-1, -1));
                this.n = 10;
                AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
                if (aEBaseVideoControllerView2 != null) {
                    aEBaseVideoControllerView2.onPlayModeChanged(10);
                }
                l.a("AEVideoPlayer", "Exit from full screen, current MODE_NORMAL", new Object[0]);
                return true;
            }
        }
        return false;
    }

    @Override // yc0.d
    public boolean exitTinyWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454924634")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("454924634", new Object[]{this})).booleanValue();
        }
        if (this.n == 12) {
            Context context = getContext();
            i.b(context, "context");
            Activity activityG = xc0.a.g(context);
            ViewGroup viewGroup = activityG != null ? (ViewGroup) activityG.findViewById(R.id.content) : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.d);
                addView(this.d, new FrameLayout.LayoutParams(-1, -1));
                this.n = 10;
                AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
                if (aEBaseVideoControllerView != null) {
                    aEBaseVideoControllerView.onPlayModeChanged(10);
                }
                l.a("AEVideoPlayer", "MODE_NORMAL", new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void forward() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992474623")) {
            iSurgeon.surgeon$dispatch("-992474623", new Object[]{this});
        }
    }

    @Override // yc0.d
    public int getBufferPercentage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1225401111") ? ((Integer) iSurgeon.surgeon$dispatch("-1225401111", new Object[]{this})).intValue() : this.j;
    }

    @Override // yc0.d
    public long getCurrentPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126563404")) {
            return ((Long) iSurgeon.surgeon$dispatch("2126563404", new Object[]{this})).longValue();
        }
        MediaPlayer mediaPlayer = this.c;
        this.o = Math.max(this.o, mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0L);
        MediaPlayer mediaPlayer2 = this.c;
        if (mediaPlayer2 != null) {
            return mediaPlayer2.getCurrentPosition();
        }
        return 0L;
    }

    public final boolean getDestroyDoStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1187462793") ? ((Boolean) iSurgeon.surgeon$dispatch("-1187462793", new Object[]{this})).booleanValue() : this.destroyDoStop;
    }

    @Override // yc0.d
    public long getDuration() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497045264") ? ((Long) iSurgeon.surgeon$dispatch("497045264", new Object[]{this})).longValue() : this.b;
    }

    @Nullable
    public final AEBaseVideoControllerView getMController() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1090004622") ? (AEBaseVideoControllerView) iSurgeon.surgeon$dispatch("1090004622", new Object[]{this}) : this.mController;
    }

    @Nullable
    public final a getMPositionStore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1818515251") ? (a) iSurgeon.surgeon$dispatch("1818515251", new Object[]{this}) : this.mPositionStore;
    }

    public int getMaxVolume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908709551")) {
            return ((Integer) iSurgeon.surgeon$dispatch("908709551", new Object[]{this})).intValue();
        }
        AudioManager audioManager = this.a;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    @Nullable
    public final MediaPlayer.OnCompletionListener getOnCompletionListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1598198827") ? (MediaPlayer.OnCompletionListener) iSurgeon.surgeon$dispatch("1598198827", new Object[]{this}) : this.onCompletionListener;
    }

    @Nullable
    public final MediaPlayer.OnErrorListener getOnErrorListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "959465179") ? (MediaPlayer.OnErrorListener) iSurgeon.surgeon$dispatch("959465179", new Object[]{this}) : this.onErrorListener;
    }

    @Nullable
    public final MediaPlayer.OnInfoListener getOnInfoListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1566010987") ? (MediaPlayer.OnInfoListener) iSurgeon.surgeon$dispatch("1566010987", new Object[]{this}) : this.onInfoListener;
    }

    @Nullable
    public final MediaPlayer.OnPreparedListener getOnPreparedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286135477") ? (MediaPlayer.OnPreparedListener) iSurgeon.surgeon$dispatch("-286135477", new Object[]{this}) : this.onPreparedListener;
    }

    public float getSpeed(float speed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607087075")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1607087075", new Object[]{this, Float.valueOf(speed)})).floatValue();
        }
        l.e("AEVideoPlayer", "Only IjkPlayer has speed change", new Object[0]);
        return 1.0f;
    }

    public long getTcpSpeed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930793346")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1930793346", new Object[]{this})).longValue();
        }
        l.e("AEVideoPlayer", "Only IjkPlayer has Tcp Speed", new Object[0]);
        return 1L;
    }

    @Nullable
    public final wc0.a getTrackInfoListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-730731286") ? (wc0.a) iSurgeon.surgeon$dispatch("-730731286", new Object[]{this}) : this.trackInfoListener;
    }

    public int getVolume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091568503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2091568503", new Object[]{this})).intValue();
        }
        AudioManager audioManager = this.a;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // yc0.d
    public boolean isBufferingPaused() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698050820")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1698050820", new Object[]{this})).booleanValue();
        }
        return this.m == 6;
    }

    @Override // yc0.d
    public boolean isBufferingPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942949326")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-942949326", new Object[]{this})).booleanValue();
        }
        return this.m == 5;
    }

    public boolean isCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444498569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("444498569", new Object[]{this})).booleanValue();
        }
        return this.m == 7;
    }

    @Override // yc0.d
    public boolean isDataWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050205662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2050205662", new Object[]{this})).booleanValue();
        }
        return this.m == 8;
    }

    public boolean isError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997161172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-997161172", new Object[]{this})).booleanValue();
        }
        return this.m == -1;
    }

    @Override // yc0.d
    public boolean isFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350913507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("350913507", new Object[]{this})).booleanValue();
        }
        return this.n == 11;
    }

    @Override // yc0.d
    public boolean isIdle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310014730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1310014730", new Object[]{this})).booleanValue();
        }
        return this.m == 0;
    }

    @Override // yc0.d
    public boolean isNormal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938844713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-938844713", new Object[]{this})).booleanValue();
        }
        return this.n == 10;
    }

    @Override // yc0.d
    public boolean isPaused() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345552848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-345552848", new Object[]{this})).booleanValue();
        }
        return this.m == 4;
    }

    @Override // yc0.d
    public boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129846406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("129846406", new Object[]{this})).booleanValue();
        }
        return this.m == 3;
    }

    public boolean isPrepared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284724351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1284724351", new Object[]{this})).booleanValue();
        }
        return this.m == 2;
    }

    public boolean isPreparing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046122960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1046122960", new Object[]{this})).booleanValue();
        }
        return this.m == 1;
    }

    @Override // yc0.d
    public boolean isTinyWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088505998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1088505998", new Object[]{this})).booleanValue();
        }
        return this.n == 12;
    }

    public void onBatteryStatus(int status, int level, int scale) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480477251")) {
            iSurgeon.surgeon$dispatch("-480477251", new Object[]{this, Integer.valueOf(status), Integer.valueOf(level), Integer.valueOf(scale)});
            return;
        }
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.onBatteryStatus(status, level, scale);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(@NotNull x owner) {
        MediaPlayer mediaPlayer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589408066")) {
            iSurgeon.surgeon$dispatch("589408066", new Object[]{this, owner});
            return;
        }
        i.g(owner, "owner");
        wc0.b.a.d(this.h, this.trackInfoListener, this.o, getDuration());
        this.trackInfoListener = null;
        this.onCompletionListener = null;
        this.onPreparedListener = null;
        this.onErrorListener = null;
        this.onInfoListener = null;
        owner.getLifecycle().c(this);
        if (this.destroyDoStop && (mediaPlayer = this.c) != null) {
            mediaPlayer.stop();
        }
        release();
    }

    public void onNetworkChange(@NotNull NetworkInfo activeNetworkInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040792592")) {
            iSurgeon.surgeon$dispatch("-2040792592", new Object[]{this, activeNetworkInfo});
            return;
        }
        i.g(activeNetworkInfo, "activeNetworkInfo");
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.onNetworkChange(activeNetworkInfo);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@Nullable SurfaceTexture surface, int width, int height) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751617381")) {
            iSurgeon.surgeon$dispatch("751617381", new Object[]{this, surface, Integer.valueOf(width), Integer.valueOf(height)});
            return;
        }
        SurfaceTexture surfaceTexture = this.f;
        if (surfaceTexture == null) {
            this.f = surface;
            e();
        } else {
            SimpleVideoTextureView simpleVideoTextureView = this.e;
            if (simpleVideoTextureView != null) {
                simpleVideoTextureView.setSurfaceTexture(surfaceTexture);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@Nullable SurfaceTexture surface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348502937")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1348502937", new Object[]{this, surface})).booleanValue();
        }
        return this.f == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@Nullable SurfaceTexture surface, int width, int height) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017933839")) {
            iSurgeon.surgeon$dispatch("2017933839", new Object[]{this, surface, Integer.valueOf(width), Integer.valueOf(height)});
        } else {
            l.e("AEVideoPlayer", "onSurfaceTextureSizeChanged", new Object[0]);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@Nullable SurfaceTexture surface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724817481")) {
            iSurgeon.surgeon$dispatch("-1724817481", new Object[]{this, surface});
        }
    }

    @Override // yc0.d
    public void pause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003816304")) {
            iSurgeon.surgeon$dispatch("1003816304", new Object[]{this});
            return;
        }
        if (this.m == 3) {
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
            this.m = 4;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.onPlayStateChanged(4);
            }
            l.e("AEVideoPlayer", "STATE_PAUSED", new Object[0]);
        }
        if (this.m == 5) {
            MediaPlayer mediaPlayer2 = this.c;
            if (mediaPlayer2 != null) {
                mediaPlayer2.pause();
            }
            this.m = 6;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.onPlayStateChanged(6);
            }
            l.e("AEVideoPlayer", "STATE_BUFFERING_PAUSED", new Object[0]);
        }
    }

    @Override // yc0.d
    public void release() {
        a aVar;
        String str;
        a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177834879")) {
            iSurgeon.surgeon$dispatch("1177834879", new Object[]{this});
            return;
        }
        if (isPlaying() || isBufferingPlaying() || isBufferingPaused() || isPaused()) {
            String str2 = this.h;
            if (str2 != null && (aVar = this.mPositionStore) != null) {
                Context context = getContext();
                i.b(context, "context");
                aVar.l(context, getCurrentPosition(), str2);
            }
        } else if (isCompleted() && (str = this.h) != null && (aVar2 = this.mPositionStore) != null) {
            Context context2 = getContext();
            i.b(context2, "context");
            aVar2.x(context2, str);
        }
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null && aEBaseVideoControllerView.getExitSpecialScreenMode()) {
            if (isFullScreen()) {
                exitFullScreen();
            }
            if (isTinyWindow()) {
                exitTinyWindow();
            }
            this.n = 10;
        }
        releasePlayer();
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.reset();
        }
        l.a("AEVideoPlayer", "Release Player View: " + this, new Object[0]);
    }

    @Override // yc0.d
    public void releasePlayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203771042")) {
            iSurgeon.surgeon$dispatch("-203771042", new Object[]{this});
            return;
        }
        AudioManager audioManager = this.a;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
        this.a = null;
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.c = null;
        this.d.removeView(this.e);
        Surface surface = this.g;
        if (surface != null) {
            surface.release();
        }
        this.g = null;
        SurfaceTexture surfaceTexture = this.f;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f = null;
        this.m = 0;
    }

    @Override // yc0.d
    public void resume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593646441")) {
            iSurgeon.surgeon$dispatch("-1593646441", new Object[]{this});
            return;
        }
        int i = this.m;
        if (i != -1) {
            if (i == 4) {
                MediaPlayer mediaPlayer = this.c;
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
                this.m = 3;
                AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
                if (aEBaseVideoControllerView != null) {
                    aEBaseVideoControllerView.onPlayStateChanged(3);
                }
                l.e("AEVideoPlayer", "STATE_PLAYING", new Object[0]);
                return;
            }
            if (i == 6) {
                MediaPlayer mediaPlayer2 = this.c;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.start();
                }
                this.m = 5;
                AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
                if (aEBaseVideoControllerView2 != null) {
                    aEBaseVideoControllerView2.onPlayStateChanged(5);
                }
                l.e("AEVideoPlayer", "STATE_BUFFERING_PLAYING", new Object[0]);
                return;
            }
            if (i != 7) {
                l.e("AEVideoPlayer", "Current state is " + this.m, new Object[0]);
                return;
            }
        }
        MediaPlayer mediaPlayer3 = this.c;
        if (mediaPlayer3 != null) {
            mediaPlayer3.reset();
        }
        e();
    }

    @Override // yc0.d
    public void seekTo(long position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976019213")) {
            iSurgeon.surgeon$dispatch("-1976019213", new Object[]{this, Long.valueOf(position)});
            return;
        }
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo((int) position);
        }
    }

    public final void setMController(@Nullable AEBaseVideoControllerView aEBaseVideoControllerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241777200")) {
            iSurgeon.surgeon$dispatch("-241777200", new Object[]{this, aEBaseVideoControllerView});
            return;
        }
        this.d.removeView(this.mController);
        this.mController = aEBaseVideoControllerView;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.reset();
        }
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.setVideoPlayer(this);
        }
        this.d.addView(this.mController, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void setMPositionStore(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598811035")) {
            iSurgeon.surgeon$dispatch("-598811035", new Object[]{this, aVar});
        } else {
            this.mPositionStore = aVar;
        }
    }

    public final void setOnCompletionListener(@Nullable MediaPlayer.OnCompletionListener onCompletionListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066684395")) {
            iSurgeon.surgeon$dispatch("2066684395", new Object[]{this, onCompletionListener});
        } else {
            this.onCompletionListener = onCompletionListener;
        }
    }

    public final void setOnErrorListener(@Nullable MediaPlayer.OnErrorListener onErrorListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56790021")) {
            iSurgeon.surgeon$dispatch("56790021", new Object[]{this, onErrorListener});
        } else {
            this.onErrorListener = onErrorListener;
        }
    }

    public final void setOnInfoListener(@Nullable MediaPlayer.OnInfoListener onInfoListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879950201")) {
            iSurgeon.surgeon$dispatch("-879950201", new Object[]{this, onInfoListener});
        } else {
            this.onInfoListener = onInfoListener;
        }
    }

    public final void setOnPreparedListener(@Nullable MediaPlayer.OnPreparedListener onPreparedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213514345")) {
            iSurgeon.surgeon$dispatch("1213514345", new Object[]{this, onPreparedListener});
        } else {
            this.onPreparedListener = onPreparedListener;
        }
    }

    public final void setPlayerType(int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971954470")) {
            iSurgeon.surgeon$dispatch("-971954470", new Object[]{this, Integer.valueOf(type)});
        }
    }

    public void setSpeed(float speed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58094431")) {
            iSurgeon.surgeon$dispatch("-58094431", new Object[]{this, Float.valueOf(speed)});
        } else {
            l.c("AEVideoPlayer", "Only IjkPlayer Support Speed Change", new Object[0]);
        }
    }

    @Deprecated(message = "Use setVideoVolume() instead")
    public void setStreamVolume(int volume) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1807649767")) {
            iSurgeon.surgeon$dispatch("-1807649767", new Object[]{this, Integer.valueOf(volume)});
            return;
        }
        AudioManager audioManager = this.a;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, volume, 0);
        }
    }

    public final void setTrackInfoListener(@Nullable wc0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718881652")) {
            iSurgeon.surgeon$dispatch("1718881652", new Object[]{this, aVar});
        } else {
            this.trackInfoListener = aVar;
        }
    }

    @Override // yc0.d
    public void setUp(@NotNull String url, @Nullable Map<String, String> headers) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437053902")) {
            iSurgeon.surgeon$dispatch("-437053902", new Object[]{this, url, headers});
            return;
        }
        i.g(url, DialogData.ActionBtn.ACTION_URL);
        this.h = url;
        this.i = headers;
    }

    @Override // yc0.d
    public void setVideoVolume(float scale) {
        float f2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845739407")) {
            iSurgeon.surgeon$dispatch("845739407", new Object[]{this, Float.valueOf(scale)});
            return;
        }
        float f3 = 0;
        if (scale < f3) {
            f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        } else {
            f2 = scale > ((float) 1) ? 1.0f : scale;
        }
        if (scale > f3) {
            AudioManager audioManager = this.a;
            if (audioManager != null) {
                audioManager.requestAudioFocus(null, 3, 1);
            }
        } else {
            AudioManager audioManager2 = this.a;
            if (audioManager2 != null) {
                audioManager2.abandonAudioFocus(null);
            }
        }
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f2, f2);
        }
        if (scale <= f3) {
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.onMute(true);
                return;
            }
            return;
        }
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.onMute(false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // yc0.d
    public void start() throws TypeCastException {
        AEBaseVideoControllerView aEBaseVideoControllerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046921092")) {
            iSurgeon.surgeon$dispatch("1046921092", new Object[]{this});
            return;
        }
        if (com.aliexpress.service.utils.a.s(getContext()) || !((aEBaseVideoControllerView = this.mController) == null || aEBaseVideoControllerView.checkWifiState())) {
            int i = this.m;
            if (i != 0 && i != 8) {
                l.c("AEVideoPlayer", "VideoPlayer can start only under STATE_IDLE/DATA_WARNING", new Object[0]);
                return;
            }
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null && aEBaseVideoControllerView2.getEnableAEVideoPlayerManager()) {
                AEVideoPlayerManager.e.d(this);
            }
            b();
            c();
            d();
            a();
            return;
        }
        int i2 = this.m;
        if (i2 == 0) {
            this.m = 8;
            AEBaseVideoControllerView aEBaseVideoControllerView3 = this.mController;
            if (aEBaseVideoControllerView3 != null) {
                aEBaseVideoControllerView3.onPlayStateChanged(8);
            }
            l.e("AEVideoPlayer", "STATE_DATA_WARNING", new Object[0]);
            return;
        }
        if (i2 != 8) {
            l.c("AEVideoPlayer", "VideoPlayer can start only under IDEL/DATA_WARNING", new Object[0]);
            return;
        }
        AEBaseVideoControllerView aEBaseVideoControllerView4 = this.mController;
        if (aEBaseVideoControllerView4 != null && aEBaseVideoControllerView4.getEnableAEVideoPlayerManager()) {
            AEVideoPlayerManager.e.d(this);
        }
        b();
        c();
        d();
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEVideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Object obj;
        Lifecycle lifecycle;
        super(context, attributeSet);
        i.g(context, "context");
        this.d = new FrameLayout(getContext());
        this.k = true;
        this.n = 10;
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "media_destroy_stop", "true");
            obj = Result.constructor-impl(Boolean.valueOf(config != null ? Boolean.parseBoolean(config) : true));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        this.destroyDoStop = bool != null ? bool.booleanValue() : true;
        this.d.setBackgroundColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        addView(this.d, new FrameLayout.LayoutParams(-1, -1));
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.x = new f();
        this.y = new g();
        this.z = new d();
        this.A = new e();
        this.B = new b();
        this.C = new c();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // yc0.d
    public void start(long position) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905154112")) {
            iSurgeon.surgeon$dispatch("-1905154112", new Object[]{this, Long.valueOf(position)});
        } else {
            this.l = position;
            start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEVideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Object obj;
        Lifecycle lifecycle;
        super(context, attributeSet, i);
        i.g(context, "context");
        this.d = new FrameLayout(getContext());
        this.k = true;
        this.n = 10;
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "media_destroy_stop", "true");
            obj = Result.constructor-impl(Boolean.valueOf(config != null ? Boolean.parseBoolean(config) : true));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        this.destroyDoStop = bool != null ? bool.booleanValue() : true;
        this.d.setBackgroundColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        addView(this.d, new FrameLayout.LayoutParams(-1, -1));
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        this.x = new f();
        this.y = new g();
        this.z = new d();
        this.A = new e();
        this.B = new b();
        this.C = new c();
    }
}
