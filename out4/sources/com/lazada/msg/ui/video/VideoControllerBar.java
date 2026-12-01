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

    @Nullable
    public final ImageView a;

    @Nullable
    public final TextView b;

    @Nullable
    public final TextView c;

    @Nullable
    public final SeekBar d;
    public long e;
    public long f;
    public boolean g;

    @Nullable
    public b h;

    public class a implements SeekBar.OnSeekBarChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a = false;

        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811770479")) {
                iSurgeon.surgeon$dispatch("1811770479", new Object[]{this, seekBar, Integer.valueOf(i), Boolean.valueOf(z)});
            } else if (z) {
                long j = (long) ((i / 100.0f) * VideoControllerBar.this.f);
                VideoControllerBar videoControllerBar = VideoControllerBar.this;
                videoControllerBar.c(j, videoControllerBar.f, true);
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
            if (videoControllerBar.g) {
                videoControllerBar.e();
                this.a = true;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1683839489")) {
                iSurgeon.surgeon$dispatch("-1683839489", new Object[]{this, seekBar});
                return;
            }
            if (this.a) {
                VideoControllerBar videoControllerBar = VideoControllerBar.this;
                if (!videoControllerBar.g) {
                    videoControllerBar.d();
                }
            }
            this.a = false;
        }
    }

    public interface b {
    }

    public VideoControllerBar(Context context) {
        this(context, null);
    }

    public final String a(long j) {
        Locale locale;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049432641")) {
            return (String) iSurgeon.surgeon$dispatch("1049432641", new Object[]{this, Long.valueOf(j)});
        }
        StringBuilder sb = new StringBuilder();
        long j2 = j / 1000;
        int i = 0;
        do {
            if (i > 0) {
                sb.insert(0, Constants.Symbol.COLON);
            }
            locale = Locale.ENGLISH;
            sb.insert(0, String.format(locale, "%02d", Long.valueOf(j2 % 60)));
            j2 /= 60;
            i++;
        } while (j2 != 0);
        if (i < 2) {
            sb.insert(0, Constants.Symbol.COLON);
            sb.insert(0, String.format(locale, "%02d", 0));
        }
        return sb.toString();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687005453")) {
            iSurgeon.surgeon$dispatch("-687005453", new Object[]{this});
            return;
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            if (this.g) {
                imageView.setImageResource(2131232500);
            } else {
                imageView.setImageResource(2131232501);
            }
        }
    }

    public final void c(long j, long j2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829298873")) {
            iSurgeon.surgeon$dispatch("1829298873", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z)});
            return;
        }
        if (j != this.e) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(a(j));
            }
            this.e = j;
        }
        if (this.f != j2) {
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setText(a(j2));
            }
            this.f = j2;
        }
        if (z) {
            b bVar = this.h;
            if (bVar != null) {
                ((com.lazada.msg.ui.video.a) bVar).E2((int) j);
                return;
            }
            return;
        }
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            if (j2 == 0) {
                seekBar.setProgress(0);
            } else {
                seekBar.setProgress((int) ((j * 100) / j2));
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
        b bVar = this.h;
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
        b bVar = this.h;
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
            if (this.g) {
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
            this.h = bVar;
        }
    }

    public void setDuration(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905298432")) {
            iSurgeon.surgeon$dispatch("1905298432", new Object[]{this, Long.valueOf(j)});
        } else {
            c(0L, j, false);
        }
    }

    public void setPosition(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420149995")) {
            iSurgeon.surgeon$dispatch("-420149995", new Object[]{this, Long.valueOf(j)});
        } else {
            c(j, this.f, false);
        }
    }

    public void startPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480058852")) {
            iSurgeon.surgeon$dispatch("480058852", new Object[]{this});
        } else {
            this.g = true;
            b();
        }
    }

    public void stopPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495729702")) {
            iSurgeon.surgeon$dispatch("-495729702", new Object[]{this});
        } else {
            this.g = false;
            b();
        }
    }

    public VideoControllerBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoControllerBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = -1L;
        this.f = -1L;
        LayoutInflater.from(context).inflate(2131560983, this);
        ImageView imageView = (ImageView) findViewById(2131364328);
        this.a = imageView;
        SeekBar seekBar = (SeekBar) findViewById(2131365358);
        this.d = seekBar;
        this.b = (TextView) findViewById(2131367731);
        this.c = (TextView) findViewById(2131367314);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new a());
        }
    }
}
