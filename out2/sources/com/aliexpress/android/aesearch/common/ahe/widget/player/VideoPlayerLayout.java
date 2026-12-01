package com.aliexpress.android.aesearch.common.ahe.widget.player;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.ExtendedRemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.aemediaplayer.AEMediaPlayerView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001HB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u000fJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0013J\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0007¢\u0006\u0004\b(\u0010\u000fJ+\u0010,\u001a\u00020\r2\b\b\u0002\u0010)\u001a\u00020\n2\b\b\u0002\u0010*\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020\n¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010/\u001a\u00020\u0010H\u0007¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u00102\u001a\u00020\n¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\r¢\u0006\u0004\b5\u0010\u000fJ\r\u00106\u001a\u00020\r¢\u0006\u0004\b6\u0010\u000fJ\r\u00107\u001a\u00020\r¢\u0006\u0004\b7\u0010\u000fJ\r\u00108\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u0010¢\u0006\u0004\b;\u00109J\r\u0010<\u001a\u00020\u0010¢\u0006\u0004\b<\u00109J\u001f\u0010?\u001a\u00020\r2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\nH\u0014¢\u0006\u0004\b?\u0010@R$\u0010F\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\u001b¨\u0006I"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/widget/player/VideoPlayerLayout;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/w;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onFinishInflate", "()V", InitSecurityBridge.BLANK_STRING, "isCacheEnable", "setNeedCache", "(Z)V", "isLive", InitSecurityBridge.BLANK_STRING, "liveId", "setVideoType", "(ZLjava/lang/String;)V", PhotoPickerActivity.BIZ_CODE, "setBizCode", "(Ljava/lang/String;)V", "showCover", "loop", "setLoop", "progress", "seek", "(I)V", "mute", "setMute", "Lcom/aliexpress/android/aesearch/common/ahe/widget/player/a;", "listener", "setPlayerListener", "(Lcom/aliexpress/android/aesearch/common/ahe/widget/player/a;)V", "destory", "coverWidth", "coverHeight", "scaleMode", "setRadio", "(III)V", DialogData.ActionBtn.ACTION_URL, "enableShow", "loadCover", "(Ljava/lang/String;Z)V", "seekPos", "start", "(Ljava/lang/String;I)V", "resume", "pause", "stop", "isPlayback", "()Z", "isPlaying", "isPause", "isIdle", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "g", "Ljava/lang/String;", "getUrlNow", "()Ljava/lang/String;", "setUrlNow", "urlNow", "Companion", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VideoPlayerLayout extends FrameLayout implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final int SCALE_MODE_CROP = 2;
    public static final int SCALE_MODE_DEFAULT = 0;
    public static final int SCALE_MODE_FIT = 1;

    @Nullable
    public ExtendedRemoteImageView a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String urlNow;

    @Nullable
    public AEMediaPlayerView h;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.common.ahe.widget.player.VideoPlayerLayout$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Pair<Integer, Integer> a(int i, int i2, int i3, int i4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2042739069")) {
                return (Pair) iSurgeon.surgeon$dispatch("2042739069", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            }
            if (i <= 0 || i3 <= 0 || i4 <= 0) {
                return new Pair<>(0, 0);
            }
            long j = i4;
            long j2 = i3;
            int i5 = (int) ((((long) i) * j) / j2);
            return (i2 <= 0 || i5 <= i2) ? new Pair<>(Integer.valueOf(i), Integer.valueOf(i5)) : new Pair<>(Integer.valueOf((int) ((((long) i2) * j2) / j)), Integer.valueOf(i2));
        }
    }

    public static final class b implements com.aliexpress.component.aemediaplayer.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final boolean a(long j, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1445026331")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1445026331", new Object[]{this, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            VideoPlayerLayout videoPlayerLayout = VideoPlayerLayout.this;
            if (videoPlayerLayout.a()) {
                return false;
            }
            VideoPlayerLayout.access$getPlayerListener$p(videoPlayerLayout);
            return false;
        }

        public final void onBuffering(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-109097425")) {
                iSurgeon.surgeon$dispatch("-109097425", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            VideoPlayerLayout videoPlayerLayout = VideoPlayerLayout.this;
            if (videoPlayerLayout.a()) {
                return;
            }
            VideoPlayerLayout.access$getPlayerListener$p(videoPlayerLayout);
        }

        public final void onPlayStatusChanged(int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "143021098")) {
                iSurgeon.surgeon$dispatch("143021098", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
                return;
            }
            VideoPlayerLayout videoPlayerLayout = VideoPlayerLayout.this;
            if (videoPlayerLayout.a()) {
                return;
            }
            VideoPlayerLayout.access$getPlayerListener$p(videoPlayerLayout);
        }

        public final void onVideoRender() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1785050134")) {
                iSurgeon.surgeon$dispatch("1785050134", new Object[]{this});
                return;
            }
            VideoPlayerLayout videoPlayerLayout = VideoPlayerLayout.this;
            if (videoPlayerLayout.a()) {
                return;
            }
            ExtendedRemoteImageView extendedRemoteImageView = videoPlayerLayout.a;
            if (extendedRemoteImageView != null) {
                extendedRemoteImageView.setVisibility(8);
            }
            VideoPlayerLayout.access$getPlayerListener$p(videoPlayerLayout);
        }

        public final void onVideoSizeChanged(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "248692011")) {
                iSurgeon.surgeon$dispatch("248692011", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            VideoPlayerLayout videoPlayerLayout = VideoPlayerLayout.this;
            if (videoPlayerLayout.e == i && videoPlayerLayout.f == i2) {
                return;
            }
            videoPlayerLayout.e = i;
            videoPlayerLayout.f = i2;
            videoPlayerLayout.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerLayout(@NotNull Context context) {
        Lifecycle lifecycle;
        super(context);
        i.f(context, "ctx");
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity == null || (lifecycle = fragmentActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    public static final /* synthetic */ a access$getPlayerListener$p(VideoPlayerLayout videoPlayerLayout) {
        videoPlayerLayout.getClass();
        return null;
    }

    public static /* synthetic */ void loadCover$default(VideoPlayerLayout videoPlayerLayout, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        videoPlayerLayout.loadCover(str, z);
    }

    public static /* synthetic */ void setRadio$default(VideoPlayerLayout videoPlayerLayout, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 1;
        }
        if ((i4 & 2) != 0) {
            i2 = 1;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        videoPlayerLayout.setRadio(i, i2, i3);
    }

    public static /* synthetic */ void setVideoType$default(VideoPlayerLayout videoPlayerLayout, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        videoPlayerLayout.setVideoType(z, str);
    }

    public static /* synthetic */ void start$default(VideoPlayerLayout videoPlayerLayout, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        videoPlayerLayout.start(str, i);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362277197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1362277197", new Object[]{this})).booleanValue();
        }
        return getVisibility() == 8;
    }

    public final void b(int i, int i2) {
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646347089")) {
            iSurgeon.surgeon$dispatch("646347089", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        int childCount = getChildCount() - 1;
        if (childCount < 0) {
            return;
        }
        while (true) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            if (i3 == childCount) {
                return;
            } else {
                i3++;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335702378")) {
            iSurgeon.surgeon$dispatch("-1335702378", new Object[]{this});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.release();
        }
        AEMediaPlayerView aEMediaPlayerView2 = this.h;
        if (aEMediaPlayerView2 != null) {
            aEMediaPlayerView2.destroy();
        }
    }

    @Nullable
    public final String getUrlNow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2092275117") ? (String) iSurgeon.surgeon$dispatch("-2092275117", new Object[]{this}) : this.urlNow;
    }

    public final boolean isIdle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665540282")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-665540282", new Object[]{this})).booleanValue();
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        i.c(aEMediaPlayerView);
        return aEMediaPlayerView.isIdle();
    }

    public final boolean isPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062720962")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2062720962", new Object[]{this})).booleanValue();
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        i.c(aEMediaPlayerView);
        return aEMediaPlayerView.isPause();
    }

    public final boolean isPlayback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353801441")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1353801441", new Object[]{this})).booleanValue();
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        i.c(aEMediaPlayerView);
        return aEMediaPlayerView.isPlayBack();
    }

    public final boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307341002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("307341002", new Object[]{this})).booleanValue();
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        i.c(aEMediaPlayerView);
        return aEMediaPlayerView.isPlaying();
    }

    @JvmOverloads
    public final void loadCover(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227196829")) {
            iSurgeon.surgeon$dispatch("-1227196829", new Object[]{this, str});
        } else {
            loadCover$default(this, str, false, 2, null);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215072075")) {
            iSurgeon.surgeon$dispatch("-215072075", new Object[]{this});
            return;
        }
        super.onFinishInflate();
        View.inflate(getContext(), 2131560926, this);
        AEMediaPlayerView aEMediaPlayerViewFindViewById = findViewById(2131367718);
        this.h = aEMediaPlayerViewFindViewById;
        if (aEMediaPlayerViewFindViewById != null) {
            aEMediaPlayerViewFindViewById.setBizCode("AE-SEARCH-LIVE-ROOM");
        }
        this.a = findViewById(2131366159);
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.registerMediaPlayerInfoListener(new b());
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("AEPlayer", ": ", "onFinishInflate mediaView=", sb);
            sbA.append(this.h != null);
            sbA.append(", cover=");
            System.out.println((Object) a8.a.b(sbA, this.a != null, sb));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMin;
        int i;
        Pair pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929506731")) {
            iSurgeon.surgeon$dispatch("1929506731", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-461575283")) {
            iMin = ((Integer) iSurgeon2.surgeon$dispatch("-461575283", new Object[]{this, Integer.valueOf(size), Integer.valueOf(mode), Integer.valueOf(size2)})).intValue();
        } else {
            if (mode == 1073741824) {
                iMin = size2;
            } else {
                int i2 = this.b;
                iMin = (i2 == 0 || (i = this.c) == 0) ? size : ((int) (((double) (i * size)) * 1.0d)) / i2;
            }
            if (mode == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, size2);
            }
        }
        if (this.d == 1) {
            Pair<Integer, Integer> pairA = INSTANCE.a(size, mode != 0 ? size2 : 0, this.b, this.c);
            b(((Number) pairA.getFirst()).intValue(), ((Number) pairA.getSecond()).intValue());
            setMeasuredDimension(((Number) pairA.getFirst()).intValue(), ((Number) pairA.getSecond()).intValue());
            return;
        }
        if (mode == 1073741824) {
            b(size, iMin);
            setMeasuredDimension(size, iMin);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-1502461155")) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
            int childCount = getChildCount() - 1;
            if (childCount >= 0) {
                int i3 = 0;
                while (true) {
                    View childAt = getChildAt(i3);
                    if (childAt != null && childAt.getVisibility() != 8) {
                        if (!childAt.equals(this.h) || this.e == 0 || this.f == 0) {
                            measureChild(childAt, widthMeasureSpec, iMakeMeasureSpec);
                        } else {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "662867726")) {
                                pair = (Pair) iSurgeon4.surgeon$dispatch("662867726", new Object[]{this, Integer.valueOf(size), Integer.valueOf(iMin)});
                            } else {
                                int i4 = this.b;
                                int i5 = this.f;
                                int i6 = i4 * i5;
                                int i7 = this.c;
                                int i8 = this.e;
                                boolean z = i6 > i7 * i8;
                                int i9 = this.d;
                                if (i9 != 1) {
                                    pair = (i9 == 2 && !z) ? new Pair(Integer.valueOf((i8 * iMin) / i5), Integer.valueOf(iMin)) : new Pair(Integer.valueOf(size), Integer.valueOf((this.f * size) / this.e));
                                } else {
                                    pair = !z ? new Pair(Integer.valueOf(size), Integer.valueOf((this.f * size) / this.e)) : new Pair(Integer.valueOf((i8 * iMin) / i5), Integer.valueOf(iMin));
                                }
                            }
                            iMin = ((Number) pair.getSecond()).intValue();
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            measureChild(childAt, View.MeasureSpec.makeMeasureSpec(((Number) pair.getFirst()).intValue(), 1073741824), iMakeMeasureSpec2);
                            iMakeMeasureSpec = iMakeMeasureSpec2;
                        }
                    }
                    if (i3 == childCount) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        } else {
            iMin = ((Integer) iSurgeon3.surgeon$dispatch("-1502461155", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(size), Integer.valueOf(iMin)})).intValue();
        }
        setMeasuredDimension(size, iMin);
    }

    public final void pause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048467380")) {
            iSurgeon.surgeon$dispatch("2048467380", new Object[]{this});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.pause();
        }
    }

    public final void resume() {
        AEMediaPlayerView aEMediaPlayerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725765843")) {
            iSurgeon.surgeon$dispatch("725765843", new Object[]{this});
        } else {
            if (a() || (aEMediaPlayerView = this.h) == null) {
                return;
            }
            aEMediaPlayerView.resume();
        }
    }

    public final void seek(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769738395")) {
            iSurgeon.surgeon$dispatch("1769738395", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.seek(progress);
        }
    }

    public final void setBizCode(@NotNull String bizCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582302132")) {
            iSurgeon.surgeon$dispatch("-582302132", new Object[]{this, bizCode});
            return;
        }
        i.f(bizCode, PhotoPickerActivity.BIZ_CODE);
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.setBizCode(bizCode);
        }
    }

    public final void setLoop(boolean loop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758855440")) {
            iSurgeon.surgeon$dispatch("1758855440", new Object[]{this, Boolean.valueOf(loop)});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.setLoop(loop);
        }
    }

    public final void setMute(boolean mute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369740293")) {
            iSurgeon.surgeon$dispatch("369740293", new Object[]{this, Boolean.valueOf(mute)});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.setMute(mute);
        }
    }

    public final void setNeedCache(boolean isCacheEnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672010302")) {
            iSurgeon.surgeon$dispatch("1672010302", new Object[]{this, Boolean.valueOf(isCacheEnable)});
        }
    }

    public final void setPlayerListener(@Nullable a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278194252")) {
            iSurgeon.surgeon$dispatch("278194252", new Object[]{this, listener});
        }
    }

    public final void setRadio(int coverWidth, int coverHeight, int scaleMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594208060")) {
            iSurgeon.surgeon$dispatch("594208060", new Object[]{this, Integer.valueOf(coverWidth), Integer.valueOf(coverHeight), Integer.valueOf(scaleMode)});
            return;
        }
        boolean z = this.d != scaleMode;
        this.d = scaleMode;
        if (this.b == coverWidth && this.c == coverHeight && !z) {
            return;
        }
        this.b = coverWidth;
        this.c = coverHeight;
        if (scaleMode == 2) {
            ExtendedRemoteImageView extendedRemoteImageView = this.a;
            if (extendedRemoteImageView != null) {
                extendedRemoteImageView.setPainterImageScaleType(PainterScaleType.CENTER_CROP);
            }
        } else {
            ExtendedRemoteImageView extendedRemoteImageView2 = this.a;
            if (extendedRemoteImageView2 != null) {
                extendedRemoteImageView2.setPainterImageScaleType(PainterScaleType.FIT_CENTER);
            }
        }
        ExtendedRemoteImageView extendedRemoteImageView3 = this.a;
        if (extendedRemoteImageView3 != null) {
            extendedRemoteImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ExtendedRemoteImageView extendedRemoteImageView4 = this.a;
        if (extendedRemoteImageView4 != null) {
            extendedRemoteImageView4.setWH(this.b, this.c);
        }
        requestLayout();
    }

    public final void setUrlNow(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831111189")) {
            iSurgeon.surgeon$dispatch("-1831111189", new Object[]{this, str});
        } else {
            this.urlNow = str;
        }
    }

    public final void setVideoType(boolean isLive, @NotNull String liveId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568538223")) {
            iSurgeon.surgeon$dispatch("-1568538223", new Object[]{this, Boolean.valueOf(isLive), liveId});
        } else {
            i.f(liveId, "liveId");
        }
    }

    public final void showCover() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979927056")) {
            iSurgeon.surgeon$dispatch("-979927056", new Object[]{this});
            return;
        }
        ExtendedRemoteImageView extendedRemoteImageView = this.a;
        if (extendedRemoteImageView == null) {
            return;
        }
        extendedRemoteImageView.setVisibility(0);
    }

    public final void start(@Nullable String url, int seekPos) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647754831")) {
            iSurgeon.surgeon$dispatch("-1647754831", new Object[]{this, url, Integer.valueOf(seekPos)});
            return;
        }
        if (a()) {
            return;
        }
        this.urlNow = c.a(url);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("AEPlayer"));
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("VideoPlayerLayout.start url=");
            sb2.append(url);
            sb2.append(", h265=");
            sb2.append(this.urlNow);
            sb2.append(", mediaView=");
            System.out.println((Object) a8.a.b(sb2, this.h != null, sb));
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            String str = this.urlNow;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            aEMediaPlayerView.start(str);
        }
    }

    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1166659170")) {
            iSurgeon.surgeon$dispatch("-1166659170", new Object[]{this});
            return;
        }
        AEMediaPlayerView aEMediaPlayerView = this.h;
        if (aEMediaPlayerView != null) {
            aEMediaPlayerView.stop();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1311702886")) {
            iSurgeon2.surgeon$dispatch("-1311702886", new Object[]{this});
            return;
        }
        ExtendedRemoteImageView extendedRemoteImageView = this.a;
        if (extendedRemoteImageView == null) {
            return;
        }
        extendedRemoteImageView.setVisibility(0);
    }

    @JvmOverloads
    public final void loadCover(@Nullable String url, boolean enableShow) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611649745")) {
            iSurgeon.surgeon$dispatch("611649745", new Object[]{this, url, Boolean.valueOf(enableShow)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1311702886")) {
            iSurgeon2.surgeon$dispatch("-1311702886", new Object[]{this});
        } else {
            ExtendedRemoteImageView extendedRemoteImageView = this.a;
            if (extendedRemoteImageView != null) {
                extendedRemoteImageView.setVisibility(0);
            }
        }
        ExtendedRemoteImageView extendedRemoteImageView2 = this.a;
        if (extendedRemoteImageView2 != null) {
            Resources resources = getResources();
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = androidx.core.content.res.a.a;
            extendedRemoteImageView2.load(url, androidx.core.content.res.a.a.a(resources, 2131233663, theme));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Lifecycle lifecycle;
        super(context, attributeSet);
        i.f(context, "ctx");
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity == null || (lifecycle = fragmentActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Lifecycle lifecycle;
        super(context, attributeSet, i);
        i.f(context, "ctx");
        FragmentActivity context2 = getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? context2 : null;
        if (fragmentActivity == null || (lifecycle = fragmentActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }
}
