package com.aliexpress.component.media.old_version;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.MediaController;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VideoTextureView extends TextureView implements MediaController.MediaPlayerControl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f26269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, String> f26270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Surface f26273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaPlayer f26274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaController f26278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediaPlayer.OnCompletionListener f26279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MediaPlayer.OnPreparedListener f26280m;
    MediaPlayer.OnPreparedListener mPreparedListener;
    MediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    TextureView.SurfaceTextureListener mSurfaceTextureListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MediaPlayer.OnErrorListener f26282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MediaPlayer.OnInfoListener f26283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f26287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26289v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f26290w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f26291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f26292y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f26293z;

    public class a implements MediaPlayer.OnVideoSizeChangedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2087796868")) {
                iSurgeon.surgeon$dispatch("2087796868", new Object[]{this, mediaPlayer, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            int videoWidth = mediaPlayer.getVideoWidth();
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f26276i = videoWidth;
            videoTextureView.f26277j = mediaPlayer.getVideoHeight();
            if (videoTextureView.f26276i == 0 || videoTextureView.f26277j == 0) {
                return;
            }
            videoTextureView.getSurfaceTexture().setDefaultBufferSize(videoTextureView.f26276i, videoTextureView.f26277j);
            videoTextureView.requestLayout();
        }
    }

    public class b implements MediaPlayer.OnPreparedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1472962710")) {
                iSurgeon.surgeon$dispatch("-1472962710", new Object[]{this, mediaPlayer});
                return;
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f26271d = 2;
            videoTextureView.f26285r = videoTextureView.f26286s = videoTextureView.f26287t = true;
            if (videoTextureView.f26280m != null) {
                videoTextureView.f26280m.onPrepared(videoTextureView.f26274g);
            }
            if (videoTextureView.f26278k != null) {
                videoTextureView.f26278k.setEnabled(true);
            }
            videoTextureView.f26276i = mediaPlayer.getVideoWidth();
            videoTextureView.f26277j = mediaPlayer.getVideoHeight();
            int i12 = videoTextureView.f26284q;
            if (i12 != 0) {
                videoTextureView.seekTo(i12);
            }
            if (videoTextureView.f26276i == 0 || videoTextureView.f26277j == 0) {
                if (videoTextureView.f26272e == 3) {
                    videoTextureView.start();
                    return;
                }
                return;
            }
            videoTextureView.getSurfaceTexture().setDefaultBufferSize(videoTextureView.f26276i, videoTextureView.f26277j);
            if (videoTextureView.f26272e == 3) {
                videoTextureView.start();
                if (videoTextureView.f26278k != null) {
                    videoTextureView.f26278k.show();
                    return;
                }
                return;
            }
            if (videoTextureView.isPlaying()) {
                return;
            }
            if ((i12 != 0 || videoTextureView.getCurrentPosition() > 0) && videoTextureView.f26278k != null) {
                videoTextureView.f26278k.show(0);
            }
        }
    }

    public class c implements MediaPlayer.OnCompletionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2085106038")) {
                iSurgeon.surgeon$dispatch("-2085106038", new Object[]{this, mediaPlayer});
                return;
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f26271d = 5;
            videoTextureView.f26272e = 5;
            if (videoTextureView.f26278k != null) {
                videoTextureView.f26278k.hide();
            }
            if (videoTextureView.f26279l != null) {
                videoTextureView.f26279l.onCompletion(videoTextureView.f26274g);
            }
        }
    }

    public class d implements MediaPlayer.OnInfoListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "233432385")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("233432385", new Object[]{this, mediaPlayer, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            if (videoTextureView.f26283p != null) {
                videoTextureView.f26283p.onInfo(mediaPlayer, i12, i13);
            }
            return true;
        }
    }

    public class e implements MediaPlayer.OnErrorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1355606357")) {
                    iSurgeon.surgeon$dispatch("1355606357", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
                    return;
                }
                e eVar = e.this;
                if (VideoTextureView.this.f26279l != null) {
                    VideoTextureView.this.f26279l.onCompletion(VideoTextureView.this.f26274g);
                }
            }
        }

        public e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1810638944")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1810638944", new Object[]{this, mediaPlayer, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            String unused = videoTextureView.f26268a;
            videoTextureView.f26271d = -1;
            videoTextureView.f26272e = -1;
            if (videoTextureView.f26278k != null) {
                videoTextureView.f26278k.hide();
            }
            if ((videoTextureView.f26282o == null || !videoTextureView.f26282o.onError(videoTextureView.f26274g, i12, i13)) && videoTextureView.getWindowToken() != null) {
                videoTextureView.getContext().getResources();
                new AlertDialog.Builder(videoTextureView.getContext()).setMessage(i12 == 200 ? R.string.VideoView_error_text_invalid_progressive_playback : R.string.VideoView_error_text_unknown).setPositiveButton(R.string.VideoView_error_button, new a()).setCancelable(false).show();
            }
            return true;
        }
    }

    public class f implements MediaPlayer.OnBufferingUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712830875")) {
                iSurgeon.surgeon$dispatch("-1712830875", new Object[]{this, mediaPlayer, Integer.valueOf(i12)});
            } else {
                VideoTextureView.this.f26281n = i12;
            }
        }
    }

    public class g implements TextureView.SurfaceTextureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-998796971")) {
                iSurgeon.surgeon$dispatch("-998796971", new Object[]{this, surfaceTexture, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            Surface surface = new Surface(surfaceTexture);
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f26273f = surface;
            videoTextureView.d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1731038601")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1731038601", new Object[]{this, surfaceTexture})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            if (videoTextureView.f26273f != null) {
                videoTextureView.f26273f.release();
                videoTextureView.f26273f = null;
            }
            if (videoTextureView.f26278k != null) {
                videoTextureView.f26278k.hide();
            }
            videoTextureView.e(true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798045697")) {
                iSurgeon.surgeon$dispatch("-798045697", new Object[]{this, surfaceTexture, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            boolean z12 = videoTextureView.f26272e == 3;
            boolean z13 = i12 > 0 && i13 > 0;
            if (videoTextureView.f26274g != null && z12 && z13) {
                if (videoTextureView.f26284q != 0) {
                    videoTextureView.seekTo(videoTextureView.f26284q);
                }
                videoTextureView.start();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-897604697")) {
                iSurgeon.surgeon$dispatch("-897604697", new Object[]{this, surfaceTexture});
            }
        }
    }

    public VideoTextureView(Context context) {
        super(context);
        this.f26268a = "TextureVideoView";
        this.f26271d = 0;
        this.f26272e = 0;
        this.f26273f = null;
        this.f26274g = null;
        this.mSizeChangedListener = new a();
        this.mPreparedListener = new b();
        this.f26290w = new c();
        this.f26291x = new d();
        this.f26292y = new e();
        this.f26293z = new f();
        this.mSurfaceTextureListener = new g();
        b();
    }

    public final void a() {
        MediaController mediaController;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187144664")) {
            iSurgeon.surgeon$dispatch("-1187144664", new Object[]{this});
        } else {
            if (this.f26274g == null || (mediaController = this.f26278k) == null) {
                return;
            }
            mediaController.setMediaPlayer(this);
            this.f26278k.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
            this.f26278k.setEnabled(c());
        }
    }

    public void adaptVideoSize(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535246899")) {
            iSurgeon.surgeon$dispatch("-535246899", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            if (this.f26276i == i12 || this.f26277j == i13) {
                return;
            }
            this.f26276i = i12;
            this.f26277j = i13;
            requestLayout();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850360045")) {
            iSurgeon.surgeon$dispatch("-850360045", new Object[]{this});
            return;
        }
        this.f26276i = 0;
        this.f26277j = 0;
        setSurfaceTextureListener(this.mSurfaceTextureListener);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f26271d = 0;
        this.f26272e = 0;
    }

    public final boolean c() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147497024")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1147497024", new Object[]{this})).booleanValue();
        }
        return (this.f26274g == null || (i12 = this.f26271d) == -1 || i12 == 0 || i12 == 1) ? false : true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564389573") ? ((Boolean) iSurgeon.surgeon$dispatch("564389573", new Object[]{this})).booleanValue() : this.f26285r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932463652") ? ((Boolean) iSurgeon.surgeon$dispatch("-932463652", new Object[]{this})).booleanValue() : this.f26286s;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1165246802") ? ((Boolean) iSurgeon.surgeon$dispatch("-1165246802", new Object[]{this})).booleanValue() : this.f26287t;
    }

    public final void d() {
        e eVar = this.f26292y;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418182478")) {
            iSurgeon.surgeon$dispatch("-418182478", new Object[]{this});
            return;
        }
        if (this.f26269b == null || this.f26273f == null) {
            return;
        }
        e(false);
        if (!this.f26288u) {
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f26274g = mediaPlayer;
            int i12 = this.f26275h;
            if (i12 != 0) {
                mediaPlayer.setAudioSessionId(i12);
            } else {
                this.f26275h = mediaPlayer.getAudioSessionId();
            }
            this.f26274g.setOnPreparedListener(this.mPreparedListener);
            this.f26274g.setOnVideoSizeChangedListener(this.mSizeChangedListener);
            this.f26274g.setOnCompletionListener(this.f26290w);
            this.f26274g.setOnErrorListener(eVar);
            this.f26274g.setOnInfoListener(this.f26291x);
            this.f26274g.setOnBufferingUpdateListener(this.f26293z);
            this.f26281n = 0;
            this.f26274g.setDataSource(getContext().getApplicationContext(), this.f26269b, this.f26270c);
            this.f26274g.setSurface(this.f26273f);
            if (this.f26288u) {
                this.f26274g.setVolume(0.0f, 0.0f);
            }
            if (this.f26289v) {
                this.f26274g.setLooping(true);
            }
            this.f26274g.setAudioStreamType(3);
            this.f26274g.setScreenOnWhilePlaying(true);
            this.f26274g.prepareAsync();
            this.f26271d = 1;
            a();
        } catch (IOException unused) {
            Objects.toString(this.f26269b);
            this.f26271d = -1;
            this.f26272e = -1;
            eVar.onError(this.f26274g, 1, 0);
        } catch (IllegalArgumentException unused2) {
            Objects.toString(this.f26269b);
            this.f26271d = -1;
            this.f26272e = -1;
            eVar.onError(this.f26274g, 1, 0);
        } catch (Exception unused3) {
            Objects.toString(this.f26269b);
            this.f26271d = -1;
            this.f26272e = -1;
            eVar.onError(this.f26274g, 1, 0);
        }
    }

    public final void e(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81132440")) {
            iSurgeon.surgeon$dispatch("81132440", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        MediaPlayer mediaPlayer = this.f26274g;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f26274g.release();
            this.f26274g = null;
            this.f26271d = 0;
            if (z12) {
                this.f26272e = 0;
            }
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323947221")) {
            iSurgeon.surgeon$dispatch("-1323947221", new Object[]{this});
            return;
        }
        try {
            if (this.f26278k.isShowing()) {
                this.f26278k.hide();
            } else {
                this.f26278k.show();
            }
        } catch (Exception e12) {
            e12.toString();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867942171")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-867942171", new Object[]{this})).intValue();
        }
        if (this.f26275h == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f26275h = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.f26275h;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958997158")) {
            return ((Integer) iSurgeon.surgeon$dispatch("958997158", new Object[]{this})).intValue();
        }
        if (this.f26274g != null) {
            return this.f26281n;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811554542")) {
            return ((Integer) iSurgeon.surgeon$dispatch("811554542", new Object[]{this})).intValue();
        }
        if (c()) {
            return this.f26274g.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859856436")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-859856436", new Object[]{this})).intValue();
        }
        if (c()) {
            return this.f26274g.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320612995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("320612995", new Object[]{this})).booleanValue();
        }
        return c() && this.f26274g.isPlaying();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233468446")) {
            iSurgeon.surgeon$dispatch("233468446", new Object[]{this, accessibilityEvent});
        } else {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(VideoTextureView.class.getName());
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682504528")) {
            iSurgeon.surgeon$dispatch("1682504528", new Object[]{this, accessibilityNodeInfo});
        } else {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(VideoTextureView.class.getName());
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300331010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-300331010", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 4 && i12 != 24 && i12 != 25 && i12 != 164 && i12 != 82 && i12 != 5 && i12 != 6) {
            z12 = true;
        }
        if (c() && z12 && this.f26278k != null) {
            if (i12 == 79 || i12 == 85) {
                if (this.f26274g.isPlaying()) {
                    pause();
                    this.f26278k.show();
                } else {
                    start();
                    this.f26278k.hide();
                }
                return true;
            }
            if (i12 == 126) {
                if (!this.f26274g.isPlaying()) {
                    start();
                    this.f26278k.hide();
                }
                return true;
            }
            if (i12 == 86 || i12 == 127) {
                if (this.f26274g.isPlaying()) {
                    pause();
                    this.f26278k.show();
                }
                return true;
            }
            f();
        }
        return super.onKeyDown(i12, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798990116")) {
            iSurgeon.surgeon$dispatch("1798990116", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        float rotation = getRotation();
        if (rotation == 90.0f || rotation == 270.0f) {
            i13 = i12;
            i12 = i13;
        }
        int defaultSize = View.getDefaultSize(this.f26276i, i12);
        int defaultSize2 = View.getDefaultSize(this.f26277j, i13);
        if (this.f26276i > 0 && this.f26277j > 0) {
            int mode = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            int mode2 = View.MeasureSpec.getMode(i13);
            int size2 = View.MeasureSpec.getSize(i13);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i15 = this.f26276i;
                int i16 = i15 * size2;
                int i17 = this.f26277j;
                if (i16 < size * i17) {
                    defaultSize = (i15 * size2) / i17;
                } else {
                    if (i15 * size2 > size * i17) {
                        defaultSize2 = (i17 * size) / i15;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else if (mode == 1073741824) {
                int i18 = (this.f26277j * size) / this.f26276i;
                if (mode2 != Integer.MIN_VALUE || i18 <= size2) {
                    defaultSize2 = i18;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i14 = (this.f26276i * size2) / this.f26277j;
                    if (mode == Integer.MIN_VALUE && i14 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i19 = this.f26276i;
                    int i22 = this.f26277j;
                    if (mode2 != Integer.MIN_VALUE || i22 <= size2) {
                        i14 = i19;
                        size2 = i22;
                    } else {
                        i14 = (size2 * i19) / i22;
                    }
                    if (mode == Integer.MIN_VALUE && i14 > size) {
                        defaultSize2 = (i22 * size) / i19;
                        defaultSize = size;
                    }
                }
                defaultSize = i14;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1429540678")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1429540678", new Object[]{this, motionEvent})).booleanValue();
        }
        if (c() && this.f26278k != null) {
            f();
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44275089")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("44275089", new Object[]{this, motionEvent})).booleanValue();
        }
        if (c() && this.f26278k != null) {
            f();
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096521235")) {
            iSurgeon.surgeon$dispatch("-1096521235", new Object[]{this});
            return;
        }
        if (c() && this.f26274g.isPlaying()) {
            this.f26274g.pause();
            this.f26271d = 4;
        }
        this.f26272e = 4;
    }

    public int resolveAdjustedSize(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890450949") ? ((Integer) iSurgeon.surgeon$dispatch("-1890450949", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue() : View.getDefaultSize(i12, i13);
    }

    public void resume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015366586")) {
            iSurgeon.surgeon$dispatch("2015366586", new Object[]{this});
        } else {
            d();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765766033")) {
            iSurgeon.surgeon$dispatch("-1765766033", new Object[]{this, Integer.valueOf(i12)});
        } else if (!c()) {
            this.f26284q = i12;
        } else {
            this.f26274g.seekTo(i12);
            this.f26284q = 0;
        }
    }

    public VideoTextureView setLooping(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931591674")) {
            return (VideoTextureView) iSurgeon.surgeon$dispatch("931591674", new Object[]{this, Boolean.valueOf(z12)});
        }
        MediaPlayer mediaPlayer = this.f26274g;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
        }
        this.f26289v = z12;
        return this;
    }

    public void setMediaController(MediaController mediaController) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712447395")) {
            iSurgeon.surgeon$dispatch("712447395", new Object[]{this, mediaController});
            return;
        }
        MediaController mediaController2 = this.f26278k;
        if (mediaController2 != null) {
            mediaController2.hide();
        }
        this.f26278k = mediaController;
        a();
    }

    public VideoTextureView setMute(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115068157")) {
            return (VideoTextureView) iSurgeon.surgeon$dispatch("115068157", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f26288u = z12;
        return this;
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880025896")) {
            iSurgeon.surgeon$dispatch("1880025896", new Object[]{this, onCompletionListener});
        } else {
            this.f26279l = onCompletionListener;
        }
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100772478")) {
            iSurgeon.surgeon$dispatch("-100772478", new Object[]{this, onErrorListener});
        } else {
            this.f26282o = onErrorListener;
        }
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594080956")) {
            iSurgeon.surgeon$dispatch("-594080956", new Object[]{this, onInfoListener});
        } else {
            this.f26283p = onInfoListener;
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933280294")) {
            iSurgeon.surgeon$dispatch("933280294", new Object[]{this, onPreparedListener});
        } else {
            this.f26280m = onPreparedListener;
        }
    }

    public void setVideoPath(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71556269")) {
            iSurgeon.surgeon$dispatch("-71556269", new Object[]{this, str});
        } else {
            setVideoURI(Uri.parse(str));
        }
    }

    public void setVideoURI(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087265399")) {
            iSurgeon.surgeon$dispatch("2087265399", new Object[]{this, uri});
        } else {
            setVideoURI(uri, null);
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053416447")) {
            iSurgeon.surgeon$dispatch("-1053416447", new Object[]{this});
            return;
        }
        if (c()) {
            this.f26274g.start();
            this.f26271d = 3;
        }
        this.f26272e = 3;
    }

    public void stopPlayback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627639850")) {
            iSurgeon.surgeon$dispatch("627639850", new Object[]{this});
            return;
        }
        MediaPlayer mediaPlayer = this.f26274g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f26274g.release();
            this.f26274g = null;
            this.f26271d = 0;
            this.f26272e = 0;
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public void suspend() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360646553")) {
            iSurgeon.surgeon$dispatch("-1360646553", new Object[]{this});
        } else {
            e(false);
        }
    }

    public void setVideoURI(Uri uri, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698014674")) {
            iSurgeon.surgeon$dispatch("-1698014674", new Object[]{this, uri, map});
            return;
        }
        this.f26269b = uri;
        this.f26270c = map;
        this.f26284q = 0;
        d();
        requestLayout();
        invalidate();
    }

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        b();
    }

    public VideoTextureView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26268a = "TextureVideoView";
        this.f26271d = 0;
        this.f26272e = 0;
        this.f26273f = null;
        this.f26274g = null;
        this.mSizeChangedListener = new a();
        this.mPreparedListener = new b();
        this.f26290w = new c();
        this.f26291x = new d();
        this.f26292y = new e();
        this.f26293z = new f();
        this.mSurfaceTextureListener = new g();
        b();
    }
}
