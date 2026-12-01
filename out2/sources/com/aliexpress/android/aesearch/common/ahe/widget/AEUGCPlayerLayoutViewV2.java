package com.aliexpress.android.aesearch.common.ahe.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.ahe.widget.AEUGCPlayerLayoutViewV2;
import com.aliexpress.android.aesearch.common.ahe.widget.player.VideoPlayerLayout;
import com.aliexpress.android.aesearch.common.ahe.widget.player.d;
import com.aliexpress.android.aesearch.common.ahe.widget.player.e;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kv1.a;
import ky.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEUGCPlayerLayoutViewV2 extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String VIEW_TAG = "dx_video_view_v2";
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public String f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public boolean p;
    public final e q;
    public d r;
    public final VideoPlayerLayout s;
    public final TextView t;
    public final LinearLayout u;
    public final TextView v;

    public AEUGCPlayerLayoutViewV2(Context context, String str, int i, String str2, int i2, int i3, String str3, String str4, int i4, int i5, boolean z) {
        super(context);
        this.c = 0;
        this.d = 1;
        this.e = 1;
        this.f = "true";
        this.g = false;
        this.h = false;
        this.i = 0;
        this.j = 0;
        this.k = -1;
        this.l = 2;
        this.m = 3;
        this.n = 4;
        this.o = 5;
        this.p = false;
        this.q = new e();
        setTag("dx_video_view_v2");
        LayoutInflater.from(getContext()).inflate(2131558667, this);
        VideoPlayerLayout videoPlayerLayout = (VideoPlayerLayout) findViewById(2131365434);
        this.s = videoPlayerLayout;
        videoPlayerLayout.setBizCode("AE-SEARCH-VIDEO-LIST");
        this.t = (TextView) findViewById(2131367507);
        this.v = (TextView) findViewById(2131368130);
        this.u = (LinearLayout) findViewById(2131364785);
        setAttr(str, i, str2, i2, i3, str3, str4, i4, i5, z);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918550440")) {
            iSurgeon.surgeon$dispatch("1918550440", new Object[]{this});
            return;
        }
        boolean z = !this.g;
        VideoPlayerLayout videoPlayerLayout = this.s;
        videoPlayerLayout.setMute(z);
        videoPlayerLayout.setLoop(true);
    }

    public void activeItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870227363")) {
            iSurgeon.surgeon$dispatch("-870227363", new Object[]{this});
            return;
        }
        if (b()) {
            this.p = false;
            return;
        }
        this.p = true;
        b.c(new a() { // from class: lx.a
            public final Object invoke() {
                String str = AEUGCPlayerLayoutViewV2.VIEW_TAG;
                StringBuilder sb = new StringBuilder("activeItem lowPlayUrl=");
                AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = this.a;
                sb.append(aEUGCPlayerLayoutViewV2.b);
                sb.append(", playable=");
                sb.append(aEUGCPlayerLayoutViewV2.playable());
                sb.append(", soundEnabled=");
                sb.append(aEUGCPlayerLayoutViewV2.g);
                return sb.toString();
            }
        });
        this.s.start(this.b, this.i);
        a();
    }

    public final boolean b() {
        VideoPlayerLayout videoPlayerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008758365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2008758365", new Object[]{this})).booleanValue();
        }
        return getVisibility() == 8 || (videoPlayerLayout = this.s) == null || videoPlayerLayout.getVisibility() == 8;
    }

    public void disableItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784489767")) {
            iSurgeon.surgeon$dispatch("-784489767", new Object[]{this});
        } else {
            this.p = false;
            this.s.stop();
        }
    }

    public String getCoverUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1153376006") ? (String) iSurgeon.surgeon$dispatch("-1153376006", new Object[]{this}) : this.a;
    }

    public d getPlaybackHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "100507312") ? (d) iSurgeon.surgeon$dispatch("100507312", new Object[]{this}) : this.r;
    }

    public e getPlaybackSessionTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "165899568") ? (e) iSurgeon.surgeon$dispatch("165899568", new Object[]{this}) : this.q;
    }

    public boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272110196")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1272110196", new Object[]{this})).booleanValue();
        }
        return !b() && this.s.isPlaying() && this.p;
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

    public void onBuffering(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793887869")) {
            iSurgeon.surgeon$dispatch("-1793887869", new Object[]{this, Boolean.valueOf(z)});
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
        d dVar = this.r;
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
        if ((this.h || this.c == 1) && (linearLayout = this.u) != null) {
            linearLayout.setVisibility(8);
        }
    }

    public void onPlayStatusChanged(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519738494")) {
            iSurgeon.surgeon$dispatch("1519738494", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (b()) {
            return;
        }
        boolean z = this.p;
        VideoPlayerLayout videoPlayerLayout = this.s;
        if (!z && (i2 == this.l || i2 == this.m)) {
            videoPlayerLayout.pause();
        }
        if (i2 == 0 || i2 == this.n || i2 == this.k || i2 == this.o) {
            boolean z2 = this.h;
            LinearLayout linearLayout = this.u;
            if (z2) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
            } else if (this.c == 1 && linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            videoPlayerLayout.showCover();
        }
    }

    public boolean onProgressUpdate(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721713350")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("721713350", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).booleanValue();
        }
        if (b()) {
            return false;
        }
        this.i = i;
        TextView textView = this.t;
        if (i2 > 0) {
            int i4 = i2 / SecExceptionCode.SEC_ERROR_ATLAS_ENC;
            textView.setText(String.format("%02d:%02d", Integer.valueOf(i4 / 60), Integer.valueOf(i4 % 60)));
        }
        if (!this.f.equals("true")) {
            textView.setVisibility(8);
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866694206")) {
            iSurgeon.surgeon$dispatch("-866694206", new Object[]{this, view, Integer.valueOf(i)});
            return;
        }
        super.onVisibilityChanged(view, i);
        if (view != this) {
            return;
        }
        d dVar = this.r;
        if (i != 8) {
            if (dVar == null || !isAttachedToWindow()) {
                return;
            }
            dVar.c(this);
            return;
        }
        if (this.s != null) {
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
        this.p = false;
        this.s.pause();
        boolean z = this.h;
        LinearLayout linearLayout = this.u;
        if (z) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            if (this.c != 1 || linearLayout == null) {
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
        return (b() || this.b == null) ? false : true;
    }

    public void setAttr(String str, int i, String str2, int i2, int i3, String str3, String str4, int i4, int i5, boolean z) {
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214772194")) {
            iSurgeon.surgeon$dispatch("-214772194", new Object[]{this, str, Integer.valueOf(i), str2, Integer.valueOf(i2), Integer.valueOf(i3), str3, str4, Integer.valueOf(i4), Integer.valueOf(i5), Boolean.valueOf(z)});
            return;
        }
        if ((!TextUtils.equals(this.a, str) || !TextUtils.equals(this.b, str2)) && (dVar = this.r) != null) {
            dVar.d(this);
        }
        this.a = str;
        this.b = str2;
        this.d = i2;
        this.e = i3;
        TextUtils.isEmpty(str3);
        if (!TextUtils.isEmpty(str4)) {
            this.f = str4;
        }
        this.g = z;
        this.j = i4;
        this.c = i5;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-516785690")) {
            iSurgeon2.surgeon$dispatch("-516785690", new Object[]{this});
            return;
        }
        if (!this.f.equals("true")) {
            this.t.setVisibility(8);
        }
        int i6 = this.c;
        VideoPlayerLayout videoPlayerLayout = this.s;
        if (i6 != 0 && i6 == 1) {
            videoPlayerLayout.setVideoType(true, InitSecurityBridge.BLANK_STRING);
            videoPlayerLayout.setNeedCache(false);
        }
        if (b()) {
            return;
        }
        if (this.j == 1) {
            videoPlayerLayout.setRadio(this.d, this.e, 1);
        } else {
            videoPlayerLayout.setRadio(this.d, this.e, 2);
        }
        a();
        videoPlayerLayout.loadCover(this.a);
    }

    public void setPlaybackHost(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585322084")) {
            iSurgeon.surgeon$dispatch("1585322084", new Object[]{this, dVar});
            return;
        }
        d dVar2 = this.r;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null && isAttachedToWindow()) {
            dVar2.b(this);
        }
        this.r = dVar;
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
        this.h = true;
        LinearLayout linearLayout = this.u;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
