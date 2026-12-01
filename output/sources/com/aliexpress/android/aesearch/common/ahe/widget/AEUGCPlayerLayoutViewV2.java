package com.aliexpress.android.aesearch.common.ahe.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.widget.AEUGCPlayerLayoutViewV2;
import com.aliexpress.android.aesearch.common.ahe.widget.player.VideoPlayerLayout;
import com.aliexpress.android.aesearch.common.ahe.widget.player.d;
import com.aliexpress.android.aesearch.common.ahe.widget.player.e;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import kv1.a;
import ky.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEUGCPlayerLayoutViewV2 extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String VIEW_TAG = "dx_video_view_v2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f18699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f18700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f18701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f18702p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f18703q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f18704r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final VideoPlayerLayout f18705s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f18706t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinearLayout f18707u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f18708v;

    public AEUGCPlayerLayoutViewV2(Context context, String str, int i12, String str2, int i13, int i14, String str3, String str4, int i15, int i16, boolean z12) {
        super(context);
        this.f18689c = 0;
        this.f18690d = 1;
        this.f18691e = 1;
        this.f18692f = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
        this.f18693g = false;
        this.f18694h = false;
        this.f18695i = 0;
        this.f18696j = 0;
        this.f18697k = -1;
        this.f18698l = 2;
        this.f18699m = 3;
        this.f18700n = 4;
        this.f18701o = 5;
        this.f18702p = false;
        this.f18703q = new e();
        setTag("dx_video_view_v2");
        LayoutInflater.from(getContext()).inflate(2131558667, this);
        VideoPlayerLayout videoPlayerLayout = (VideoPlayerLayout) findViewById(2131365434);
        this.f18705s = videoPlayerLayout;
        videoPlayerLayout.setBizCode("AE-SEARCH-VIDEO-LIST");
        this.f18706t = (TextView) findViewById(2131367507);
        this.f18708v = (TextView) findViewById(2131368130);
        this.f18707u = (LinearLayout) findViewById(2131364785);
        setAttr(str, i12, str2, i13, i14, str3, str4, i15, i16, z12);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918550440")) {
            iSurgeon.surgeon$dispatch("1918550440", new Object[]{this});
            return;
        }
        boolean z12 = !this.f18693g;
        VideoPlayerLayout videoPlayerLayout = this.f18705s;
        videoPlayerLayout.setMute(z12);
        videoPlayerLayout.setLoop(true);
    }

    public void activeItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870227363")) {
            iSurgeon.surgeon$dispatch("-870227363", new Object[]{this});
            return;
        }
        if (b()) {
            this.f18702p = false;
            return;
        }
        this.f18702p = true;
        b.c(new a() { // from class: lx.a
            @Override // kv1.a
            public final Object invoke() {
                String str = AEUGCPlayerLayoutViewV2.VIEW_TAG;
                StringBuilder sb2 = new StringBuilder("activeItem lowPlayUrl=");
                AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = this.f61517a;
                sb2.append(aEUGCPlayerLayoutViewV2.f18688b);
                sb2.append(", playable=");
                sb2.append(aEUGCPlayerLayoutViewV2.playable());
                sb2.append(", soundEnabled=");
                sb2.append(aEUGCPlayerLayoutViewV2.f18693g);
                return sb2.toString();
            }
        });
        this.f18705s.start(this.f18688b, this.f18695i);
        a();
    }

    public final boolean b() {
        VideoPlayerLayout videoPlayerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008758365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2008758365", new Object[]{this})).booleanValue();
        }
        return getVisibility() == 8 || (videoPlayerLayout = this.f18705s) == null || videoPlayerLayout.getVisibility() == 8;
    }

    public void disableItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784489767")) {
            iSurgeon.surgeon$dispatch("-784489767", new Object[]{this});
        } else {
            this.f18702p = false;
            this.f18705s.stop();
        }
    }

    public String getCoverUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1153376006") ? (String) iSurgeon.surgeon$dispatch("-1153376006", new Object[]{this}) : this.f18687a;
    }

    public d getPlaybackHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "100507312") ? (d) iSurgeon.surgeon$dispatch("100507312", new Object[]{this}) : this.f18704r;
    }

    public e getPlaybackSessionTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "165899568") ? (e) iSurgeon.surgeon$dispatch("165899568", new Object[]{this}) : this.f18703q;
    }

    public boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272110196")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1272110196", new Object[]{this})).booleanValue();
        }
        return !b() && this.f18705s.isPlaying() && this.f18702p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678925928")) {
            iSurgeon.surgeon$dispatch("1678925928", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        d playbackHost = getPlaybackHost();
        if (playbackHost == null || b()) {
            return;
        }
        playbackHost.c(this);
    }

    public void onBuffering(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793887869")) {
            iSurgeon.surgeon$dispatch("-1793887869", new Object[]{this, Boolean.valueOf(z12)});
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925528971")) {
            iSurgeon.surgeon$dispatch("1925528971", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        pause();
        d dVar = this.f18704r;
        if (dVar != null) {
            dVar.b(this);
        }
    }

    public void onPlayRender() {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139460653")) {
            iSurgeon.surgeon$dispatch("1139460653", new Object[]{this});
            return;
        }
        if (b()) {
            return;
        }
        if ((this.f18694h || this.f18689c == 1) && (linearLayout = this.f18707u) != null) {
            linearLayout.setVisibility(8);
        }
    }

    public void onPlayStatusChanged(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519738494")) {
            iSurgeon.surgeon$dispatch("1519738494", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (b()) {
            return;
        }
        boolean z12 = this.f18702p;
        VideoPlayerLayout videoPlayerLayout = this.f18705s;
        if (!z12 && (i13 == this.f18698l || i13 == this.f18699m)) {
            videoPlayerLayout.pause();
        }
        if (i13 == 0 || i13 == this.f18700n || i13 == this.f18697k || i13 == this.f18701o) {
            boolean z13 = this.f18694h;
            LinearLayout linearLayout = this.f18707u;
            if (z13) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
            } else if (this.f18689c == 1 && linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            videoPlayerLayout.showCover();
        }
    }

    public boolean onProgressUpdate(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721713350")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("721713350", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).booleanValue();
        }
        if (b()) {
            return false;
        }
        this.f18695i = i12;
        TextView textView = this.f18706t;
        if (i13 > 0) {
            int i15 = i13 / 1000;
            textView.setText(String.format("%02d:%02d", Integer.valueOf(i15 / 60), Integer.valueOf(i15 % 60)));
        }
        if (!this.f18692f.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            textView.setVisibility(8);
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866694206")) {
            iSurgeon.surgeon$dispatch("-866694206", new Object[]{this, view, Integer.valueOf(i12)});
            return;
        }
        super.onVisibilityChanged(view, i12);
        if (view != this) {
            return;
        }
        d dVar = this.f18704r;
        if (i12 != 8) {
            if (dVar == null || !isAttachedToWindow()) {
                return;
            }
            dVar.c(this);
            return;
        }
        if (this.f18705s != null) {
            pause();
        }
        if (dVar != null) {
            dVar.b(this);
        }
    }

    public void pause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128888738")) {
            iSurgeon.surgeon$dispatch("-2128888738", new Object[]{this});
            return;
        }
        this.f18702p = false;
        this.f18705s.pause();
        boolean z12 = this.f18694h;
        LinearLayout linearLayout = this.f18707u;
        if (z12) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            if (this.f18689c != 1 || linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
        }
    }

    public boolean playable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725134636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1725134636", new Object[]{this})).booleanValue();
        }
        return (b() || this.f18688b == null) ? false : true;
    }

    public void setAttr(String str, int i12, String str2, int i13, int i14, String str3, String str4, int i15, int i16, boolean z12) {
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214772194")) {
            iSurgeon.surgeon$dispatch("-214772194", new Object[]{this, str, Integer.valueOf(i12), str2, Integer.valueOf(i13), Integer.valueOf(i14), str3, str4, Integer.valueOf(i15), Integer.valueOf(i16), Boolean.valueOf(z12)});
            return;
        }
        if ((!TextUtils.equals(this.f18687a, str) || !TextUtils.equals(this.f18688b, str2)) && (dVar = this.f18704r) != null) {
            dVar.d(this);
        }
        this.f18687a = str;
        this.f18688b = str2;
        this.f18690d = i13;
        this.f18691e = i14;
        TextUtils.isEmpty(str3);
        if (!TextUtils.isEmpty(str4)) {
            this.f18692f = str4;
        }
        this.f18693g = z12;
        this.f18696j = i15;
        this.f18689c = i16;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-516785690")) {
            iSurgeon2.surgeon$dispatch("-516785690", new Object[]{this});
            return;
        }
        if (!this.f18692f.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            this.f18706t.setVisibility(8);
        }
        int i17 = this.f18689c;
        VideoPlayerLayout videoPlayerLayout = this.f18705s;
        if (i17 != 0 && i17 == 1) {
            videoPlayerLayout.setVideoType(true, "");
            videoPlayerLayout.setNeedCache(false);
        }
        if (b()) {
            return;
        }
        if (this.f18696j == 1) {
            videoPlayerLayout.setRadio(this.f18690d, this.f18691e, 1);
        } else {
            videoPlayerLayout.setRadio(this.f18690d, this.f18691e, 2);
        }
        a();
        videoPlayerLayout.loadCover(this.f18687a);
    }

    public void setPlaybackHost(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585322084")) {
            iSurgeon.surgeon$dispatch("1585322084", new Object[]{this, dVar});
            return;
        }
        d dVar2 = this.f18704r;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null && isAttachedToWindow()) {
            dVar2.b(this);
        }
        this.f18704r = dVar;
        if (dVar == null || !isAttachedToWindow() || b()) {
            return;
        }
        dVar.c(this);
    }

    public void setSmallVideoIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948030063")) {
            iSurgeon.surgeon$dispatch("1948030063", new Object[]{this, str});
            return;
        }
        this.f18694h = true;
        LinearLayout linearLayout = this.f18707u;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.f18708v;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
