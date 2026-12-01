package com.lazada.msg.ui.video;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a extends lm1.b implements VideoControllerBar.b, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public VideoView a;

    @Nullable
    public VideoControllerBar b;

    @Nullable
    public lp1.a c;

    @Nullable
    public ContentLoadingProgressBar d;

    @Nullable
    public b e = null;

    /* JADX INFO: renamed from: com.lazada.msg.ui.video.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0048a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC0048a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-959248748")) {
                iSurgeon.surgeon$dispatch("-959248748", new Object[]{this, view});
                return;
            }
            FragmentActivity activity = a.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public static class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<a> a;

        public b(a aVar) {
            super(Looper.getMainLooper());
            this.a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            VideoView videoView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1307476542")) {
                iSurgeon.surgeon$dispatch("1307476542", new Object[]{this, message});
                return;
            }
            a aVar = this.a.get();
            if (aVar != null && message.what == 1) {
                VideoControllerBar videoControllerBar = aVar.b;
                if (videoControllerBar != null && (videoView = aVar.a) != null) {
                    videoControllerBar.setPosition(videoView.getCurrentPosition());
                }
                sendMessageDelayed(Message.obtain(this, 1), 200L);
            }
        }
    }

    public final void E2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502363973")) {
            iSurgeon.surgeon$dispatch("502363973", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "372204870")) {
            iSurgeon2.surgeon$dispatch("372204870", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        VideoView videoView = this.a;
        if (videoView != null) {
            videoView.seekTo(i);
        }
    }

    public final void F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733581699")) {
            iSurgeon.surgeon$dispatch("1733581699", new Object[]{this});
        } else {
            I2();
        }
    }

    public final void G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316746149")) {
            iSurgeon.surgeon$dispatch("-316746149", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "254850443")) {
            iSurgeon2.surgeon$dispatch("254850443", new Object[]{this});
            return;
        }
        VideoView videoView = this.a;
        if (videoView != null && videoView.isPlaying() && this.a.canPause()) {
            this.a.pause();
        }
        L2();
    }

    public final void H2(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039177795")) {
            iSurgeon.surgeon$dispatch("-1039177795", new Object[]{this, str});
            return;
        }
        VideoView videoView = this.a;
        if (videoView != null) {
            try {
                videoView.setVideoPath(str);
            } catch (Exception e) {
                e.printStackTrace();
                onError(null, -1, -1);
            }
        }
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302586732")) {
            iSurgeon.surgeon$dispatch("302586732", new Object[]{this});
            return;
        }
        VideoView videoView = this.a;
        if (videoView != null && !videoView.isPlaying()) {
            this.a.start();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1193379682")) {
            iSurgeon2.surgeon$dispatch("1193379682", new Object[]{this});
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            Message.obtain(bVar, 1).sendToTarget();
        }
    }

    public final void J2(@NonNull lp1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331572242")) {
            iSurgeon.surgeon$dispatch("331572242", new Object[]{this, aVar});
        } else {
            this.c = aVar;
        }
    }

    public final void K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336007459")) {
            iSurgeon.surgeon$dispatch("336007459", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Toast.makeText((Context) activity, 2131888770, 1).show();
        }
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839638760")) {
            iSurgeon.surgeon$dispatch("-1839638760", new Object[]{this});
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
        }
    }

    public final void hideLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65181024")) {
            iSurgeon.surgeon$dispatch("-65181024", new Object[]{this});
            return;
        }
        ContentLoadingProgressBar contentLoadingProgressBar = this.d;
        if (contentLoadingProgressBar != null) {
            contentLoadingProgressBar.hide();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923073682")) {
            iSurgeon.surgeon$dispatch("923073682", new Object[]{this, mediaPlayer});
            return;
        }
        VideoControllerBar videoControllerBar = this.b;
        if (videoControllerBar != null) {
            videoControllerBar.stopPlay();
            this.b.setPosition(0L);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "372204870")) {
                iSurgeon2.surgeon$dispatch("372204870", new Object[]{this, 0});
            } else {
                VideoView videoView = this.a;
                if (videoView != null) {
                    videoView.seekTo(0);
                }
            }
        }
        L2();
    }

    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456520603")) {
            return (View) iSurgeon.surgeon$dispatch("-456520603", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.e = new b(this);
        View viewInflate = layoutInflater.inflate(2131559396, viewGroup, false);
        this.d = viewInflate.findViewById(2131362818);
        View viewFindViewById = viewInflate.findViewById(2131364108);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC0048a());
        }
        this.a = (VideoView) viewInflate.findViewById(2131368288);
        VideoControllerBar videoControllerBar = (VideoControllerBar) viewInflate.findViewById(2131368287);
        this.b = videoControllerBar;
        if (videoControllerBar != null) {
            videoControllerBar.setCallback(this);
        }
        VideoView videoView = this.a;
        if (videoView != null) {
            videoView.setOnPreparedListener(this);
            this.a.setOnCompletionListener(this);
            this.a.setOnErrorListener(this);
        }
        lp1.a aVar = this.c;
        if (aVar != null) {
            aVar.c();
        }
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454932698")) {
            iSurgeon.surgeon$dispatch("1454932698", new Object[]{this});
            return;
        }
        super.onDestroyView();
        L2();
        this.e = null;
        lp1.a aVar = this.c;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756380390")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-756380390", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        if (this.c == null) {
            return false;
        }
        VideoView videoView = this.a;
        if (videoView != null) {
            videoView.suspend();
        }
        this.c.b();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792273357")) {
            iSurgeon.surgeon$dispatch("-792273357", new Object[]{this, mediaPlayer});
            return;
        }
        hideLoading();
        I2();
        VideoControllerBar videoControllerBar = this.b;
        if (videoControllerBar != null) {
            videoControllerBar.setDuration(mediaPlayer.getDuration());
            this.b.startPlay();
        }
    }

    public final void showLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898399077")) {
            iSurgeon.surgeon$dispatch("-1898399077", new Object[]{this});
            return;
        }
        ContentLoadingProgressBar contentLoadingProgressBar = this.d;
        if (contentLoadingProgressBar != null) {
            contentLoadingProgressBar.show();
        }
    }
}
