package com.aliexpress.component.media.video.controller;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u007f2\u00020\u0001:\u0005MS\u0080\u0001XB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0001\u0010\u001c\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\tH&¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\tH&¢\u0006\u0004\b%\u0010\u001eJ'\u0010)\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH&¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH&¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0004¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020\u000eH\u0004¢\u0006\u0004\b6\u00100J\u000f\u00107\u001a\u00020\u000eH$¢\u0006\u0004\b7\u00100J\u0017\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\tH$¢\u0006\u0004\b9\u0010\u001eJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\tH$¢\u0006\u0004\b:\u0010\u001eJ\u001f\u0010=\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\tH$¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH$¢\u0006\u0004\b?\u00100J\u000f\u0010@\u001a\u00020\u000eH$¢\u0006\u0004\b@\u00100J\u000f\u0010A\u001a\u00020\u000eH$¢\u0006\u0004\bA\u00100J\u0017\u0010D\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020BH&¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bF\u0010EJ\u001f\u0010I\u001a\u00020B2\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020BH\u0016¢\u0006\u0004\bK\u0010LR$\u0010R\u001a\u0004\u0018\u0001018\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00104R\"\u0010W\u001a\u00020B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010L\"\u0004\bV\u0010ER\"\u0010[\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010T\u001a\u0004\bY\u0010L\"\u0004\bZ\u0010ER\"\u0010_\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010T\u001a\u0004\b]\u0010L\"\u0004\b^\u0010ER\"\u0010c\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010T\u001a\u0004\ba\u0010L\"\u0004\bb\u0010ER.\u0010l\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010r\u001a\u0004\u0018\u00010\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\u0010R$\u0010x\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010\u0013R\u0017\u0010~\u001a\u00020y8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}¨\u0006\u0081\u0001"}, d2 = {"Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$d;", "l", "Lkotlin/l;", "setPlayStateChangedListener", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$d;)V", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$c;", "setPlayModeChangedListener", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$c;)V", InitSecurityBridge.BLANK_STRING, "title", "setTitle", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Landroid/widget/ImageView;", "getCoverImageView", "()Landroid/widget/ImageView;", "playState", "onPlayStateChanged", "playMode", "onPlayModeChanged", INoCaptchaComponent.status, "level", "scale", "onBatteryStatus", "(III)V", "Landroid/net/NetworkInfo;", "info", "onNetworkChange", "(Landroid/net/NetworkInfo;)V", "reset", "()V", "Lyc0/d;", "player", "setVideoPlayer", "(Lyc0/d;)V", "startUpdateProgress", "cancelUpdateProgress", "updateProgress", "progress", "showChangeVolume", "showChangeBrightness", "duration", "newPositionProgress", "showChangePosition", "(JI)V", "hideChangeVolume", "hideChangeBrightness", "hideChangePosition", InitSecurityBridge.BLANK_STRING, "mute", "onMute", "(Z)V", "setMute", "message", "extra", "onErrorMessage", "(II)Z", "checkWifiState", "()Z", "a", "Lyc0/d;", "getMVideoPlayer", "()Lyc0/d;", "setMVideoPlayer", "mVideoPlayer", "b", "Z", "getControllVisible", "setControllVisible", "controllVisible", "d", "getExitSpecialScreenMode", "setExitSpecialScreenMode", "exitSpecialScreenMode", "e", "getEnableAEVideoPlayerManager", "setEnableAEVideoPlayerManager", "enableAEVideoPlayerManager", "f", "getModifyActionBarWhenFullScreen", "setModifyActionBarWhenFullScreen", "modifyActionBarWhenFullScreen", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "value", "g", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "getMControllToggleListener", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "setMControllToggleListener", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;)V", "mControllToggleListener", "h", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$d;", "getMPlayStateChangedListener", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$d;", "setMPlayStateChangedListener", "mPlayStateChangedListener", "i", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$c;", "getMPlayModeChangedListener", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$c;", "setMPlayModeChangedListener", "mPlayModeChangedListener", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "getMProgressUpdator", "()Ljava/lang/Runnable;", "mProgressUpdator", "Companion", "c", "component-media_release"}, k = 1, mv = {1, 4, 0})
public abstract class AEBaseVideoControllerView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static boolean k = true;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public yc0.d mVideoPlayer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean controllVisible;
    public final Handler c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean exitSpecialScreenMode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean enableAEVideoPlayerManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean modifyActionBarWhenFullScreen;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public b mControllToggleListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public d mPlayStateChangedListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public c mPlayModeChangedListener;

    @NotNull
    public final e j;

    /* JADX INFO: renamed from: com.aliexpress.component.media.video.controller.AEBaseVideoControllerView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "934936747") ? ((Boolean) iSurgeon.surgeon$dispatch("934936747", new Object[]{this})).booleanValue() : AEBaseVideoControllerView.k;
        }
    }

    public interface b {
        void a(boolean z);
    }

    public interface c {
        void a();
    }

    public interface d {
        void a(int i);
    }

    public static final class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AEBaseVideoControllerView aEBaseVideoControllerView = AEBaseVideoControllerView.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-476604385")) {
                iSurgeon.surgeon$dispatch("-476604385", new Object[]{this});
                return;
            }
            try {
                aEBaseVideoControllerView.updateProgress();
            } finally {
                aEBaseVideoControllerView.c.postDelayed(this, 1000L);
            }
        }
    }

    public static final class f implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final f a = new f();

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044778532")) {
                iSurgeon.surgeon$dispatch("2044778532", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEBaseVideoControllerView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        this.c = new Handler(Looper.getMainLooper());
        this.exitSpecialScreenMode = true;
        this.enableAEVideoPlayerManager = true;
        this.modifyActionBarWhenFullScreen = true;
        this.j = new e();
    }

    public final void cancelUpdateProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576566846")) {
            iSurgeon.surgeon$dispatch("-1576566846", new Object[]{this});
        } else {
            this.c.removeCallbacks(this.j);
        }
    }

    public boolean checkWifiState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764810210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("764810210", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean getControllVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-872708983") ? ((Boolean) iSurgeon.surgeon$dispatch("-872708983", new Object[]{this})).booleanValue() : this.controllVisible;
    }

    @NotNull
    public abstract ImageView getCoverImageView();

    public final boolean getEnableAEVideoPlayerManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-440471090") ? ((Boolean) iSurgeon.surgeon$dispatch("-440471090", new Object[]{this})).booleanValue() : this.enableAEVideoPlayerManager;
    }

    public final boolean getExitSpecialScreenMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1457100642") ? ((Boolean) iSurgeon.surgeon$dispatch("1457100642", new Object[]{this})).booleanValue() : this.exitSpecialScreenMode;
    }

    @Nullable
    public final b getMControllToggleListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-211123078") ? (b) iSurgeon.surgeon$dispatch("-211123078", new Object[]{this}) : this.mControllToggleListener;
    }

    @Nullable
    public final c getMPlayModeChangedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-601565938") ? (c) iSurgeon.surgeon$dispatch("-601565938", new Object[]{this}) : this.mPlayModeChangedListener;
    }

    @Nullable
    public final d getMPlayStateChangedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1953117190") ? (d) iSurgeon.surgeon$dispatch("-1953117190", new Object[]{this}) : this.mPlayStateChangedListener;
    }

    @NotNull
    public final Runnable getMProgressUpdator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491656617") ? (Runnable) iSurgeon.surgeon$dispatch("-1491656617", new Object[]{this}) : this.j;
    }

    @Nullable
    public final yc0.d getMVideoPlayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1295483695") ? (yc0.d) iSurgeon.surgeon$dispatch("-1295483695", new Object[]{this}) : this.mVideoPlayer;
    }

    public final boolean getModifyActionBarWhenFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460585996") ? ((Boolean) iSurgeon.surgeon$dispatch("-1460585996", new Object[]{this})).booleanValue() : this.modifyActionBarWhenFullScreen;
    }

    public abstract void hideChangeBrightness();

    public abstract void hideChangePosition();

    public abstract void hideChangeVolume();

    public abstract void onBatteryStatus(int status, int level, int scale);

    public boolean onErrorMessage(int message, int extra) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210457864")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1210457864", new Object[]{this, Integer.valueOf(message), Integer.valueOf(extra)})).booleanValue();
        }
        if (message == -38 || message == Integer.MIN_VALUE || extra == -38 || extra == Integer.MIN_VALUE) {
            return true;
        }
        if (getWindowToken() != null) {
            int i = message == 200 ? R.string.VideoView_error_text_invalid_progressive_playback : R.string.VideoView_error_text_unknown;
            Context context = getContext();
            if (!(context instanceof AEBasicActivity)) {
                context = null;
            }
            AEBasicActivity aEBasicActivity = (AEBasicActivity) context;
            if (aEBasicActivity != null && aEBasicActivity.isAlive()) {
                try {
                    new AlertDialog.Builder(getContext()).setMessage(i).setPositiveButton(R.string.VideoView_error_button, f.a).setCancelable(false).show();
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    public abstract void onMute(boolean mute);

    public abstract void onNetworkChange(@NotNull NetworkInfo info);

    public abstract void onPlayModeChanged(int playMode);

    public abstract void onPlayStateChanged(int playState);

    public abstract void reset();

    public final void setControllVisible(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28999267")) {
            iSurgeon.surgeon$dispatch("28999267", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.controllVisible = z;
        }
    }

    public abstract void setCoverImage(@DrawableRes int resId);

    public final void setEnableAEVideoPlayerManager(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203975594")) {
            iSurgeon.surgeon$dispatch("-1203975594", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.enableAEVideoPlayerManager = z;
        }
    }

    public final void setExitSpecialScreenMode(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836345942")) {
            iSurgeon.surgeon$dispatch("-836345942", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.exitSpecialScreenMode = z;
        }
    }

    public abstract void setLength(long length);

    public final void setMControllToggleListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99015672")) {
            iSurgeon.surgeon$dispatch("99015672", new Object[]{this, bVar});
            return;
        }
        this.mControllToggleListener = bVar;
        if (bVar != null) {
            bVar.a(this.controllVisible);
        }
    }

    public final void setMPlayModeChangedListener(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2146587758")) {
            iSurgeon.surgeon$dispatch("2146587758", new Object[]{this, cVar});
        } else {
            this.mPlayModeChangedListener = cVar;
        }
    }

    public final void setMPlayStateChangedListener(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335432688")) {
            iSurgeon.surgeon$dispatch("-335432688", new Object[]{this, dVar});
        } else {
            this.mPlayStateChangedListener = dVar;
        }
    }

    public final void setMVideoPlayer(@Nullable yc0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958709017")) {
            iSurgeon.surgeon$dispatch("-958709017", new Object[]{this, dVar});
        } else {
            this.mVideoPlayer = dVar;
        }
    }

    public final void setModifyActionBarWhenFullScreen(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399680680")) {
            iSurgeon.surgeon$dispatch("-399680680", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.modifyActionBarWhenFullScreen = z;
        }
    }

    public final void setMute(boolean mute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476910825")) {
            iSurgeon.surgeon$dispatch("-476910825", new Object[]{this, Boolean.valueOf(mute)});
            return;
        }
        if (mute) {
            yc0.d dVar = this.mVideoPlayer;
            if (dVar != null) {
                dVar.setVideoVolume(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            k = mute;
            return;
        }
        if (mute) {
            return;
        }
        yc0.d dVar2 = this.mVideoPlayer;
        if (dVar2 != null) {
            dVar2.setVideoVolume(1.0f);
        }
        k = mute;
    }

    public final void setPlayModeChangedListener(@Nullable c l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361857667")) {
            iSurgeon.surgeon$dispatch("-361857667", new Object[]{this, l});
        } else {
            this.mPlayModeChangedListener = l;
        }
    }

    public final void setPlayStateChangedListener(@Nullable d l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474833057")) {
            iSurgeon.surgeon$dispatch("-1474833057", new Object[]{this, l});
        } else {
            this.mPlayStateChangedListener = l;
        }
    }

    public abstract void setTitle(@NotNull String title);

    public void setVideoPlayer(@NotNull yc0.d player) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619149942")) {
            iSurgeon.surgeon$dispatch("1619149942", new Object[]{this, player});
        } else {
            i.g(player, "player");
            this.mVideoPlayer = player;
        }
    }

    public abstract void showChangeBrightness(int progress);

    public abstract void showChangePosition(long duration, int newPositionProgress);

    public abstract void showChangeVolume(int progress);

    public final void startUpdateProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171300800")) {
            iSurgeon.surgeon$dispatch("-171300800", new Object[]{this});
        } else {
            cancelUpdateProgress();
            this.c.post(this.j);
        }
    }

    public abstract void updateProgress();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEBaseVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
        this.c = new Handler(Looper.getMainLooper());
        this.exitSpecialScreenMode = true;
        this.enableAEVideoPlayerManager = true;
        this.modifyActionBarWhenFullScreen = true;
        this.j = new e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEBaseVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.g(context, "context");
        this.c = new Handler(Looper.getMainLooper());
        this.exitSpecialScreenMode = true;
        this.enableAEVideoPlayerManager = true;
        this.modifyActionBarWhenFullScreen = true;
        this.j = new e();
    }
}
