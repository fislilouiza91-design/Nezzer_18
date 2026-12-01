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
import com.alibaba.fastjson.parser.JSONToken;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SplashView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f10068h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f10069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f10072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f10073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f10074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GradientDrawable f10075g;
    TextView skipButton;
    ImageView splashImageView;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SplashView splashView = SplashView.this;
            if (splashView.f10069a.intValue() == 0) {
                SplashView.access$100(splashView, false);
            } else {
                splashView.setDuration(splashView.f10069a = Integer.valueOf(splashView.f10069a.intValue() - 1));
                splashView.f10073e.postDelayed(splashView.f10074f, 1000L);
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
            String unused = SplashView.this.f10070b;
            throw null;
        }
    }

    public interface d {
    }

    public SplashView(Activity activity) {
        super(activity);
        this.f10069a = 6;
        this.f10070b = null;
        this.f10071c = true;
        this.f10072d = null;
        this.f10073e = new Handler();
        this.f10074f = new a();
        this.f10075g = new GradientDrawable();
        this.f10072d = activity;
        initComponents();
    }

    public static void access$100(SplashView splashView, boolean z10) {
        splashView.f10073e.removeCallbacks(splashView.f10074f);
        ViewGroup viewGroup = (ViewGroup) splashView.getParent();
        if (viewGroup != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(splashView, "scale", 0.0f, 0.5f).setDuration(600L);
            duration.start();
            duration.addUpdateListener(new com.alibaba.felin.core.splash.a(splashView));
            duration.addListener(new com.alibaba.felin.core.splash.b(splashView, viewGroup));
        }
    }

    public static void access$600(SplashView splashView) {
        Activity activity = splashView.f10072d;
        activity.getWindow().clearFlags(1024);
        if (activity instanceof AppCompatActivity) {
            ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
            if (supportActionBar == null || !splashView.f10071c) {
                return;
            }
            supportActionBar.show();
            return;
        }
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null || !splashView.f10071c) {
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
        this.f10070b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(Integer num) {
        this.f10069a = num;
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
        f10068h = activity.getFilesDir().getAbsolutePath().toString() + "/splash_img.jpg";
        SplashView splashView = new SplashView(activity);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        splashView.setOnSplashImageClickListener(dVar);
        if (num != null) {
            splashView.setDuration(num);
        }
        Bitmap bitmapDecodeResource = null;
        if (!TextUtils.isEmpty(activity.getSharedPreferences("splash", 0).getString("splash_img_url", null)) && isFileExist(f10068h)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(f10068h);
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
                splashView.f10071c = supportActionBar.isShowing();
                supportActionBar.hide();
            }
        } else {
            android.app.ActionBar actionBar = activity.getActionBar();
            if (actionBar != null) {
                splashView.f10071c = actionBar.isShowing();
                actionBar.hide();
            }
        }
        viewGroup.addView(splashView, layoutParams);
    }

    public static void simpleShowSplashView(@NonNull Activity activity) {
        showSplashView(activity, null, null, null);
    }

    public static void updateSplashData(@NonNull Activity activity, @NonNull String str, @Nullable String str2) {
        f10068h = activity.getFilesDir().getAbsolutePath().toString() + "/splash_img.jpg";
        SharedPreferences.Editor editorEdit = activity.getSharedPreferences("splash", 0).edit();
        editorEdit.putString("splash_img_url", str);
        editorEdit.putString("splash_act_url", str2);
        editorEdit.apply();
        new Thread(new com.alibaba.felin.core.splash.c(str, 0)).start();
    }

    public void initComponents() {
        GradientDrawable gradientDrawable = this.f10075g;
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#66333333"));
        Activity activity = this.f10072d;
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
        setDuration(this.f10069a);
        this.f10073e.postDelayed(this.f10074f, 1000L);
    }

    public SplashView(Activity activity, AttributeSet attributeSet) {
        super(activity, attributeSet);
        this.f10069a = 6;
        this.f10070b = null;
        this.f10071c = true;
        this.f10072d = null;
        this.f10073e = new Handler();
        this.f10074f = new a();
        this.f10075g = new GradientDrawable();
        this.f10072d = activity;
        initComponents();
    }

    public SplashView(Activity activity, AttributeSet attributeSet, int i10) {
        super(activity, attributeSet, i10);
        this.f10069a = 6;
        this.f10070b = null;
        this.f10071c = true;
        this.f10072d = null;
        this.f10073e = new Handler();
        this.f10074f = new a();
        this.f10075g = new GradientDrawable();
        this.f10072d = activity;
        initComponents();
    }

    @TargetApi(JSONToken.SET)
    public SplashView(Activity activity, AttributeSet attributeSet, int i10, int i11) {
        super(activity, attributeSet, i10, i11);
        this.f10069a = 6;
        this.f10070b = null;
        this.f10071c = true;
        this.f10072d = null;
        this.f10073e = new Handler();
        this.f10074f = new a();
        this.f10075g = new GradientDrawable();
        this.f10072d = activity;
        initComponents();
    }
}
