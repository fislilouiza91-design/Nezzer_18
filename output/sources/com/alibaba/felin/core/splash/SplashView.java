package com.alibaba.felin.core.splash;

import android.R;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SplashView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f12177h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f12178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f12181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f12182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f12183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GradientDrawable f12184g;
    TextView skipButton;
    ImageView splashImageView;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SplashView splashView = SplashView.this;
            if (splashView.f12178a.intValue() == 0) {
                SplashView.access$100(splashView, false);
            } else {
                splashView.setDuration(splashView.f12178a = Integer.valueOf(splashView.f12178a.intValue() - 1));
                splashView.f12182e.postDelayed(splashView.f12183f, 1000L);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SplashView.access$100(SplashView.this, true);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String unused = SplashView.this.f12179b;
            throw null;
        }
    }

    public interface d {
    }

    public SplashView(Activity activity) {
        super(activity);
        this.f12178a = 6;
        this.f12179b = null;
        this.f12180c = true;
        this.f12181d = null;
        this.f12182e = new Handler();
        this.f12183f = new a();
        this.f12184g = new GradientDrawable();
        this.f12181d = activity;
        initComponents();
    }

    public static void access$100(SplashView splashView, boolean z12) {
        splashView.f12182e.removeCallbacks(splashView.f12183f);
        ViewGroup viewGroup = (ViewGroup) splashView.getParent();
        if (viewGroup != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(splashView, "scale", 0.0f, 0.5f).setDuration(600L);
            duration.start();
            duration.addUpdateListener(new com.alibaba.felin.core.splash.a(splashView));
            duration.addListener(new com.alibaba.felin.core.splash.b(splashView, viewGroup));
        }
    }

    public static void access$600(SplashView splashView) {
        Activity activity = splashView.f12181d;
        activity.getWindow().clearFlags(1024);
        if (activity instanceof AppCompatActivity) {
            ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
            if (supportActionBar == null || !splashView.f12180c) {
                return;
            }
            supportActionBar.show();
            return;
        }
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null || !splashView.f12180c) {
            return;
        }
        actionBar.show();
    }

    public static void access$800(Bitmap bitmap, String str) throws IOException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str)));
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public static boolean isFileExist(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    private void setActUrl(String str) {
        this.f12179b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(Integer num) {
        this.f12178a = num;
        this.skipButton.setText(String.format("跳过\n%d s", num));
    }

    private void setImage(Bitmap bitmap) {
        this.splashImageView.setImageBitmap(bitmap);
    }

    private void setImgUrl(String str) {
    }

    private void setOnSplashImageClickListener(@Nullable d dVar) {
        if (dVar == null) {
            return;
        }
        this.splashImageView.setOnClickListener(new c());
    }

    public static void showSplashView(@NonNull Activity activity, @Nullable Integer num, @Nullable Integer num2, @Nullable d dVar) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            throw new IllegalStateException("You should call showSplashView() after setContentView() in Activity instance");
        }
        f12177h = activity.getFilesDir().getAbsolutePath().toString() + "/splash_img.jpg";
        SplashView splashView = new SplashView(activity);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        splashView.setOnSplashImageClickListener(dVar);
        if (num != null) {
            splashView.setDuration(num);
        }
        Bitmap bitmapDecodeResource = null;
        if (!TextUtils.isEmpty(activity.getSharedPreferences("splash", 0).getString("splash_img_url", null)) && isFileExist(f12177h)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(f12177h);
            SharedPreferences sharedPreferences = activity.getSharedPreferences("splash", 0);
            splashView.setImgUrl(sharedPreferences.getString("splash_img_url", null));
            splashView.setActUrl(sharedPreferences.getString("splash_act_url", null));
            bitmapDecodeResource = bitmapDecodeFile;
        } else if (num2 != null) {
            bitmapDecodeResource = BitmapFactory.decodeResource(activity.getResources(), num2.intValue());
        }
        if (bitmapDecodeResource == null) {
            return;
        }
        splashView.setImage(bitmapDecodeResource);
        activity.getWindow().setFlags(1024, 1024);
        if (activity instanceof AppCompatActivity) {
            ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setShowHideAnimationEnabled(false);
                splashView.f12180c = supportActionBar.isShowing();
                supportActionBar.hide();
            }
        } else {
            android.app.ActionBar actionBar = activity.getActionBar();
            if (actionBar != null) {
                splashView.f12180c = actionBar.isShowing();
                actionBar.hide();
            }
        }
        viewGroup.addView(splashView, layoutParams);
    }

    public static void simpleShowSplashView(@NonNull Activity activity) {
        showSplashView(activity, null, null, null);
    }

    public static void updateSplashData(@NonNull Activity activity, @NonNull String str, @Nullable String str2) {
        f12177h = activity.getFilesDir().getAbsolutePath().toString() + "/splash_img.jpg";
        SharedPreferences.Editor editorEdit = activity.getSharedPreferences("splash", 0).edit();
        editorEdit.putString("splash_img_url", str);
        editorEdit.putString("splash_act_url", str2);
        editorEdit.apply();
        new Thread(new com.alibaba.felin.core.splash.c(str, 0)).start();
    }

    public void initComponents() {
        GradientDrawable gradientDrawable = this.f12184g;
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#66333333"));
        Activity activity = this.f12181d;
        ImageView imageView = new ImageView(activity);
        this.splashImageView = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.splashImageView.setBackgroundColor(activity.getResources().getColor(R.color.white));
        addView(this.splashImageView, new FrameLayout.LayoutParams(-1, -1));
        this.splashImageView.setClickable(true);
        this.skipButton = new TextView(activity);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, activity.getResources().getDisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension);
        layoutParams.gravity = 85;
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, activity.getResources().getDisplayMetrics());
        layoutParams.setMargins(0, 0, iApplyDimension2, iApplyDimension2 * 10);
        this.skipButton.setGravity(17);
        this.skipButton.setTextColor(activity.getResources().getColor(R.color.white));
        this.skipButton.setBackgroundDrawable(gradientDrawable);
        this.skipButton.setTextSize(1, 10.0f);
        addView(this.skipButton, layoutParams);
        this.skipButton.setOnClickListener(new b());
        setDuration(this.f12178a);
        this.f12182e.postDelayed(this.f12183f, 1000L);
    }

    public SplashView(Activity activity, AttributeSet attributeSet) {
        super(activity, attributeSet);
        this.f12178a = 6;
        this.f12179b = null;
        this.f12180c = true;
        this.f12181d = null;
        this.f12182e = new Handler();
        this.f12183f = new a();
        this.f12184g = new GradientDrawable();
        this.f12181d = activity;
        initComponents();
    }

    public SplashView(Activity activity, AttributeSet attributeSet, int i12) {
        super(activity, attributeSet, i12);
        this.f12178a = 6;
        this.f12179b = null;
        this.f12180c = true;
        this.f12181d = null;
        this.f12182e = new Handler();
        this.f12183f = new a();
        this.f12184g = new GradientDrawable();
        this.f12181d = activity;
        initComponents();
    }

    @TargetApi(21)
    public SplashView(Activity activity, AttributeSet attributeSet, int i12, int i13) {
        super(activity, attributeSet, i12, i13);
        this.f12178a = 6;
        this.f12179b = null;
        this.f12180c = true;
        this.f12181d = null;
        this.f12182e = new Handler();
        this.f12183f = new a();
        this.f12184g = new GradientDrawable();
        this.f12181d = activity;
        initComponents();
    }
}
