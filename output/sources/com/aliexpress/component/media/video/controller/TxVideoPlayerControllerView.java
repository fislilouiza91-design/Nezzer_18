package com.aliexpress.component.media.video.controller;

import android.content.Context;
import android.net.NetworkInfo;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.service.utils.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ug0.j;
import yc0.a;
import yc0.c;
import yc0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 W2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001XB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0014¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\fH\u0014¢\u0006\u0004\b(\u0010\"J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\fH\u0014¢\u0006\u0004\b)\u0010\"J\u001f\u0010,\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0014¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u0013H\u0014¢\u0006\u0004\b/\u0010\u0017J\u000f\u00100\u001a\u00020\u0013H\u0014¢\u0006\u0004\b0\u0010\u0017J)\u00105\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010'\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b9\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b;\u0010\"J\u000f\u0010<\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010\u0017J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010\"J\u0017\u0010D\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\"J\u0019\u0010G\u001a\u00020\u00132\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ'\u0010L\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00132\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u000203H\u0016¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\u00132\u0006\u0010U\u001a\u000203¢\u0006\u0004\bV\u0010T¨\u0006Y"}, d2 = {"Lcom/aliexpress/component/media/video/controller/TxVideoPlayerControllerView;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lyc0/a$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lyc0/c;", "clarities", "defaultClarityIndex", "Lkotlin/l;", "setClarity", "(Ljava/util/List;I)V", "reset", "()V", "", "title", "setTitle", "(Ljava/lang/String;)V", "", "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getCoverImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "updateProgress", "progress", "showChangeVolume", "showChangeBrightness", "duration", "newPositionProgress", "showChangePosition", "(JI)V", "hideChangeVolume", "hideChangeBrightness", "hideChangePosition", "Landroid/widget/SeekBar;", "seekBar", "", "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "clarityIndex", "onClarityChanged", "onClarityNotChanged", "Lyc0/d;", "player", "setVideoPlayer", "(Lyc0/d;)V", "playState", "onPlayStateChanged", "playMode", "onPlayModeChanged", "Landroid/view/View;", MtopJSBridge.MtopJSParam.V, SearchEventType.BUS_CARD_ON_CLICK, "(Landroid/view/View;)V", "status", FirebaseAnalytics.Param.LEVEL, "scale", "onBatteryStatus", "(III)V", "Landroid/net/NetworkInfo;", "info", "onNetworkChange", "(Landroid/net/NetworkInfo;)V", "mute", "onMute", "(Z)V", "visible", "setFullScreenButtonVisible", "Companion", "a", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class TxVideoPlayerControllerView extends AEBaseVideoControllerView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, a.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "TxVideoPlayerController";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final vc0.b f26355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26356m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public zc0.a f26357n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<c> f26358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26359p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f26360q;

    public static final class b extends MaterialDialog.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.c
        public final void c(@Nullable MaterialDialog materialDialog) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1352470327")) {
                iSurgeon.surgeon$dispatch("-1352470327", new Object[]{this, materialDialog});
            } else {
                TxVideoPlayerControllerView.this.c();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxVideoPlayerControllerView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        vc0.b bVarA = vc0.b.a(LayoutInflater.from(getContext()), this);
        i.b(bVarA, "TxVideoPlayerControllerB…rom(context), this, true)");
        this.f26355l = bVarA;
        bVarA.f71414d.setOnClickListener(this);
        bVarA.f71411a.setOnClickListener(this);
        bVarA.A.setOnClickListener(this);
        bVarA.f71434x.setOnClickListener(this);
        bVarA.f71429s.setOnClickListener(this);
        bVarA.f71422l.setOnClickListener(this);
        bVarA.f71433w.setOnClickListener(this);
        bVarA.f71436z.setOnClickListener(this);
        bVarA.C.setOnClickListener(this);
        setOnClickListener(this);
        bVarA.B.setOnSeekBarChangeListener(this);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537194101")) {
            iSurgeon.surgeon$dispatch("1537194101", new Object[]{this});
            return;
        }
        zc0.a aVar = this.f26357n;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680511661")) {
            iSurgeon.surgeon$dispatch("-1680511661", new Object[]{this});
            return;
        }
        a();
        if (this.f26357n == null) {
            this.f26357n = new zc0.a(this);
        }
        zc0.a aVar = this.f26357n;
        if (aVar != null) {
            aVar.start();
        }
    }

    public final void c() {
        d mVideoPlayer;
        d mVideoPlayer2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67413049")) {
            iSurgeon.surgeon$dispatch("-67413049", new Object[]{this});
            return;
        }
        d mVideoPlayer3 = getMVideoPlayer();
        if (mVideoPlayer3 != null && mVideoPlayer3.isIdle()) {
            d mVideoPlayer4 = getMVideoPlayer();
            if (mVideoPlayer4 != null) {
                mVideoPlayer4.start();
            }
            setMute(AEBaseVideoControllerView.INSTANCE.a());
            return;
        }
        d mVideoPlayer5 = getMVideoPlayer();
        if (((mVideoPlayer5 == null || !mVideoPlayer5.isPaused()) && ((mVideoPlayer = getMVideoPlayer()) == null || !mVideoPlayer.isBufferingPaused())) || (mVideoPlayer2 = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer2.resume();
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028639898")) {
            iSurgeon.surgeon$dispatch("1028639898", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        vc0.b bVar = this.f26355l;
        LinearLayout linearLayout = bVar.f71425o;
        i.b(linearLayout, "binding.controllerTop");
        linearLayout.setVisibility(z12 ? 0 : 8);
        LinearLayout linearLayout2 = bVar.f71424n;
        i.b(linearLayout2, "binding.controllerBottom");
        linearLayout2.setVisibility(z12 ? 0 : 8);
        this.f26356m = z12;
        if (!z12) {
            a();
            return;
        }
        d mVideoPlayer = getMVideoPlayer();
        if (mVideoPlayer != null && mVideoPlayer.isPaused() && mVideoPlayer.isBufferingPaused()) {
            b();
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangeBrightness() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259470717")) {
            iSurgeon.surgeon$dispatch("259470717", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f26355l.f71415e;
        i.b(linearLayout, "binding.changeBrightness");
        linearLayout.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangePosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098209765")) {
            iSurgeon.surgeon$dispatch("2098209765", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f26355l.f71417g;
        i.b(linearLayout, "binding.changePosition");
        linearLayout.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void hideChangeVolume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969586540")) {
            iSurgeon.surgeon$dispatch("-1969586540", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f26355l.f71420j;
        i.b(linearLayout, "binding.changeVolume");
        linearLayout.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onBatteryStatus(int status, int level, int scale) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2039120647")) {
            iSurgeon.surgeon$dispatch("-2039120647", new Object[]{this, Integer.valueOf(status), Integer.valueOf(level), Integer.valueOf(scale)});
            return;
        }
        vc0.b bVar = this.f26355l;
        if (status == 2) {
            bVar.f71412b.setImageResource(2131231096);
            return;
        }
        if (status == 5) {
            bVar.f71412b.setImageResource(2131231097);
            return;
        }
        int i13 = (int) ((level / scale) * 100);
        ImageView imageView = bVar.f71412b;
        if (i13 >= 0 && 9 >= i13) {
            i12 = 2131231091;
        } else if (10 <= i13 && 19 >= i13) {
            i12 = 2131231093;
        } else if (20 <= i13 && 49 >= i13) {
            i12 = 2131231094;
        } else if (49 <= i13 && 79 >= i13) {
            i12 = 2131231095;
        } else if (80 <= i13 && 100 >= i13) {
            i12 = 2131231092;
        } else {
            i12 = 2131231094;
        }
        imageView.setImageResource(i12);
    }

    @Override // yc0.a.b
    public void onClarityChanged(int clarityIndex) {
        CharSequence text;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257773026")) {
            iSurgeon.surgeon$dispatch("1257773026", new Object[]{this, Integer.valueOf(clarityIndex)});
            return;
        }
        List<c> list = this.f26358o;
        c cVar = list != null ? list.get(clarityIndex) : null;
        vc0.b bVar = this.f26355l;
        TextView textView = bVar.f71422l;
        i.b(textView, "binding.clarity");
        if (cVar == null || (text = cVar.a()) == null) {
            TextView textView2 = bVar.f71422l;
            i.b(textView2, "binding.clarity");
            text = textView2.getText();
        }
        textView.setText(text);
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
        if (InstrumentAPI.support(iSurgeon, "1515573364")) {
            iSurgeon.surgeon$dispatch("1515573364", new Object[]{this});
        } else {
            d(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v12) {
        d mVideoPlayer;
        d mVideoPlayer2;
        d mVideoPlayer3;
        d mVideoPlayer4;
        d mVideoPlayer5;
        d mVideoPlayer6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051660689")) {
            iSurgeon.surgeon$dispatch("2051660689", new Object[]{this, v12});
            return;
        }
        vc0.b bVar = this.f26355l;
        if (i.a(v12, bVar.f71414d)) {
            if (com.aliexpress.service.utils.a.s(getContext())) {
                c();
                return;
            }
            b bVar2 = new b();
            Context context = getContext();
            i.b(context, "context");
            xc0.a.i(context, bVar2);
            return;
        }
        if (i.a(v12, bVar.f71411a)) {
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
        if (i.a(v12, bVar.A)) {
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
        if (i.a(v12, bVar.f71434x)) {
            setMute(!AEBaseVideoControllerView.INSTANCE.a());
            return;
        }
        if (i.a(v12, bVar.f71429s)) {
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
        if (i.a(v12, bVar.f71422l)) {
            d(false);
            a aVar = this.f26360q;
            if (aVar != null) {
                aVar.show();
                return;
            }
            return;
        }
        if (i.a(v12, bVar.f71433w)) {
            d mVideoPlayer19 = getMVideoPlayer();
            if (mVideoPlayer19 != null) {
                mVideoPlayer19.resume();
                return;
            }
            return;
        }
        if (i.a(v12, bVar.f71436z)) {
            d mVideoPlayer20 = getMVideoPlayer();
            if (mVideoPlayer20 != null) {
                mVideoPlayer20.resume();
                return;
            }
            return;
        }
        if (i.a(v12, bVar.C)) {
            ToastUtil.b(getContext(), 1, getContext().getString(R.string.menu_share));
            return;
        }
        if (i.a(v12, this)) {
            d mVideoPlayer21 = getMVideoPlayer();
            if ((mVideoPlayer21 == null || !mVideoPlayer21.isPlaying()) && (((mVideoPlayer = getMVideoPlayer()) == null || !mVideoPlayer.isPaused()) && (((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.isBufferingPlaying()) && ((mVideoPlayer3 = getMVideoPlayer()) == null || !mVideoPlayer3.isBufferingPaused())))) {
                return;
            }
            d(!this.f26356m);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onMute(boolean mute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198790068")) {
            iSurgeon.surgeon$dispatch("-1198790068", new Object[]{this, Boolean.valueOf(mute)});
        } else {
            this.f26355l.f71434x.setImageResource(mute ? 2131231460 : 2131231462);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onNetworkChange(@NotNull NetworkInfo info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349967316")) {
            iSurgeon.surgeon$dispatch("-1349967316", new Object[]{this, info});
        } else {
            i.g(info, "info");
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onPlayModeChanged(int playMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812259273")) {
            iSurgeon.surgeon$dispatch("-812259273", new Object[]{this, Integer.valueOf(playMode)});
        }
        vc0.b bVar = this.f26355l;
        switch (playMode) {
            case 10:
                ImageView imageView = bVar.f71411a;
                i.b(imageView, "binding.back");
                imageView.setVisibility(8);
                bVar.f71429s.setImageResource(2131231454);
                ImageView imageView2 = bVar.f71429s;
                i.b(imageView2, "binding.fullScreen");
                imageView2.setVisibility(0);
                TextView textView = bVar.f71422l;
                i.b(textView, "binding.clarity");
                textView.setVisibility(8);
                LinearLayout linearLayout = bVar.f71413c;
                i.b(linearLayout, "binding.batteryTime");
                linearLayout.setVisibility(8);
                break;
            case 11:
                ImageView imageView3 = bVar.f71411a;
                i.b(imageView3, "binding.back");
                imageView3.setVisibility(0);
                ImageView imageView4 = bVar.f71429s;
                i.b(imageView4, "binding.fullScreen");
                imageView4.setVisibility(8);
                bVar.f71429s.setImageResource(2131231455);
                List<c> list = this.f26358o;
                if (list != null && list.size() > 1) {
                    TextView textView2 = bVar.f71422l;
                    i.b(textView2, "binding.clarity");
                    textView2.setVisibility(0);
                }
                LinearLayout linearLayout2 = bVar.f71413c;
                i.b(linearLayout2, "binding.batteryTime");
                linearLayout2.setVisibility(0);
                break;
            case 12:
                ImageView imageView5 = bVar.f71411a;
                i.b(imageView5, "binding.back");
                imageView5.setVisibility(0);
                TextView textView3 = bVar.f71422l;
                i.b(textView3, "binding.clarity");
                textView3.setVisibility(8);
                break;
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void onPlayStateChanged(int playState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860861337")) {
            iSurgeon.surgeon$dispatch("1860861337", new Object[]{this, Integer.valueOf(playState)});
        }
        vc0.b bVar = this.f26355l;
        switch (playState) {
            case -1:
                cancelUpdateProgress();
                d(false);
                LinearLayout linearLayout = bVar.f71425o;
                i.b(linearLayout, "binding.controllerTop");
                linearLayout.setVisibility(0);
                LinearLayout linearLayout2 = bVar.f71428r;
                i.b(linearLayout2, "binding.error");
                linearLayout2.setVisibility(0);
                break;
            case 1:
                RemoteImageViewExt remoteImageViewExt = bVar.f71426p;
                i.b(remoteImageViewExt, "binding.coverImage");
                remoteImageViewExt.setVisibility(8);
                LinearLayout linearLayout3 = bVar.f71432v;
                i.b(linearLayout3, "binding.loading");
                linearLayout3.setVisibility(0);
                AppCompatTextView appCompatTextView = bVar.f71431u;
                i.b(appCompatTextView, "binding.loadText");
                appCompatTextView.setText(getContext().getString(R.string.str_release_loading_label));
                LinearLayout linearLayout4 = bVar.f71428r;
                i.b(linearLayout4, "binding.error");
                linearLayout4.setVisibility(8);
                LinearLayout linearLayout5 = bVar.f71423m;
                i.b(linearLayout5, "binding.completed");
                linearLayout5.setVisibility(8);
                LinearLayout linearLayout6 = bVar.f71425o;
                i.b(linearLayout6, "binding.controllerTop");
                linearLayout6.setVisibility(8);
                LinearLayout linearLayout7 = bVar.f71424n;
                i.b(linearLayout7, "binding.controllerBottom");
                linearLayout7.setVisibility(8);
                ImageView imageView = bVar.f71414d;
                i.b(imageView, "binding.centerStart");
                imageView.setVisibility(8);
                TextView textView = bVar.f71430t;
                i.b(textView, "binding.length");
                textView.setVisibility(8);
                break;
            case 2:
                startUpdateProgress();
                break;
            case 3:
                LinearLayout linearLayout8 = bVar.f71432v;
                i.b(linearLayout8, "binding.loading");
                linearLayout8.setVisibility(8);
                bVar.A.setImageResource(2131231456);
                b();
                break;
            case 4:
                LinearLayout linearLayout9 = bVar.f71432v;
                i.b(linearLayout9, "binding.loading");
                linearLayout9.setVisibility(8);
                bVar.A.setImageResource(2131231461);
                a();
                break;
            case 5:
                LinearLayout linearLayout10 = bVar.f71432v;
                i.b(linearLayout10, "binding.loading");
                linearLayout10.setVisibility(0);
                bVar.A.setImageResource(2131231456);
                b();
                break;
            case 6:
                LinearLayout linearLayout11 = bVar.f71432v;
                i.b(linearLayout11, "binding.loading");
                linearLayout11.setVisibility(0);
                bVar.A.setImageResource(2131231461);
                AppCompatTextView appCompatTextView2 = bVar.f71431u;
                i.b(appCompatTextView2, "binding.loadText");
                appCompatTextView2.setText(getContext().getString(R.string.str_release_loading_label));
                a();
                break;
            case 7:
                cancelUpdateProgress();
                d(false);
                RemoteImageViewExt remoteImageViewExt2 = bVar.f71426p;
                i.b(remoteImageViewExt2, "binding.coverImage");
                remoteImageViewExt2.setVisibility(0);
                LinearLayout linearLayout12 = bVar.f71423m;
                i.b(linearLayout12, "binding.completed");
                linearLayout12.setVisibility(0);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(@Nullable SeekBar seekBar, int progress, boolean fromUser) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511321486")) {
            iSurgeon.surgeon$dispatch("-1511321486", new Object[]{this, seekBar, Integer.valueOf(progress), Boolean.valueOf(fromUser)});
        } else {
            l.a(TAG, "OnProgressChange", new Object[0]);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504480634")) {
            iSurgeon.surgeon$dispatch("504480634", new Object[]{this, seekBar});
        } else {
            l.a(TAG, "SeekBar Tracking Touch Start", new Object[0]);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        d mVideoPlayer;
        d mVideoPlayer2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711964158")) {
            iSurgeon.surgeon$dispatch("-711964158", new Object[]{this, seekBar});
            return;
        }
        d mVideoPlayer3 = getMVideoPlayer();
        if (((mVideoPlayer3 != null && mVideoPlayer3.isBufferingPaused()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.isPaused())) && (mVideoPlayer2 = getMVideoPlayer()) != null) {
            mVideoPlayer2.resume();
        }
        d mVideoPlayer4 = getMVideoPlayer();
        long duration = mVideoPlayer4 != null ? mVideoPlayer4.getDuration() : 0L;
        SeekBar seekBar2 = this.f26355l.B;
        i.b(seekBar2, "binding.seek");
        float progress = (duration * ((long) seekBar2.getProgress())) / 100.0f;
        d mVideoPlayer5 = getMVideoPlayer();
        if (mVideoPlayer5 != null) {
            mVideoPlayer5.seekTo((long) progress);
        }
        b();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821354821")) {
            iSurgeon.surgeon$dispatch("-1821354821", new Object[]{this});
            return;
        }
        this.f26356m = false;
        cancelUpdateProgress();
        a();
        vc0.b bVar = this.f26355l;
        SeekBar seekBar = bVar.B;
        i.b(seekBar, "binding.seek");
        seekBar.setProgress(0);
        SeekBar seekBar2 = bVar.B;
        i.b(seekBar2, "binding.seek");
        seekBar2.setSecondaryProgress(0);
        ImageView imageView = bVar.f71414d;
        i.b(imageView, "binding.centerStart");
        imageView.setVisibility(0);
        RemoteImageViewExt remoteImageViewExt = bVar.f71426p;
        i.b(remoteImageViewExt, "binding.coverImage");
        remoteImageViewExt.setVisibility(0);
        LinearLayout linearLayout = bVar.f71424n;
        i.b(linearLayout, "binding.controllerBottom");
        linearLayout.setVisibility(8);
        bVar.f71429s.setImageResource(2131231454);
        TextView textView = bVar.f71430t;
        i.b(textView, "binding.length");
        textView.setVisibility(0);
        LinearLayout linearLayout2 = bVar.f71425o;
        i.b(linearLayout2, "binding.controllerTop");
        linearLayout2.setVisibility(0);
        ImageView imageView2 = bVar.f71411a;
        i.b(imageView2, "binding.back");
        imageView2.setVisibility(8);
        LinearLayout linearLayout3 = bVar.f71432v;
        i.b(linearLayout3, "binding.loading");
        linearLayout3.setVisibility(8);
        LinearLayout linearLayout4 = bVar.f71428r;
        i.b(linearLayout4, "binding.error");
        linearLayout4.setVisibility(8);
        LinearLayout linearLayout5 = bVar.f71423m;
        i.b(linearLayout5, "binding.completed");
        linearLayout5.setVisibility(8);
    }

    public final void setClarity(@Nullable List<c> clarities, int defaultClarityIndex) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323195164")) {
            iSurgeon.surgeon$dispatch("-1323195164", new Object[]{this, clarities, Integer.valueOf(defaultClarityIndex)});
            return;
        }
        if (clarities == null || clarities.size() <= 1) {
            return;
        }
        this.f26358o = clarities;
        this.f26359p = defaultClarityIndex;
        ArrayList arrayList = new ArrayList();
        for (c cVar : clarities) {
            arrayList.add(cVar.a() + " " + cVar.b());
        }
        String strA = clarities.get(defaultClarityIndex).a();
        vc0.b bVar = this.f26355l;
        if (strA == null || strA.length() == 0) {
            bVar.f71422l.setVisibility(8);
        } else {
            bVar.f71422l.setText(strA);
            bVar.f71422l.setVisibility(0);
        }
        Context context = getContext();
        if (context != null) {
            a aVar = new a(context);
            this.f26360q = aVar;
            aVar.a(defaultClarityIndex, arrayList);
            a aVar2 = this.f26360q;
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
        if (InstrumentAPI.support(iSurgeon, "278773695")) {
            iSurgeon.surgeon$dispatch("278773695", new Object[]{this, Integer.valueOf(resId)});
        } else {
            this.f26355l.f71426p.setImageResource(resId);
        }
    }

    public final void setFullScreenButtonVisible(boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000621641")) {
            iSurgeon.surgeon$dispatch("-1000621641", new Object[]{this, Boolean.valueOf(visible)});
            return;
        }
        ImageView imageView = this.f26355l.f71429s;
        i.b(imageView, "binding.fullScreen");
        imageView.setVisibility(visible ? 0 : 8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setLength(long length) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290089986")) {
            iSurgeon.surgeon$dispatch("290089986", new Object[]{this, Long.valueOf(length)});
            return;
        }
        TextView textView = this.f26355l.f71430t;
        i.b(textView, "binding.length");
        textView.setText(j.g(length));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setTitle(@NotNull String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958069972")) {
            iSurgeon.surgeon$dispatch("1958069972", new Object[]{this, title});
            return;
        }
        i.g(title, "title");
        TextView textView = this.f26355l.E;
        i.b(textView, "binding.title");
        textView.setText(title);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setVideoPlayer(@NotNull d player) {
        d mVideoPlayer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737701960")) {
            iSurgeon.surgeon$dispatch("1737701960", new Object[]{this, player});
            return;
        }
        i.g(player, "player");
        super.setVideoPlayer(player);
        List<c> list = this.f26358o;
        if (list == null || list.size() <= 1 || (mVideoPlayer = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer.setUp(list.get(this.f26359p).c(), null);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangeBrightness(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332382049")) {
            iSurgeon.surgeon$dispatch("332382049", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        vc0.b bVar = this.f26355l;
        LinearLayout linearLayout = bVar.f71415e;
        i.b(linearLayout, "binding.changeBrightness");
        linearLayout.setVisibility(0);
        ProgressBar progressBar = bVar.f71416f;
        i.b(progressBar, "binding.changeBrightnessProgress");
        progressBar.setProgress(progress);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangePosition(long duration, int newPositionProgress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147518007")) {
            iSurgeon.surgeon$dispatch("-147518007", new Object[]{this, Long.valueOf(duration), Integer.valueOf(newPositionProgress)});
            return;
        }
        vc0.b bVar = this.f26355l;
        LinearLayout linearLayout = bVar.f71417g;
        i.b(linearLayout, "binding.changePosition");
        linearLayout.setVisibility(0);
        TextView textView = bVar.f71418h;
        i.b(textView, "binding.changePositionCurrent");
        long j12 = (long) ((duration * ((long) newPositionProgress)) / 100.0f);
        textView.setText(j.g(j12));
        ProgressBar progressBar = bVar.f71419i;
        i.b(progressBar, "binding.changePositionProgress");
        progressBar.setProgress(newPositionProgress);
        SeekBar seekBar = bVar.B;
        i.b(seekBar, "binding.seek");
        seekBar.setProgress(newPositionProgress);
        TextView textView2 = bVar.f71435y;
        i.b(textView2, "binding.position");
        textView2.setText(j.g(j12));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void showChangeVolume(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221638314")) {
            iSurgeon.surgeon$dispatch("221638314", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        vc0.b bVar = this.f26355l;
        LinearLayout linearLayout = bVar.f71420j;
        i.b(linearLayout, "binding.changeVolume");
        linearLayout.setVisibility(0);
        ProgressBar progressBar = bVar.f71421k;
        i.b(progressBar, "binding.changeVolumeProgress");
        progressBar.setProgress(progress);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void updateProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076235338")) {
            iSurgeon.surgeon$dispatch("1076235338", new Object[]{this});
            return;
        }
        d mVideoPlayer = getMVideoPlayer();
        long currentPosition = mVideoPlayer != null ? mVideoPlayer.getCurrentPosition() : 0L;
        d mVideoPlayer2 = getMVideoPlayer();
        long duration = mVideoPlayer2 != null ? mVideoPlayer2.getDuration() : 0L;
        d mVideoPlayer3 = getMVideoPlayer();
        int bufferPercentage = mVideoPlayer3 != null ? mVideoPlayer3.getBufferPercentage() : 0;
        vc0.b bVar = this.f26355l;
        SeekBar seekBar = bVar.B;
        i.b(seekBar, "binding.seek");
        seekBar.setSecondaryProgress(bufferPercentage);
        SeekBar seekBar2 = bVar.B;
        i.b(seekBar2, "binding.seek");
        seekBar2.setProgress((int) ((currentPosition * 100.0f) / duration));
        TextView textView = bVar.f71435y;
        i.b(textView, "binding.position");
        textView.setText(j.g(currentPosition));
        TextView textView2 = bVar.f71427q;
        i.b(textView2, "binding.duration");
        textView2.setText(j.g(duration));
        TextView textView3 = bVar.D;
        i.b(textView3, "binding.time");
        textView3.setText(j.d(new Date()));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    @NotNull
    public RemoteImageView getCoverImageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543505549")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("543505549", new Object[]{this});
        }
        RemoteImageViewExt remoteImageViewExt = this.f26355l.f71426p;
        i.b(remoteImageViewExt, "binding.coverImage");
        return remoteImageViewExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxVideoPlayerControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
        vc0.b bVarA = vc0.b.a(LayoutInflater.from(getContext()), this);
        i.b(bVarA, "TxVideoPlayerControllerB…rom(context), this, true)");
        this.f26355l = bVarA;
        bVarA.f71414d.setOnClickListener(this);
        bVarA.f71411a.setOnClickListener(this);
        bVarA.A.setOnClickListener(this);
        bVarA.f71434x.setOnClickListener(this);
        bVarA.f71429s.setOnClickListener(this);
        bVarA.f71422l.setOnClickListener(this);
        bVarA.f71433w.setOnClickListener(this);
        bVarA.f71436z.setOnClickListener(this);
        bVarA.C.setOnClickListener(this);
        setOnClickListener(this);
        bVarA.B.setOnSeekBarChangeListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxVideoPlayerControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.g(context, "context");
        vc0.b bVarA = vc0.b.a(LayoutInflater.from(getContext()), this);
        i.b(bVarA, "TxVideoPlayerControllerB…rom(context), this, true)");
        this.f26355l = bVarA;
        bVarA.f71414d.setOnClickListener(this);
        bVarA.f71411a.setOnClickListener(this);
        bVarA.A.setOnClickListener(this);
        bVarA.f71434x.setOnClickListener(this);
        bVarA.f71429s.setOnClickListener(this);
        bVarA.f71422l.setOnClickListener(this);
        bVarA.f71433w.setOnClickListener(this);
        bVarA.f71436z.setOnClickListener(this);
        bVarA.C.setOnClickListener(this);
        setOnClickListener(this);
        bVarA.B.setOnSeekBarChangeListener(this);
    }
}
