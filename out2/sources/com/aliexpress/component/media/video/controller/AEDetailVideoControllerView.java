package com.aliexpress.component.media.video.controller;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.alibaba.wireless.security.open.securesignature.SecureSignatureDefine;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ug0.j;
import yc0.a;
import yc0.c;
import yc0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001[B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0014¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\fH\u0014¢\u0006\u0004\b(\u0010\"J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\fH\u0014¢\u0006\u0004\b)\u0010\"J\u001f\u0010,\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0014¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u0013H\u0014¢\u0006\u0004\b/\u0010\u0017J\u000f\u00100\u001a\u00020\u0013H\u0014¢\u0006\u0004\b0\u0010\u0017J)\u00105\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010'\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b9\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b;\u0010\"J\u000f\u0010<\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010\u0017J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010\"J\u0017\u0010D\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\"J\u0019\u0010G\u001a\u00020\u00132\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ'\u0010L\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00132\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u000203H\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u0002032\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\fH\u0016¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0013¢\u0006\u0004\bY\u0010\u0017¨\u0006\\"}, d2 = {"Lcom/aliexpress/component/media/video/controller/AEDetailVideoControllerView;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lyc0/a$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "Lyc0/c;", "clarities", "defaultClarityIndex", "Lkotlin/l;", "setClarity", "(Ljava/util/List;I)V", "reset", "()V", InitSecurityBridge.BLANK_STRING, "title", "setTitle", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getCoverImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "updateProgress", "progress", "showChangeVolume", "showChangeBrightness", "duration", "newPositionProgress", "showChangePosition", "(JI)V", "hideChangeVolume", "hideChangeBrightness", "hideChangePosition", "Landroid/widget/SeekBar;", "seekBar", InitSecurityBridge.BLANK_STRING, "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "clarityIndex", "onClarityChanged", "onClarityNotChanged", "Lyc0/d;", "player", "setVideoPlayer", "(Lyc0/d;)V", "playState", "onPlayStateChanged", "playMode", "onPlayModeChanged", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", INoCaptchaComponent.status, "level", "scale", "onBatteryStatus", "(III)V", "Landroid/net/NetworkInfo;", "info", "onNetworkChange", "(Landroid/net/NetworkInfo;)V", "mute", "onMute", "(Z)V", "messageId", "extra", "onErrorMessage", "(II)Z", "startVideo", "Companion", "a", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class AEDetailVideoControllerView extends AEBaseVideoControllerView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, a.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ControllAutoHideDuration = 4000;

    @NotNull
    public static final String TAG = "AEDetailVideoController";
    public final vc0.a l;
    public b m;
    public List<c> n;
    public int o;
    public a p;

    public static final class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
            super(AEDetailVideoControllerView.ControllAutoHideDuration, AEDetailVideoControllerView.ControllAutoHideDuration);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860481818")) {
                iSurgeon.surgeon$dispatch("-1860481818", new Object[]{this});
            } else {
                AEDetailVideoControllerView.this.d(false);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-360338008")) {
                iSurgeon.surgeon$dispatch("-360338008", new Object[]{this, Long.valueOf(j)});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEDetailVideoControllerView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        vc0.a aVarA = vc0.a.a(LayoutInflater.from(getContext()), this);
        i.b(aVarA, "CMediaDetailVideoPlayerC…rom(context), this, true)");
        this.l = aVarA;
        aVarA.e.setOnClickListener(this);
        aVarA.a.setOnClickListener(this);
        aVarA.B.setOnClickListener(this);
        aVarA.y.setOnClickListener(this);
        aVarA.u.setOnClickListener(this);
        aVarA.m.setOnClickListener(this);
        aVarA.x.setOnClickListener(this);
        aVarA.s.setOnClickListener(this);
        aVarA.A.setOnClickListener(this);
        aVarA.D.setOnClickListener(this);
        aVarA.G.setOnClickListener(this);
        setOnClickListener(this);
        aVarA.C.setOnSeekBarChangeListener(this);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418945053")) {
            iSurgeon.surgeon$dispatch("-1418945053", new Object[]{this});
            return;
        }
        b bVar = this.m;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "356961577")) {
            iSurgeon.surgeon$dispatch("356961577", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        vc0.a aVar = this.l;
        AppCompatSeekBar appCompatSeekBar = aVar.C;
        i.b(appCompatSeekBar, "binding.seek");
        appCompatSeekBar.setProgress(i);
        AppCompatSeekBar appCompatSeekBar2 = aVar.d;
        i.b(appCompatSeekBar2, "binding.bottomProgress");
        appCompatSeekBar2.setProgress(i);
        AppCompatSeekBar appCompatSeekBar3 = aVar.C;
        i.b(appCompatSeekBar3, "binding.seek");
        appCompatSeekBar3.setSecondaryProgress(i2);
        AppCompatSeekBar appCompatSeekBar4 = aVar.d;
        i.b(appCompatSeekBar4, "binding.bottomProgress");
        appCompatSeekBar4.setSecondaryProgress(i2);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113303003")) {
            iSurgeon.surgeon$dispatch("-113303003", new Object[]{this});
            return;
        }
        a();
        if (this.m == null) {
            this.m = new b();
        }
        b bVar = this.m;
        if (bVar != null) {
            bVar.start();
        }
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851037960")) {
            iSurgeon.surgeon$dispatch("1851037960", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        vc0.a aVar = this.l;
        LinearLayout linearLayout = aVar.p;
        i.b(linearLayout, "binding.controllerTop");
        linearLayout.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout2 = aVar.o;
        i.b(linearLayout2, "binding.controllerBottom");
        linearLayout2.setVisibility(z ? 0 : 8);
        AppCompatSeekBar appCompatSeekBar = aVar.d;
        i.b(appCompatSeekBar, "binding.bottomProgress");
        appCompatSeekBar.setVisibility(z ? 8 : 0);
        setControllVisible(z);
        AEBaseVideoControllerView.b mControllToggleListener = getMControllToggleListener();
        if (mControllToggleListener != null) {
            mControllToggleListener.a(z);
        }
        if (!z) {
            a();
            return;
        }
        d mVideoPlayer = getMVideoPlayer();
        if (mVideoPlayer != null && mVideoPlayer.isPaused() && mVideoPlayer.isBufferingPaused()) {
            c();
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangeBrightness() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479897039")) {
            iSurgeon.surgeon$dispatch("1479897039", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.l.f;
        i.b(linearLayout, "binding.changeBrightness");
        linearLayout.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangePosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430126409")) {
            iSurgeon.surgeon$dispatch("-430126409", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.l.h;
        i.b(linearLayout, "binding.changePosition");
        linearLayout.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangeVolume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507413530")) {
            iSurgeon.surgeon$dispatch("-1507413530", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.l.k;
        i.b(linearLayout, "binding.changeVolume");
        linearLayout.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onBatteryStatus(int status, int level, int scale) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272489525")) {
            iSurgeon.surgeon$dispatch("-272489525", new Object[]{this, Integer.valueOf(status), Integer.valueOf(level), Integer.valueOf(scale)});
            return;
        }
        vc0.a aVar = this.l;
        if (status == 2) {
            aVar.b.setImageResource(2131231096);
            return;
        }
        if (status == 5) {
            aVar.b.setImageResource(2131231097);
            return;
        }
        int i2 = (int) ((level / scale) * 100);
        AppCompatImageView appCompatImageView = aVar.b;
        if (i2 >= 0 && 9 >= i2) {
            i = 2131231091;
        } else if (10 <= i2 && 19 >= i2) {
            i = 2131231093;
        } else if (20 <= i2 && 49 >= i2) {
            i = 2131231094;
        } else if (49 <= i2 && 79 >= i2) {
            i = 2131231095;
        } else if (80 <= i2 && 100 >= i2) {
            i = 2131231092;
        } else {
            i = 2131231094;
        }
        appCompatImageView.setImageResource(i);
    }

    @Override // yc0.a.b
    public void onClarityChanged(int clarityIndex) {
        CharSequence text;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594732848")) {
            iSurgeon.surgeon$dispatch("-1594732848", new Object[]{this, Integer.valueOf(clarityIndex)});
            return;
        }
        List<c> list = this.n;
        c cVar = list != null ? list.get(clarityIndex) : null;
        vc0.a aVar = this.l;
        AppCompatTextView appCompatTextView = aVar.m;
        i.b(appCompatTextView, "binding.clarity");
        if (cVar == null || (text = cVar.a()) == null) {
            AppCompatTextView appCompatTextView2 = aVar.m;
            i.b(appCompatTextView2, "binding.clarity");
            text = appCompatTextView2.getText();
        }
        appCompatTextView.setText(text);
        d mVideoPlayer = getMVideoPlayer();
        long currentPosition = mVideoPlayer != null ? mVideoPlayer.getCurrentPosition() : 0L;
        if (cVar == null || (strC = cVar.c()) == null) {
            return;
        }
        d mVideoPlayer2 = getMVideoPlayer();
        if (mVideoPlayer2 != null) {
            mVideoPlayer2.releasePlayer();
        }
        d mVideoPlayer3 = getMVideoPlayer();
        if (mVideoPlayer3 != null) {
            mVideoPlayer3.setUp(strC, null);
        }
        d mVideoPlayer4 = getMVideoPlayer();
        if (mVideoPlayer4 != null) {
            mVideoPlayer4.start(currentPosition);
        }
    }

    @Override // yc0.a.b
    public void onClarityNotChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446563298")) {
            iSurgeon.surgeon$dispatch("446563298", new Object[]{this});
        } else {
            d(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        d mVideoPlayer;
        d mVideoPlayer2;
        d mVideoPlayer3;
        d mVideoPlayer4;
        d mVideoPlayer5;
        d mVideoPlayer6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-676097949")) {
            iSurgeon.surgeon$dispatch("-676097949", new Object[]{this, v});
            return;
        }
        vc0.a aVar = this.l;
        if (i.a(v, aVar.e)) {
            startVideo();
            return;
        }
        if (i.a(v, aVar.a)) {
            d mVideoPlayer7 = getMVideoPlayer();
            if (mVideoPlayer7 != null && mVideoPlayer7.isFullScreen()) {
                d mVideoPlayer8 = getMVideoPlayer();
                if (mVideoPlayer8 != null) {
                    mVideoPlayer8.exitFullScreen();
                    return;
                }
                return;
            }
            d mVideoPlayer9 = getMVideoPlayer();
            if (mVideoPlayer9 == null || !mVideoPlayer9.isTinyWindow()) {
                l.c(TAG, "Click should not be here", new Object[0]);
                return;
            }
            d mVideoPlayer10 = getMVideoPlayer();
            if (mVideoPlayer10 != null) {
                mVideoPlayer10.exitTinyWindow();
                return;
            }
            return;
        }
        if (i.a(v, aVar.B)) {
            d mVideoPlayer11 = getMVideoPlayer();
            if ((mVideoPlayer11 != null && mVideoPlayer11.isPlaying()) || ((mVideoPlayer5 = getMVideoPlayer()) != null && mVideoPlayer5.isBufferingPlaying())) {
                d mVideoPlayer12 = getMVideoPlayer();
                if (mVideoPlayer12 != null) {
                    mVideoPlayer12.pause();
                    return;
                }
                return;
            }
            d mVideoPlayer13 = getMVideoPlayer();
            if ((mVideoPlayer13 == null || !mVideoPlayer13.isPaused()) && ((mVideoPlayer6 = getMVideoPlayer()) == null || !mVideoPlayer6.isBufferingPaused())) {
                l.c(TAG, "Click should not be here", new Object[0]);
                return;
            }
            d mVideoPlayer14 = getMVideoPlayer();
            if (mVideoPlayer14 != null) {
                mVideoPlayer14.resume();
                return;
            }
            return;
        }
        if (i.a(v, aVar.y)) {
            setMute(!AEBaseVideoControllerView.INSTANCE.a());
            return;
        }
        if (i.a(v, aVar.u)) {
            d mVideoPlayer15 = getMVideoPlayer();
            if ((mVideoPlayer15 != null && mVideoPlayer15.isNormal()) || ((mVideoPlayer4 = getMVideoPlayer()) != null && mVideoPlayer4.isTinyWindow())) {
                d mVideoPlayer16 = getMVideoPlayer();
                if (mVideoPlayer16 != null) {
                    mVideoPlayer16.enterFullScreen();
                    return;
                }
                return;
            }
            d mVideoPlayer17 = getMVideoPlayer();
            if (mVideoPlayer17 == null || !mVideoPlayer17.isFullScreen()) {
                l.c(TAG, "Click should not be here", new Object[0]);
                return;
            }
            d mVideoPlayer18 = getMVideoPlayer();
            if (mVideoPlayer18 != null) {
                mVideoPlayer18.exitFullScreen();
                return;
            }
            return;
        }
        if (i.a(v, aVar.m)) {
            d(false);
            a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.show();
                return;
            }
            return;
        }
        if (i.a(v, aVar.x)) {
            d mVideoPlayer19 = getMVideoPlayer();
            if (mVideoPlayer19 != null) {
                mVideoPlayer19.resume();
                return;
            }
            return;
        }
        if (i.a(v, aVar.A)) {
            d mVideoPlayer20 = getMVideoPlayer();
            if (mVideoPlayer20 != null) {
                mVideoPlayer20.resume();
                return;
            }
            return;
        }
        if (i.a(v, aVar.G) || i.a(v, aVar.s)) {
            d mVideoPlayer21 = getMVideoPlayer();
            if (mVideoPlayer21 != null) {
                mVideoPlayer21.release();
                return;
            }
            return;
        }
        if (i.a(v, aVar.D)) {
            ToastUtil.b(getContext(), 1, getContext().getString(2131889408));
            return;
        }
        if (i.a(v, this)) {
            d mVideoPlayer22 = getMVideoPlayer();
            if ((mVideoPlayer22 == null || !mVideoPlayer22.isPlaying()) && (((mVideoPlayer = getMVideoPlayer()) == null || !mVideoPlayer.isPaused()) && (((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.isBufferingPlaying()) && ((mVideoPlayer3 = getMVideoPlayer()) == null || !mVideoPlayer3.isBufferingPaused())))) {
                return;
            }
            d(!getControllVisible());
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public boolean onErrorMessage(int messageId, int extra) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041245752")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2041245752", new Object[]{this, Integer.valueOf(messageId), Integer.valueOf(extra)})).booleanValue();
        }
        if (messageId == -38 || messageId == Integer.MIN_VALUE || extra == -38 || extra == Integer.MIN_VALUE) {
            return true;
        }
        vc0.a aVar = this.l;
        if (messageId == -1004 || messageId == -110 || messageId == 100) {
            AppCompatTextView appCompatTextView = aVar.t;
            i.b(appCompatTextView, "binding.errorMessage");
            appCompatTextView.setText(getContext().getString(2131887109));
            aVar.x.setImageResource(2131231457);
            AppCompatImageView appCompatImageView = aVar.x;
            i.b(appCompatImageView, "binding.playerRetry");
            appCompatImageView.setVisibility(0);
        } else {
            AppCompatTextView appCompatTextView2 = aVar.t;
            i.b(appCompatTextView2, "binding.errorMessage");
            appCompatTextView2.setText(getContext().getString(2131886160));
            AppCompatImageView appCompatImageView2 = aVar.x;
            i.b(appCompatImageView2, "binding.playerRetry");
            appCompatImageView2.setVisibility(8);
        }
        return false;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onMute(boolean mute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865905990")) {
            iSurgeon.surgeon$dispatch("-865905990", new Object[]{this, Boolean.valueOf(mute)});
        } else {
            this.l.y.setImageResource(mute ? 2131231460 : 2131231462);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onNetworkChange(@NotNull NetworkInfo info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-572194946")) {
            iSurgeon.surgeon$dispatch("-572194946", new Object[]{this, info});
        } else {
            i.g(info, "info");
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onPlayModeChanged(int playMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954371849")) {
            iSurgeon.surgeon$dispatch("954371849", new Object[]{this, Integer.valueOf(playMode)});
            return;
        }
        vc0.a aVar = this.l;
        switch (playMode) {
            case SecureSignatureDefine.OPEN_ENUM_SIGN_HMACSHA256 /* 10 */:
                aVar.a.setVisibility(8);
                AppCompatImageView appCompatImageView = aVar.u;
                appCompatImageView.setImageResource(2131231454);
                appCompatImageView.setVisibility(0);
                aVar.m.setVisibility(8);
                aVar.c.setVisibility(8);
                break;
            case 11:
                aVar.a.setVisibility(0);
                aVar.u.setImageResource(2131231455);
                List<c> list = this.n;
                if (list != null && list.size() > 1) {
                    aVar.m.setVisibility(0);
                }
                aVar.c.setVisibility(8);
                break;
            case 12:
                aVar.a.setVisibility(0);
                aVar.m.setVisibility(8);
                break;
        }
        AEBaseVideoControllerView.c mPlayModeChangedListener = getMPlayModeChangedListener();
        if (mPlayModeChangedListener != null) {
            mPlayModeChangedListener.a();
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onPlayStateChanged(int playState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791851271")) {
            iSurgeon.surgeon$dispatch("791851271", new Object[]{this, Integer.valueOf(playState)});
            return;
        }
        vc0.a aVar = this.l;
        switch (playState) {
            case -1:
                cancelUpdateProgress();
                d(false);
                aVar.p.setVisibility(0);
                aVar.s.setVisibility(0);
                break;
            case 1:
                aVar.q.setVisibility(8);
                aVar.G.setVisibility(8);
                aVar.w.setVisibility(0);
                aVar.v.setText(getContext().getString(2131891193));
                aVar.s.setVisibility(8);
                aVar.n.setVisibility(8);
                aVar.p.setVisibility(8);
                aVar.o.setVisibility(8);
                aVar.e.setVisibility(8);
                break;
            case 2:
                startUpdateProgress();
                break;
            case 3:
                aVar.w.setVisibility(8);
                aVar.B.setImageResource(2131231456);
                c();
                break;
            case 4:
                aVar.w.setVisibility(8);
                aVar.B.setImageResource(2131231461);
                a();
                break;
            case 5:
                aVar.w.setVisibility(0);
                aVar.B.setImageResource(2131231456);
                c();
                break;
            case 6:
                aVar.w.setVisibility(0);
                aVar.B.setImageResource(2131231461);
                aVar.v.setText(getContext().getString(2131891193));
                a();
                break;
            case 7:
                cancelUpdateProgress();
                d(false);
                d mVideoPlayer = getMVideoPlayer();
                if (mVideoPlayer != null) {
                    mVideoPlayer.release();
                }
                break;
            case 8:
                aVar.G.setVisibility(0);
                break;
        }
        AEBaseVideoControllerView.d mPlayStateChangedListener = getMPlayStateChangedListener();
        if (mPlayStateChangedListener != null) {
            mPlayStateChangedListener.a(playState);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(@Nullable SeekBar seekBar, int progress, boolean fromUser) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051758560")) {
            iSurgeon.surgeon$dispatch("2051758560", new Object[]{this, seekBar, Integer.valueOf(progress), Boolean.valueOf(fromUser)});
            return;
        }
        if (seekBar != null) {
            d mVideoPlayer = getMVideoPlayer();
            float duration = ((mVideoPlayer != null ? mVideoPlayer.getDuration() : 0L) * ((long) progress)) / 100.0f;
            AppCompatTextView appCompatTextView = this.l.z;
            i.b(appCompatTextView, "binding.position");
            appCompatTextView.setText(j.g((long) duration));
        }
        l.a(TAG, "OnProgressChange", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709187636")) {
            iSurgeon.surgeon$dispatch("-709187636", new Object[]{this, seekBar});
        } else {
            l.a(TAG, "SeekBar Tracking Touch Start", new Object[0]);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        d mVideoPlayer;
        d mVideoPlayer2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443851408")) {
            iSurgeon.surgeon$dispatch("-1443851408", new Object[]{this, seekBar});
            return;
        }
        d mVideoPlayer3 = getMVideoPlayer();
        if (((mVideoPlayer3 != null && mVideoPlayer3.isBufferingPaused()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.isPaused())) && (mVideoPlayer2 = getMVideoPlayer()) != null) {
            mVideoPlayer2.resume();
        }
        d mVideoPlayer4 = getMVideoPlayer();
        long duration = mVideoPlayer4 != null ? mVideoPlayer4.getDuration() : 0L;
        AppCompatSeekBar appCompatSeekBar = this.l.C;
        i.b(appCompatSeekBar, "binding.seek");
        float progress = (duration * ((long) appCompatSeekBar.getProgress())) / 100.0f;
        d mVideoPlayer5 = getMVideoPlayer();
        if (mVideoPlayer5 != null) {
            mVideoPlayer5.seekTo((long) progress);
        }
        c();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784138071")) {
            iSurgeon.surgeon$dispatch("-784138071", new Object[]{this});
            return;
        }
        setControllVisible(false);
        cancelUpdateProgress();
        a();
        b(0, 0);
        vc0.a aVar = this.l;
        AppCompatImageView appCompatImageView = aVar.e;
        i.b(appCompatImageView, "binding.centerStart");
        appCompatImageView.setVisibility(0);
        RemoteImageViewExt remoteImageViewExt = aVar.q;
        i.b(remoteImageViewExt, "binding.coverImage");
        remoteImageViewExt.setVisibility(0);
        LinearLayout linearLayout = aVar.o;
        i.b(linearLayout, "binding.controllerBottom");
        linearLayout.setVisibility(8);
        aVar.u.setImageResource(2131231454);
        LinearLayout linearLayout2 = aVar.p;
        i.b(linearLayout2, "binding.controllerTop");
        linearLayout2.setVisibility(0);
        AppCompatImageView appCompatImageView2 = aVar.a;
        i.b(appCompatImageView2, "binding.back");
        appCompatImageView2.setVisibility(8);
        LinearLayout linearLayout3 = aVar.w;
        i.b(linearLayout3, "binding.loading");
        linearLayout3.setVisibility(8);
        LinearLayout linearLayout4 = aVar.s;
        i.b(linearLayout4, "binding.error");
        linearLayout4.setVisibility(8);
        LinearLayout linearLayout5 = aVar.n;
        i.b(linearLayout5, "binding.completed");
        linearLayout5.setVisibility(8);
        LinearLayout linearLayout6 = aVar.G;
        i.b(linearLayout6, "binding.wifiWarningBackground");
        linearLayout6.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void setClarity(@Nullable List<c> clarities, int defaultClarityIndex) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15632978")) {
            iSurgeon.surgeon$dispatch("15632978", new Object[]{this, clarities, Integer.valueOf(defaultClarityIndex)});
            return;
        }
        if (clarities == null || clarities.size() <= 1) {
            return;
        }
        this.n = clarities;
        this.o = defaultClarityIndex;
        ArrayList arrayList = new ArrayList();
        for (c cVar : clarities) {
            arrayList.add(cVar.a() + " " + cVar.b());
        }
        Context context = getContext();
        if (context != null) {
            a aVar = new a(context);
            this.p = aVar;
            aVar.a(defaultClarityIndex, arrayList);
            a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.b(this);
            }
            d mVideoPlayer = getMVideoPlayer();
            if (mVideoPlayer != null) {
                mVideoPlayer.setUp(clarities.get(defaultClarityIndex).c(), null);
            }
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setCoverImage(int resId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776459665")) {
            iSurgeon.surgeon$dispatch("1776459665", new Object[]{this, Integer.valueOf(resId)});
        } else {
            this.l.q.setImageResource(resId);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setLength(long length) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160171220")) {
            iSurgeon.surgeon$dispatch("160171220", new Object[]{this, Long.valueOf(length)});
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setTitle(@NotNull String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769688666")) {
            iSurgeon.surgeon$dispatch("-769688666", new Object[]{this, title});
            return;
        }
        i.g(title, "title");
        AppCompatTextView appCompatTextView = this.l.F;
        i.b(appCompatTextView, "binding.title");
        appCompatTextView.setText(title);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setVideoPlayer(@NotNull d player) {
        d mVideoPlayer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175020234")) {
            iSurgeon.surgeon$dispatch("-1175020234", new Object[]{this, player});
            return;
        }
        i.g(player, "player");
        super.setVideoPlayer(player);
        List<c> list = this.n;
        if (list == null || list.size() <= 1 || (mVideoPlayer = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer.setUp(list.get(this.o).c(), null);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangeBrightness(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489107633")) {
            iSurgeon.surgeon$dispatch("-489107633", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        vc0.a aVar = this.l;
        LinearLayout linearLayout = aVar.f;
        i.b(linearLayout, "binding.changeBrightness");
        linearLayout.setVisibility(0);
        ProgressBar progressBar = aVar.g;
        i.b(progressBar, "binding.changeBrightnessProgress");
        progressBar.setProgress(progress);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangePosition(long duration, int newPositionProgress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072908315")) {
            iSurgeon.surgeon$dispatch("1072908315", new Object[]{this, Long.valueOf(duration), Integer.valueOf(newPositionProgress)});
            return;
        }
        vc0.a aVar = this.l;
        LinearLayout linearLayout = aVar.h;
        i.b(linearLayout, "binding.changePosition");
        linearLayout.setVisibility(0);
        AppCompatTextView appCompatTextView = aVar.i;
        i.b(appCompatTextView, "binding.changePositionCurrent");
        long j = (long) ((duration * ((long) newPositionProgress)) / 100.0f);
        appCompatTextView.setText(j.g(j));
        ProgressBar progressBar = aVar.j;
        i.b(progressBar, "binding.changePositionProgress");
        progressBar.setProgress(newPositionProgress);
        b(newPositionProgress, newPositionProgress);
        AppCompatTextView appCompatTextView2 = aVar.z;
        i.b(appCompatTextView2, "binding.position");
        appCompatTextView2.setText(j.g(j));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangeVolume(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664099736")) {
            iSurgeon.surgeon$dispatch("1664099736", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        vc0.a aVar = this.l;
        LinearLayout linearLayout = aVar.k;
        i.b(linearLayout, "binding.changeVolume");
        linearLayout.setVisibility(0);
        ProgressBar progressBar = aVar.l;
        i.b(progressBar, "binding.changeVolumeProgress");
        progressBar.setProgress(progress);
    }

    public final void startVideo() {
        d mVideoPlayer;
        d mVideoPlayer2;
        d mVideoPlayer3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197331815")) {
            iSurgeon.surgeon$dispatch("-197331815", new Object[]{this});
            return;
        }
        d mVideoPlayer4 = getMVideoPlayer();
        if ((mVideoPlayer4 != null && mVideoPlayer4.isIdle()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.isDataWarning())) {
            d mVideoPlayer5 = getMVideoPlayer();
            if (mVideoPlayer5 != null) {
                mVideoPlayer5.start();
            }
            setMute(AEBaseVideoControllerView.INSTANCE.a());
            return;
        }
        d mVideoPlayer6 = getMVideoPlayer();
        if (((mVideoPlayer6 == null || !mVideoPlayer6.isPaused()) && ((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.isBufferingPaused())) || (mVideoPlayer3 = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer3.resume();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void updateProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721045988")) {
            iSurgeon.surgeon$dispatch("-1721045988", new Object[]{this});
            return;
        }
        d mVideoPlayer = getMVideoPlayer();
        long currentPosition = mVideoPlayer != null ? mVideoPlayer.getCurrentPosition() : 0L;
        d mVideoPlayer2 = getMVideoPlayer();
        long duration = mVideoPlayer2 != null ? mVideoPlayer2.getDuration() : 0L;
        d mVideoPlayer3 = getMVideoPlayer();
        b((int) ((currentPosition * 100.0f) / duration), mVideoPlayer3 != null ? mVideoPlayer3.getBufferPercentage() : 0);
        vc0.a aVar = this.l;
        AppCompatTextView appCompatTextView = aVar.z;
        i.b(appCompatTextView, "binding.position");
        appCompatTextView.setText(j.g(currentPosition));
        AppCompatTextView appCompatTextView2 = aVar.r;
        i.b(appCompatTextView2, "binding.duration");
        appCompatTextView2.setText(j.g(duration));
        AppCompatTextView appCompatTextView3 = aVar.E;
        i.b(appCompatTextView3, "binding.time");
        appCompatTextView3.setText(j.d(new Date()));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    @NotNull
    public RemoteImageView getCoverImageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759313659")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("759313659", new Object[]{this});
        }
        RemoteImageViewExt remoteImageViewExt = this.l.q;
        i.b(remoteImageViewExt, "binding.coverImage");
        return remoteImageViewExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEDetailVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
        vc0.a aVarA = vc0.a.a(LayoutInflater.from(getContext()), this);
        i.b(aVarA, "CMediaDetailVideoPlayerC…rom(context), this, true)");
        this.l = aVarA;
        aVarA.e.setOnClickListener(this);
        aVarA.a.setOnClickListener(this);
        aVarA.B.setOnClickListener(this);
        aVarA.y.setOnClickListener(this);
        aVarA.u.setOnClickListener(this);
        aVarA.m.setOnClickListener(this);
        aVarA.x.setOnClickListener(this);
        aVarA.s.setOnClickListener(this);
        aVarA.A.setOnClickListener(this);
        aVarA.D.setOnClickListener(this);
        aVarA.G.setOnClickListener(this);
        setOnClickListener(this);
        aVarA.C.setOnSeekBarChangeListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEDetailVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.g(context, "context");
        vc0.a aVarA = vc0.a.a(LayoutInflater.from(getContext()), this);
        i.b(aVarA, "CMediaDetailVideoPlayerC…rom(context), this, true)");
        this.l = aVarA;
        aVarA.e.setOnClickListener(this);
        aVarA.a.setOnClickListener(this);
        aVarA.B.setOnClickListener(this);
        aVarA.y.setOnClickListener(this);
        aVarA.u.setOnClickListener(this);
        aVarA.m.setOnClickListener(this);
        aVarA.x.setOnClickListener(this);
        aVarA.s.setOnClickListener(this);
        aVarA.A.setOnClickListener(this);
        aVarA.D.setOnClickListener(this);
        aVarA.G.setOnClickListener(this);
        setOnClickListener(this);
        aVarA.C.setOnSeekBarChangeListener(this);
    }
}
