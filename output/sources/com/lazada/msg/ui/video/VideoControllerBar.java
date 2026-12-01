package com.lazada.msg.ui.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VideoControllerBar extends LinearLayout implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ImageView f48236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final TextView f48237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f48238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final SeekBar f48239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f48240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f48241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f48242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public b f48243h;

    public class a implements SeekBar.OnSeekBarChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f48244a = false;

        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i12, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811770479")) {
                iSurgeon.surgeon$dispatch("1811770479", new Object[]{this, seekBar, Integer.valueOf(i12), Boolean.valueOf(z12)});
            } else if (z12) {
                long j12 = (long) ((i12 / 100.0f) * VideoControllerBar.this.f48241f);
                VideoControllerBar videoControllerBar = VideoControllerBar.this;
                videoControllerBar.c(j12, videoControllerBar.f48241f, true);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "441116445")) {
                iSurgeon.surgeon$dispatch("441116445", new Object[]{this, seekBar});
                return;
            }
            VideoControllerBar videoControllerBar = VideoControllerBar.this;
            if (videoControllerBar.f48242g) {
                videoControllerBar.e();
                this.f48244a = true;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1683839489")) {
                iSurgeon.surgeon$dispatch("-1683839489", new Object[]{this, seekBar});
                return;
            }
            if (this.f48244a) {
                VideoControllerBar videoControllerBar = VideoControllerBar.this;
                if (!videoControllerBar.f48242g) {
                    videoControllerBar.d();
                }
            }
            this.f48244a = false;
        }
    }

    public interface b {
    }

    public VideoControllerBar(Context context) {
        this(context, null);
    }

    public final String a(long j12) {
        Locale locale;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049432641")) {
            return (String) iSurgeon.surgeon$dispatch("1049432641", new Object[]{this, Long.valueOf(j12)});
        }
        StringBuilder sb2 = new StringBuilder();
        long j13 = j12 / 1000;
        int i12 = 0;
        do {
            if (i12 > 0) {
                sb2.insert(0, Constants.Symbol.COLON);
            }
            locale = Locale.ENGLISH;
            sb2.insert(0, String.format(locale, "%02d", Long.valueOf(j13 % 60)));
            j13 /= 60;
            i12++;
        } while (j13 != 0);
        if (i12 < 2) {
            sb2.insert(0, Constants.Symbol.COLON);
            sb2.insert(0, String.format(locale, "%02d", 0));
        }
        return sb2.toString();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687005453")) {
            iSurgeon.surgeon$dispatch("-687005453", new Object[]{this});
            return;
        }
        ImageView imageView = this.f48236a;
        if (imageView != null) {
            if (this.f48242g) {
                imageView.setImageResource(2131232500);
            } else {
                imageView.setImageResource(2131232501);
            }
        }
    }

    public final void c(long j12, long j13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829298873")) {
            iSurgeon.surgeon$dispatch("1829298873", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Boolean.valueOf(z12)});
            return;
        }
        if (j12 != this.f48240e) {
            TextView textView = this.f48237b;
            if (textView != null) {
                textView.setText(a(j12));
            }
            this.f48240e = j12;
        }
        if (this.f48241f != j13) {
            TextView textView2 = this.f48238c;
            if (textView2 != null) {
                textView2.setText(a(j13));
            }
            this.f48241f = j13;
        }
        if (z12) {
            b bVar = this.f48243h;
            if (bVar != null) {
                ((com.lazada.msg.ui.video.a) bVar).E2((int) j12);
                return;
            }
            return;
        }
        SeekBar seekBar = this.f48239d;
        if (seekBar != null) {
            if (j13 == 0) {
                seekBar.setProgress(0);
            } else {
                seekBar.setProgress((int) ((j12 * 100) / j13));
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334148720")) {
            iSurgeon.surgeon$dispatch("334148720", new Object[]{this});
            return;
        }
        startPlay();
        b bVar = this.f48243h;
        if (bVar != null) {
            ((com.lazada.msg.ui.video.a) bVar).F2();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1220847558")) {
            iSurgeon.surgeon$dispatch("-1220847558", new Object[]{this});
            return;
        }
        stopPlay();
        b bVar = this.f48243h;
        if (bVar != null) {
            ((com.lazada.msg.ui.video.a) bVar).G2();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77417249")) {
            iSurgeon.surgeon$dispatch("77417249", new Object[]{this, view});
        } else if (view.getId() == 2131364328) {
            if (this.f48242g) {
                e();
            } else {
                d();
            }
        }
    }

    public void setCallback(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742270854")) {
            iSurgeon.surgeon$dispatch("-742270854", new Object[]{this, bVar});
        } else {
            this.f48243h = bVar;
        }
    }

    public void setDuration(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905298432")) {
            iSurgeon.surgeon$dispatch("1905298432", new Object[]{this, Long.valueOf(j12)});
        } else {
            c(0L, j12, false);
        }
    }

    public void setPosition(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420149995")) {
            iSurgeon.surgeon$dispatch("-420149995", new Object[]{this, Long.valueOf(j12)});
        } else {
            c(j12, this.f48241f, false);
        }
    }

    public void startPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480058852")) {
            iSurgeon.surgeon$dispatch("480058852", new Object[]{this});
        } else {
            this.f48242g = true;
            b();
        }
    }

    public void stopPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495729702")) {
            iSurgeon.surgeon$dispatch("-495729702", new Object[]{this});
        } else {
            this.f48242g = false;
            b();
        }
    }

    public VideoControllerBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoControllerBar(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f48240e = -1L;
        this.f48241f = -1L;
        LayoutInflater.from(context).inflate(2131560983, this);
        ImageView imageView = (ImageView) findViewById(2131364328);
        this.f48236a = imageView;
        SeekBar seekBar = (SeekBar) findViewById(2131365358);
        this.f48239d = seekBar;
        this.f48237b = (TextView) findViewById(2131367731);
        this.f48238c = (TextView) findViewById(2131367314);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new a());
        }
    }
}
