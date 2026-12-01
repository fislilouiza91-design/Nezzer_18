package com.lazada.msg.ui.component.emojirain;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.g0;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.message.opensdk.util.DisplayUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EmojiRainViewNew extends SurfaceView implements SurfaceHolder.Callback, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f47806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f47807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f47808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Bitmap> f47809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f47810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47813h;
    Paint paint;
    Random random;
    SurfaceHolder surfaceHolder;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47817d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f47818e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f47819f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f47820g;
    }

    public EmojiRainViewNew(Context context) {
        this(context, null);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284818548")) {
            iSurgeon.surgeon$dispatch("-284818548", new Object[]{this});
            return;
        }
        Canvas canvasLockCanvas = null;
        try {
            canvasLockCanvas = this.surfaceHolder.lockCanvas();
            if (canvasLockCanvas != null) {
                this.f47806a = false;
                canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        } finally {
            if (canvasLockCanvas != null) {
                this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239180375")) {
            iSurgeon.surgeon$dispatch("-1239180375", new Object[]{this});
            return;
        }
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.paint.setFilterBitmap(true);
        this.paint.setDither(true);
        this.f47807b = new Matrix();
        this.random = new Random();
        this.f47808c = new ArrayList();
        this.f47807b = new Matrix();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464012385")) {
            iSurgeon.surgeon$dispatch("-1464012385", new Object[]{this});
            return;
        }
        this.f47808c.clear();
        for (int i12 = 0; i12 < 20; i12++) {
            a aVar = new a();
            List<Bitmap> list = this.f47809d;
            if (list != null && !list.isEmpty()) {
                int iNextInt = this.random.nextInt(this.f47809d.size());
                if (iNextInt >= this.f47809d.size()) {
                    iNextInt = this.f47809d.size() - 1;
                }
                aVar.f47819f = this.f47809d.get(iNextInt).copy(Bitmap.Config.ARGB_4444, true);
            }
            aVar.f47814a = this.random.nextInt(this.f47811f - 200) + 100;
            aVar.f47815b = -this.random.nextInt(this.f47812g);
            aVar.f47816c = this.random.nextInt(16) - 8;
            aVar.f47817d = DisplayUtil.dip2px(4.0f);
            aVar.f47818e = 2.0f;
            aVar.f47820g = this.random.nextInt(30) - 15;
            this.f47808c.add(aVar);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389655357")) {
            iSurgeon.surgeon$dispatch("-1389655357", new Object[]{this});
            return;
        }
        WindowManager windowManager = (WindowManager) this.f47810e.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f47811f = displayMetrics.widthPixels;
        this.f47812g = displayMetrics.heightPixels;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653543862")) {
            iSurgeon.surgeon$dispatch("-1653543862", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.f47808c;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (a aVar : this.f47808c) {
            if (!aVar.f47819f.isRecycled()) {
                aVar.f47819f.recycle();
            }
        }
        this.f47808c.clear();
    }

    public boolean isRunForeground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352811025")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1352811025", new Object[]{this})).booleanValue();
        }
        Context context = this.f47810e;
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        String packageName = context.getApplicationContext().getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501324102")) {
            iSurgeon.surgeon$dispatch("501324102", new Object[]{this});
            return;
        }
        c();
        Canvas canvasLockCanvas = null;
        while (this.f47806a) {
            try {
                try {
                    canvasLockCanvas = this.surfaceHolder.lockCanvas();
                    if (canvasLockCanvas != null) {
                        canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        boolean z12 = false;
                        for (int i12 = 0; i12 < this.f47808c.size(); i12++) {
                            this.f47807b.reset();
                            ((a) this.f47808c.get(i12)).f47814a += ((a) this.f47808c.get(i12)).f47816c;
                            ((a) this.f47808c.get(i12)).f47815b += ((a) this.f47808c.get(i12)).f47817d;
                            if (((a) this.f47808c.get(i12)).f47815b <= this.f47812g) {
                                z12 = true;
                            }
                            this.f47807b.setScale(((a) this.f47808c.get(i12)).f47818e, ((a) this.f47808c.get(i12)).f47818e);
                            this.f47807b.postRotate(((a) this.f47808c.get(i12)).f47820g);
                            this.f47807b.postTranslate(((a) this.f47808c.get(i12)).f47814a, ((a) this.f47808c.get(i12)).f47815b);
                            canvasLockCanvas.drawBitmap(((a) this.f47808c.get(i12)).f47819f, this.f47807b, this.paint);
                        }
                        if (!z12) {
                            this.f47806a = false;
                            e();
                        }
                    }
                    if (canvasLockCanvas != null) {
                        this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    if (canvasLockCanvas != null) {
                        this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                        return;
                    }
                    return;
                }
            } catch (Throwable th2) {
                if (canvasLockCanvas != null) {
                    this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                }
                throw th2;
            }
        }
    }

    public void startAnim(List<Bitmap> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959800529")) {
            iSurgeon.surgeon$dispatch("-1959800529", new Object[]{this, list});
            return;
        }
        if (isRunForeground() && g0.b()) {
            setVisibility(0);
            this.f47809d = list;
            this.f47806a = true;
            a();
            this.f47806a = true;
            new Thread(this).start();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018098129")) {
            iSurgeon.surgeon$dispatch("2018098129", new Object[]{this, surfaceHolder, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088599262")) {
            iSurgeon.surgeon$dispatch("2088599262", new Object[]{this, surfaceHolder});
        } else if (this.f47813h) {
            this.f47813h = false;
        } else {
            a();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264570035")) {
            iSurgeon.surgeon$dispatch("-1264570035", new Object[]{this, surfaceHolder});
        } else {
            this.f47806a = false;
        }
    }

    public EmojiRainViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmojiRainViewNew(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f47806a = true;
        this.paint = new Paint();
        this.random = new Random();
        this.f47813h = true;
        this.f47810e = context;
        try {
            SurfaceHolder holder = getHolder();
            this.surfaceHolder = holder;
            holder.addCallback(this);
            setZOrderOnTop(true);
            this.surfaceHolder.setFormat(-3);
            d();
            b();
            c();
        } catch (Exception unused) {
        }
    }
}
