package com.aliexpress.module.dispute.view;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.media.ThumbnailUtils;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AEFullScreenOnlyPlayVideoActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceView f29920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SurfaceHolder f29921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaPlayer f29922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f29923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f29924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f29925f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f29927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f29928i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29926g = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f29929j = new a();

    public class a implements SurfaceHolder.Callback {
        public a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i12, int i13, int i14) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity = AEFullScreenOnlyPlayVideoActivity.this;
            aEFullScreenOnlyPlayVideoActivity.f29921b = surfaceHolder;
            AEFullScreenOnlyPlayVideoActivity.access$100(aEFullScreenOnlyPlayVideoActivity);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity = AEFullScreenOnlyPlayVideoActivity.this;
            aEFullScreenOnlyPlayVideoActivity.f29921b = null;
            AEFullScreenOnlyPlayVideoActivity.access$200(aEFullScreenOnlyPlayVideoActivity);
        }
    }

    public static void access$100(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        aEFullScreenOnlyPlayVideoActivity.getClass();
        MediaPlayer mediaPlayer = new MediaPlayer();
        aEFullScreenOnlyPlayVideoActivity.f29922c = mediaPlayer;
        mediaPlayer.setAudioStreamType(3);
        aEFullScreenOnlyPlayVideoActivity.f29922c.setOnErrorListener(new nn0.a(aEFullScreenOnlyPlayVideoActivity));
        aEFullScreenOnlyPlayVideoActivity.f29922c.setOnCompletionListener(new nn0.b(aEFullScreenOnlyPlayVideoActivity));
        aEFullScreenOnlyPlayVideoActivity.f29922c.setOnVideoSizeChangedListener(new nn0.c(aEFullScreenOnlyPlayVideoActivity));
        aEFullScreenOnlyPlayVideoActivity.f29922c.setDisplay(aEFullScreenOnlyPlayVideoActivity.f29921b);
        try {
            aEFullScreenOnlyPlayVideoActivity.f29922c.setDataSource(aEFullScreenOnlyPlayVideoActivity.f29923d);
            aEFullScreenOnlyPlayVideoActivity.f29922c.prepare();
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (IllegalArgumentException e13) {
            e13.printStackTrace();
        } catch (IllegalStateException e14) {
            e14.printStackTrace();
        } catch (SecurityException e15) {
            e15.printStackTrace();
        }
        if (aEFullScreenOnlyPlayVideoActivity.f29924e == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(aEFullScreenOnlyPlayVideoActivity.getApplicationContext(), 2130772185);
            aEFullScreenOnlyPlayVideoActivity.f29924e = animationLoadAnimation;
            animationLoadAnimation.setAnimationListener(new nn0.d(aEFullScreenOnlyPlayVideoActivity));
        }
    }

    public static void access$200(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        MediaPlayer mediaPlayer = aEFullScreenOnlyPlayVideoActivity.f29922c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            aEFullScreenOnlyPlayVideoActivity.f29922c.release();
            aEFullScreenOnlyPlayVideoActivity.f29922c = null;
        }
        ImageView imageView = aEFullScreenOnlyPlayVideoActivity.f29925f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public static void access$400(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity, int i12, int i13) {
        aEFullScreenOnlyPlayVideoActivity.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        aEFullScreenOnlyPlayVideoActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f12 = i12;
        float f13 = displayMetrics.widthPixels / f12;
        float f14 = i13;
        float f15 = displayMetrics.heightPixels / f14;
        if (f13 == 0.0f || f15 == 0.0f) {
            return;
        }
        float fMax = Math.max(f13, f15);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aEFullScreenOnlyPlayVideoActivity.f29920a.getLayoutParams();
        layoutParams.gravity = 51;
        layoutParams.width = (int) (f12 * fMax);
        layoutParams.height = (int) (fMax * f14);
        layoutParams.setMargins(0, 0, 0, 0);
        aEFullScreenOnlyPlayVideoActivity.f29920a.setLayoutParams(layoutParams);
    }

    public void finishVideo() {
        this.f29927h.setVisibility(0);
        this.f29925f.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MediaPlayer mediaPlayer;
        int id = view.getId();
        if (id == 2131364108) {
            setResult(-1, getIntent());
            finish();
            return;
        }
        if (id != 2131364331) {
            if (id == 2131364191) {
                setResult(0, getIntent());
                finish();
                return;
            }
            return;
        }
        if (this.f29926g || (mediaPlayer = this.f29922c) == null) {
            Toast.makeText(this, getString(hn0.a.error_unknown), 0).show();
        } else if (mediaPlayer.isPlaying()) {
            pauseVideo();
        } else {
            startVideo();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558562);
        SurfaceView surfaceView = (SurfaceView) findViewById(2131366607);
        this.f29920a = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        this.f29921b = holder;
        holder.addCallback(this.f29929j);
        this.f29921b.setType(3);
        new Handler();
        ((ImageView) findViewById(2131364108)).setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(2131364331);
        this.f29925f = imageView;
        imageView.setOnClickListener(this);
        ((ImageView) findViewById(2131364191)).setOnClickListener(this);
        this.f29927h = (ImageView) findViewById(2131363925);
        try {
            this.f29923d = getIntent().getExtras().getString(AEFullScreenPlayVideoActivity.PUBLISH_TEMP_VIDEO_PATH);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (TextUtils.isEmpty(this.f29923d)) {
            finish();
            return;
        }
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(this.f29923d, 1);
        this.f29928i = bitmapCreateVideoThumbnail;
        if (bitmapCreateVideoThumbnail == null) {
            finish();
            return;
        }
        ImageView imageView2 = this.f29927h;
        int width = bitmapCreateVideoThumbnail.getWidth();
        int height = bitmapCreateVideoThumbnail.getHeight();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f12 = width;
        float f13 = displayMetrics.widthPixels / f12;
        float f14 = height;
        float f15 = displayMetrics.heightPixels / f14;
        if (f13 == 0.0f || f15 == 0.0f) {
            return;
        }
        float fMax = Math.max(f13, f15);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams.gravity = 51;
        layoutParams.width = (int) (f12 * fMax);
        layoutParams.height = (int) (fMax * f14);
        layoutParams.setMargins(0, 0, 0, 0);
        imageView2.setLayoutParams(layoutParams);
        imageView2.setImageBitmap(bitmapCreateVideoThumbnail);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        MediaPlayer mediaPlayer = this.f29922c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f29922c.release();
            this.f29922c = null;
        }
        ImageView imageView = this.f29925f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        Bitmap bitmap = this.f29928i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f29928i.recycle();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        return super.onKeyDown(i12, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public void pauseVideo() {
        MediaPlayer mediaPlayer = this.f29922c;
        if (mediaPlayer == null || this.f29925f == null) {
            return;
        }
        mediaPlayer.pause();
        this.f29925f.setVisibility(0);
    }

    public void startVideo() {
        this.f29922c.start();
        this.f29925f.setVisibility(8);
        this.f29927h.setVisibility(8);
        this.f29925f.startAnimation(this.f29924e);
    }
}
