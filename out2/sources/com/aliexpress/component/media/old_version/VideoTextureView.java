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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VideoTextureView extends TextureView implements MediaController.MediaPlayerControl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public Uri b;
    public Map<String, String> c;
    public int d;
    public int e;
    public Surface f;
    public MediaPlayer g;
    public int h;
    public int i;
    public int j;
    public MediaController k;
    public MediaPlayer.OnCompletionListener l;
    public MediaPlayer.OnPreparedListener m;
    MediaPlayer.OnPreparedListener mPreparedListener;
    MediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    TextureView.SurfaceTextureListener mSurfaceTextureListener;
    public int n;
    public MediaPlayer.OnErrorListener o;
    public MediaPlayer.OnInfoListener p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final c w;
    public final d x;
    public final e y;
    public final f z;

    public class a implements MediaPlayer.OnVideoSizeChangedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2087796868")) {
                iSurgeon.surgeon$dispatch("2087796868", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            int videoWidth = mediaPlayer.getVideoWidth();
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.i = videoWidth;
            videoTextureView.j = mediaPlayer.getVideoHeight();
            if (videoTextureView.i == 0 || videoTextureView.j == 0) {
                return;
            }
            videoTextureView.getSurfaceTexture().setDefaultBufferSize(videoTextureView.i, videoTextureView.j);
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
            videoTextureView.d = 2;
            videoTextureView.r = videoTextureView.s = videoTextureView.t = true;
            if (videoTextureView.m != null) {
                videoTextureView.m.onPrepared(videoTextureView.g);
            }
            if (videoTextureView.k != null) {
                videoTextureView.k.setEnabled(true);
            }
            videoTextureView.i = mediaPlayer.getVideoWidth();
            videoTextureView.j = mediaPlayer.getVideoHeight();
            int i = videoTextureView.q;
            if (i != 0) {
                videoTextureView.seekTo(i);
            }
            if (videoTextureView.i == 0 || videoTextureView.j == 0) {
                if (videoTextureView.e == 3) {
                    videoTextureView.start();
                    return;
                }
                return;
            }
            videoTextureView.getSurfaceTexture().setDefaultBufferSize(videoTextureView.i, videoTextureView.j);
            if (videoTextureView.e == 3) {
                videoTextureView.start();
                if (videoTextureView.k != null) {
                    videoTextureView.k.show();
                    return;
                }
                return;
            }
            if (videoTextureView.isPlaying()) {
                return;
            }
            if ((i != 0 || videoTextureView.getCurrentPosition() > 0) && videoTextureView.k != null) {
                videoTextureView.k.show(0);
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
            videoTextureView.d = 5;
            videoTextureView.e = 5;
            if (videoTextureView.k != null) {
                videoTextureView.k.hide();
            }
            if (videoTextureView.l != null) {
                videoTextureView.l.onCompletion(videoTextureView.g);
            }
        }
    }

    public class d implements MediaPlayer.OnInfoListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "233432385")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("233432385", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            if (videoTextureView.p != null) {
                videoTextureView.p.onInfo(mediaPlayer, i, i2);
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
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1355606357")) {
                    iSurgeon.surgeon$dispatch("1355606357", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                    return;
                }
                e eVar = e.this;
                if (VideoTextureView.this.l != null) {
                    VideoTextureView.this.l.onCompletion(VideoTextureView.this.g);
                }
            }
        }

        public e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1810638944")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1810638944", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            String unused = videoTextureView.a;
            videoTextureView.d = -1;
            videoTextureView.e = -1;
            if (videoTextureView.k != null) {
                videoTextureView.k.hide();
            }
            if ((videoTextureView.o == null || !videoTextureView.o.onError(videoTextureView.g, i, i2)) && videoTextureView.getWindowToken() != null) {
                videoTextureView.getContext().getResources();
                new AlertDialog.Builder(videoTextureView.getContext()).setMessage(i == 200 ? R.string.VideoView_error_text_invalid_progressive_playback : R.string.VideoView_error_text_unknown).setPositiveButton(R.string.VideoView_error_button, new a()).setCancelable(false).show();
            }
            return true;
        }
    }

    public class f implements MediaPlayer.OnBufferingUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712830875")) {
                iSurgeon.surgeon$dispatch("-1712830875", new Object[]{this, mediaPlayer, Integer.valueOf(i)});
            } else {
                VideoTextureView.this.n = i;
            }
        }
    }

    public class g implements TextureView.SurfaceTextureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-998796971")) {
                iSurgeon.surgeon$dispatch("-998796971", new Object[]{this, surfaceTexture, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            Surface surface = new Surface(surfaceTexture);
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f = surface;
            videoTextureView.d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1731038601")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1731038601", new Object[]{this, surfaceTexture})).booleanValue();
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            if (videoTextureView.f != null) {
                videoTextureView.f.release();
                videoTextureView.f = null;
            }
            if (videoTextureView.k != null) {
                videoTextureView.k.hide();
            }
            videoTextureView.e(true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798045697")) {
                iSurgeon.surgeon$dispatch("-798045697", new Object[]{this, surfaceTexture, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            VideoTextureView videoTextureView = VideoTextureView.this;
            boolean z = videoTextureView.e == 3;
            boolean z2 = i > 0 && i2 > 0;
            if (videoTextureView.g != null && z && z2) {
                if (videoTextureView.q != 0) {
                    videoTextureView.seekTo(videoTextureView.q);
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
        this.a = "TextureVideoView";
        this.d = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.mSizeChangedListener = new a();
        this.mPreparedListener = new b();
        this.w = new c();
        this.x = new d();
        this.y = new e();
        this.z = new f();
        this.mSurfaceTextureListener = new g();
        b();
    }

    public final void a() {
        MediaController mediaController;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187144664")) {
            iSurgeon.surgeon$dispatch("-1187144664", new Object[]{this});
        } else {
            if (this.g == null || (mediaController = this.k) == null) {
                return;
            }
            mediaController.setMediaPlayer(this);
            this.k.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
            this.k.setEnabled(c());
        }
    }

    public void adaptVideoSize(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535246899")) {
            iSurgeon.surgeon$dispatch("-535246899", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            if (this.i == i || this.j == i2) {
                return;
            }
            this.i = i;
            this.j = i2;
            requestLayout();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850360045")) {
            iSurgeon.surgeon$dispatch("-850360045", new Object[]{this});
            return;
        }
        this.i = 0;
        this.j = 0;
        setSurfaceTextureListener(this.mSurfaceTextureListener);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.d = 0;
        this.e = 0;
    }

    public final boolean c() {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147497024")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1147497024", new Object[]{this})).booleanValue();
        }
        return (this.g == null || (i = this.d) == -1 || i == 0 || i == 1) ? false : true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564389573") ? ((Boolean) iSurgeon.surgeon$dispatch("564389573", new Object[]{this})).booleanValue() : this.r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932463652") ? ((Boolean) iSurgeon.surgeon$dispatch("-932463652", new Object[]{this})).booleanValue() : this.s;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1165246802") ? ((Boolean) iSurgeon.surgeon$dispatch("-1165246802", new Object[]{this})).booleanValue() : this.t;
    }

    public final void d() {
        e eVar = this.y;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418182478")) {
            iSurgeon.surgeon$dispatch("-418182478", new Object[]{this});
            return;
        }
        if (this.b == null || this.f == null) {
            return;
        }
        e(false);
        if (!this.u) {
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.g = mediaPlayer;
            int i = this.h;
            if (i != 0) {
                mediaPlayer.setAudioSessionId(i);
            } else {
                this.h = mediaPlayer.getAudioSessionId();
            }
            this.g.setOnPreparedListener(this.mPreparedListener);
            this.g.setOnVideoSizeChangedListener(this.mSizeChangedListener);
            this.g.setOnCompletionListener(this.w);
            this.g.setOnErrorListener(eVar);
            this.g.setOnInfoListener(this.x);
            this.g.setOnBufferingUpdateListener(this.z);
            this.n = 0;
            this.g.setDataSource(getContext().getApplicationContext(), this.b, this.c);
            this.g.setSurface(this.f);
            if (this.u) {
                this.g.setVolume(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            if (this.v) {
                this.g.setLooping(true);
            }
            this.g.setAudioStreamType(3);
            this.g.setScreenOnWhilePlaying(true);
            this.g.prepareAsync();
            this.d = 1;
            a();
        } catch (IOException unused) {
            Objects.toString(this.b);
            this.d = -1;
            this.e = -1;
            eVar.onError(this.g, 1, 0);
        } catch (IllegalArgumentException unused2) {
            Objects.toString(this.b);
            this.d = -1;
            this.e = -1;
            eVar.onError(this.g, 1, 0);
        } catch (Exception unused3) {
            Objects.toString(this.b);
            this.d = -1;
            this.e = -1;
            eVar.onError(this.g, 1, 0);
        }
    }

    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81132440")) {
            iSurgeon.surgeon$dispatch("81132440", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.g.release();
            this.g = null;
            this.d = 0;
            if (z) {
                this.e = 0;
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
            if (this.k.isShowing()) {
                this.k.hide();
            } else {
                this.k.show();
            }
        } catch (Exception e2) {
            e2.toString();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867942171")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-867942171", new Object[]{this})).intValue();
        }
        if (this.h == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.h = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.h;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958997158")) {
            return ((Integer) iSurgeon.surgeon$dispatch("958997158", new Object[]{this})).intValue();
        }
        if (this.g != null) {
            return this.n;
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
            return this.g.getCurrentPosition();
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
            return this.g.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320612995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("320612995", new Object[]{this})).booleanValue();
        }
        return c() && this.g.isPlaying();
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
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300331010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-300331010", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4 && i != 24 && i != 25 && i != 164 && i != 82 && i != 5 && i != 6) {
            z = true;
        }
        if (c() && z && this.k != null) {
            if (i == 79 || i == 85) {
                if (this.g.isPlaying()) {
                    pause();
                    this.k.show();
                } else {
                    start();
                    this.k.hide();
                }
                return true;
            }
            if (i == 126) {
                if (!this.g.isPlaying()) {
                    start();
                    this.k.hide();
                }
                return true;
            }
            if (i == 86 || i == 127) {
                if (this.g.isPlaying()) {
                    pause();
                    this.k.show();
                }
                return true;
            }
            f();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798990116")) {
            iSurgeon.surgeon$dispatch("1798990116", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        float rotation = getRotation();
        if (rotation == 90.0f || rotation == 270.0f) {
            i2 = i;
            i = i2;
        }
        int defaultSize = View.getDefaultSize(this.i, i);
        int defaultSize2 = View.getDefaultSize(this.j, i2);
        if (this.i > 0 && this.j > 0) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i4 = this.i;
                int i5 = i4 * size2;
                int i6 = this.j;
                if (i5 < size * i6) {
                    defaultSize = (i4 * size2) / i6;
                } else {
                    if (i4 * size2 > size * i6) {
                        defaultSize2 = (i6 * size) / i4;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else if (mode == 1073741824) {
                int i7 = (this.j * size) / this.i;
                if (mode2 != Integer.MIN_VALUE || i7 <= size2) {
                    defaultSize2 = i7;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i3 = (this.i * size2) / this.j;
                    if (mode == Integer.MIN_VALUE && i3 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i8 = this.i;
                    int i9 = this.j;
                    if (mode2 != Integer.MIN_VALUE || i9 <= size2) {
                        i3 = i8;
                        size2 = i9;
                    } else {
                        i3 = (size2 * i8) / i9;
                    }
                    if (mode == Integer.MIN_VALUE && i3 > size) {
                        defaultSize2 = (i9 * size) / i8;
                        defaultSize = size;
                    }
                }
                defaultSize = i3;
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
        if (c() && this.k != null) {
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
        if (c() && this.k != null) {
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
        if (c() && this.g.isPlaying()) {
            this.g.pause();
            this.d = 4;
        }
        this.e = 4;
    }

    public int resolveAdjustedSize(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890450949") ? ((Integer) iSurgeon.surgeon$dispatch("-1890450949", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : View.getDefaultSize(i, i2);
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
    public void seekTo(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765766033")) {
            iSurgeon.surgeon$dispatch("-1765766033", new Object[]{this, Integer.valueOf(i)});
        } else if (!c()) {
            this.q = i;
        } else {
            this.g.seekTo(i);
            this.q = 0;
        }
    }

    public VideoTextureView setLooping(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931591674")) {
            return (VideoTextureView) iSurgeon.surgeon$dispatch("931591674", new Object[]{this, Boolean.valueOf(z)});
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
        }
        this.v = z;
        return this;
    }

    public void setMediaController(MediaController mediaController) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712447395")) {
            iSurgeon.surgeon$dispatch("712447395", new Object[]{this, mediaController});
            return;
        }
        MediaController mediaController2 = this.k;
        if (mediaController2 != null) {
            mediaController2.hide();
        }
        this.k = mediaController;
        a();
    }

    public VideoTextureView setMute(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115068157")) {
            return (VideoTextureView) iSurgeon.surgeon$dispatch("115068157", new Object[]{this, Boolean.valueOf(z)});
        }
        this.u = z;
        return this;
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880025896")) {
            iSurgeon.surgeon$dispatch("1880025896", new Object[]{this, onCompletionListener});
        } else {
            this.l = onCompletionListener;
        }
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100772478")) {
            iSurgeon.surgeon$dispatch("-100772478", new Object[]{this, onErrorListener});
        } else {
            this.o = onErrorListener;
        }
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594080956")) {
            iSurgeon.surgeon$dispatch("-594080956", new Object[]{this, onInfoListener});
        } else {
            this.p = onInfoListener;
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933280294")) {
            iSurgeon.surgeon$dispatch("933280294", new Object[]{this, onPreparedListener});
        } else {
            this.m = onPreparedListener;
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
            this.g.start();
            this.d = 3;
        }
        this.e = 3;
    }

    public void stopPlayback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627639850")) {
            iSurgeon.surgeon$dispatch("627639850", new Object[]{this});
            return;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.g.release();
            this.g = null;
            this.d = 0;
            this.e = 0;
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
        this.b = uri;
        this.c = map;
        this.q = 0;
        d();
        requestLayout();
        invalidate();
    }

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        b();
    }

    public VideoTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = "TextureVideoView";
        this.d = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.mSizeChangedListener = new a();
        this.mPreparedListener = new b();
        this.w = new c();
        this.x = new d();
        this.y = new e();
        this.z = new f();
        this.mSurfaceTextureListener = new g();
        b();
    }
}
