package com.aliexpress.module.dispute.view;

import android.app.Activity;
import android.content.Intent;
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
import android.widget.TextView;
import android.widget.Toast;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.service.utils.NetWorkUtil;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AEFullScreenPlayVideoActivity extends Activity implements View.OnClickListener {
    public static final String PUBLISH_IS_FROM_RECORD = "isFromRecord";
    public static final String PUBLISH_TEMP_JPEG_PATH = "tempJpegPath";
    public static final String PUBLISH_TEMP_VIDEO_PATH = "tempVideoPath";
    public static final int REQUEST_PREVIEW_FULLSCREEN_VIDEO = 103;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceView f29931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SurfaceHolder f29932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaPlayer f29933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f29934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f29935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f29936f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f29938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f29939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f29940j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29937g = false;
    public boolean isFromRecord = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f29941k = new a();

    public class a implements SurfaceHolder.Callback {
        public a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i12, int i13, int i14) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity = AEFullScreenPlayVideoActivity.this;
            aEFullScreenPlayVideoActivity.f29932b = surfaceHolder;
            AEFullScreenPlayVideoActivity.access$100(aEFullScreenPlayVideoActivity);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity = AEFullScreenPlayVideoActivity.this;
            aEFullScreenPlayVideoActivity.f29932b = null;
            AEFullScreenPlayVideoActivity.access$200(aEFullScreenPlayVideoActivity);
        }
    }

    public static void access$100(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        aEFullScreenPlayVideoActivity.getClass();
        MediaPlayer mediaPlayer = new MediaPlayer();
        aEFullScreenPlayVideoActivity.f29933c = mediaPlayer;
        mediaPlayer.setAudioStreamType(3);
        aEFullScreenPlayVideoActivity.f29933c.setOnErrorListener(new nn0.e(aEFullScreenPlayVideoActivity));
        aEFullScreenPlayVideoActivity.f29933c.setOnCompletionListener(new nn0.f(aEFullScreenPlayVideoActivity));
        aEFullScreenPlayVideoActivity.f29933c.setOnVideoSizeChangedListener(new nn0.g(aEFullScreenPlayVideoActivity));
        aEFullScreenPlayVideoActivity.f29933c.setDisplay(aEFullScreenPlayVideoActivity.f29932b);
        try {
            aEFullScreenPlayVideoActivity.f29933c.setDataSource(aEFullScreenPlayVideoActivity.f29934d);
            aEFullScreenPlayVideoActivity.f29933c.prepare();
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (IllegalArgumentException e13) {
            e13.printStackTrace();
        } catch (IllegalStateException e14) {
            e14.printStackTrace();
        } catch (SecurityException e15) {
            e15.printStackTrace();
        }
        if (aEFullScreenPlayVideoActivity.f29935e == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(aEFullScreenPlayVideoActivity.getApplicationContext(), 2130772185);
            aEFullScreenPlayVideoActivity.f29935e = animationLoadAnimation;
            animationLoadAnimation.setAnimationListener(new nn0.h(aEFullScreenPlayVideoActivity));
        }
    }

    public static void access$200(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        MediaPlayer mediaPlayer = aEFullScreenPlayVideoActivity.f29933c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            aEFullScreenPlayVideoActivity.f29933c.release();
            aEFullScreenPlayVideoActivity.f29933c = null;
        }
        ImageView imageView = aEFullScreenPlayVideoActivity.f29936f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public static void access$400(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity, int i12, int i13) {
        aEFullScreenPlayVideoActivity.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        aEFullScreenPlayVideoActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f12 = i12;
        float f13 = displayMetrics.widthPixels / f12;
        float f14 = i13;
        float f15 = displayMetrics.heightPixels / f14;
        if (f13 == 0.0f || f15 == 0.0f) {
            return;
        }
        float fMax = Math.max(f13, f15);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aEFullScreenPlayVideoActivity.f29931a.getLayoutParams();
        layoutParams.gravity = 51;
        layoutParams.width = (int) (f12 * fMax);
        layoutParams.height = (int) (fMax * f14);
        layoutParams.setMargins(0, 0, 0, 0);
        aEFullScreenPlayVideoActivity.f29931a.setLayoutParams(layoutParams);
    }

    public final void a(ImageView imageView, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.gravity = 51;
        layoutParams.width = (int) (f12 * fMax);
        layoutParams.height = (int) (fMax * f14);
        layoutParams.setMargins(0, 0, 0, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageBitmap(bitmap);
    }

    public void finishVideo() {
        this.f29938h.setVisibility(0);
        this.f29936f.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MediaPlayer mediaPlayer;
        int id = view.getId();
        if (id == 2131364108 || id == 2131367839) {
            setResult(0, getIntent());
            finish();
            return;
        }
        if (id != 2131368108) {
            if (id == 2131364331) {
                if (this.f29937g || (mediaPlayer = this.f29933c) == null) {
                    Toast.makeText(this, getString(hn0.a.error_unknown), 0).show();
                    return;
                } else if (mediaPlayer.isPlaying()) {
                    pauseVideo();
                    return;
                } else {
                    startVideo();
                    return;
                }
            }
            return;
        }
        if (this.f29937g) {
            Toast.makeText(this, getString(hn0.a.error_unknown), 0).show();
            return;
        }
        MediaPlayer mediaPlayer2 = this.f29933c;
        if (mediaPlayer2 != null && mediaPlayer2.isPlaying()) {
            pauseVideo();
        }
        if (!NetWorkUtil.h(this)) {
            Toast.makeText(this, getString(R.string.no_network_tip), 1).show();
            return;
        }
        if (this.isFromRecord) {
            setResult(-1, getIntent());
        } else {
            Intent intent = new Intent("com.taobao.taorecorder.action.preview_action");
            intent.putExtra("videoPath", this.f29934d);
            intent.putExtra("coverPath", getIntent().getExtras().getString("coverPath"));
            l2.a.b(getApplicationContext()).d(intent);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(2131558563);
            SurfaceView surfaceView = (SurfaceView) findViewById(2131366607);
            this.f29931a = surfaceView;
            SurfaceHolder holder = surfaceView.getHolder();
            this.f29932b = holder;
            holder.addCallback(this.f29941k);
            this.f29932b.setType(3);
            new Handler();
            ((ImageView) findViewById(2131364108)).setOnClickListener(this);
            ImageView imageView = (ImageView) findViewById(2131364331);
            this.f29936f = imageView;
            imageView.setOnClickListener(this);
            TextView textView = (TextView) findViewById(2131367839);
            this.f29940j = textView;
            textView.setOnClickListener(this);
            ((TextView) findViewById(2131368108)).setOnClickListener(this);
            this.f29938h = (ImageView) findViewById(2131363925);
            Bundle extras = getIntent().getExtras();
            this.f29934d = extras.getString(PUBLISH_TEMP_VIDEO_PATH);
            boolean z12 = extras.getBoolean(PUBLISH_IS_FROM_RECORD, true);
            this.isFromRecord = z12;
            if (!z12) {
                this.f29940j.setVisibility(8);
            }
            if (TextUtils.isEmpty(this.f29934d)) {
                finish();
                return;
            }
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(this.f29934d, 1);
            this.f29939i = bitmapCreateVideoThumbnail;
            a(this.f29938h, bitmapCreateVideoThumbnail);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        MediaPlayer mediaPlayer = this.f29933c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f29933c.release();
            this.f29933c = null;
        }
        ImageView imageView = this.f29936f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        Bitmap bitmap = this.f29939i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f29939i.recycle();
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
        MediaPlayer mediaPlayer = this.f29933c;
        if (mediaPlayer == null || this.f29936f == null) {
            return;
        }
        mediaPlayer.pause();
        this.f29936f.setVisibility(0);
    }

    public void startVideo() {
        this.f29933c.start();
        this.f29936f.setVisibility(8);
        this.f29938h.setVisibility(8);
        this.f29936f.startAnimation(this.f29935e);
    }
}
