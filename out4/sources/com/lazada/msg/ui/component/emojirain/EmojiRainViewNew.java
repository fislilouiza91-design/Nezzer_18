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
    public volatile boolean a;
    public Matrix b;
    public ArrayList c;
    public List<Bitmap> d;
    public final Context e;
    public int f;
    public int g;
    public boolean h;
    Paint paint;
    Random random;
    SurfaceHolder surfaceHolder;

    public class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public float e;
        public Bitmap f;
        public float g;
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
                this.a = false;
                canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            }
        } catch (Exception e) {
            e.printStackTrace();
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
        this.b = new Matrix();
        this.random = new Random();
        this.c = new ArrayList();
        this.b = new Matrix();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464012385")) {
            iSurgeon.surgeon$dispatch("-1464012385", new Object[]{this});
            return;
        }
        this.c.clear();
        for (int i = 0; i < 20; i++) {
            a aVar = new a();
            List<Bitmap> list = this.d;
            if (list != null && !list.isEmpty()) {
                int iNextInt = this.random.nextInt(this.d.size());
                if (iNextInt >= this.d.size()) {
                    iNextInt = this.d.size() - 1;
                }
                aVar.f = this.d.get(iNextInt).copy(Bitmap.Config.ARGB_4444, true);
            }
            aVar.a = this.random.nextInt(this.f - 200) + 100;
            aVar.b = -this.random.nextInt(this.g);
            aVar.c = this.random.nextInt(16) - 8;
            aVar.d = DisplayUtil.dip2px(4.0f);
            aVar.e = 2.0f;
            aVar.g = this.random.nextInt(30) - 15;
            this.c.add(aVar);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389655357")) {
            iSurgeon.surgeon$dispatch("-1389655357", new Object[]{this});
            return;
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f = displayMetrics.widthPixels;
        this.g = displayMetrics.heightPixels;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653543862")) {
            iSurgeon.surgeon$dispatch("-1653543862", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (a aVar : this.c) {
            if (!aVar.f.isRecycled()) {
                aVar.f.recycle();
            }
        }
        this.c.clear();
    }

    public boolean isRunForeground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352811025")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1352811025", new Object[]{this})).booleanValue();
        }
        Context context = this.e;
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
        while (this.a) {
            try {
                try {
                    canvasLockCanvas = this.surfaceHolder.lockCanvas();
                    if (canvasLockCanvas != null) {
                        canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        boolean z = false;
                        for (int i = 0; i < this.c.size(); i++) {
                            this.b.reset();
                            ((a) this.c.get(i)).a += ((a) this.c.get(i)).c;
                            ((a) this.c.get(i)).b += ((a) this.c.get(i)).d;
                            if (((a) this.c.get(i)).b <= this.g) {
                                z = true;
                            }
                            this.b.setScale(((a) this.c.get(i)).e, ((a) this.c.get(i)).e);
                            this.b.postRotate(((a) this.c.get(i)).g);
                            this.b.postTranslate(((a) this.c.get(i)).a, ((a) this.c.get(i)).b);
                            canvasLockCanvas.drawBitmap(((a) this.c.get(i)).f, this.b, this.paint);
                        }
                        if (!z) {
                            this.a = false;
                            e();
                        }
                    }
                    if (canvasLockCanvas != null) {
                        this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (canvasLockCanvas != null) {
                        this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (canvasLockCanvas != null) {
                    this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                }
                throw th;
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
            this.d = list;
            this.a = true;
            a();
            this.a = true;
            new Thread(this).start();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018098129")) {
            iSurgeon.surgeon$dispatch("2018098129", new Object[]{this, surfaceHolder, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088599262")) {
            iSurgeon.surgeon$dispatch("2088599262", new Object[]{this, surfaceHolder});
        } else if (this.h) {
            this.h = false;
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
            this.a = false;
        }
    }

    public EmojiRainViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmojiRainViewNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.paint = new Paint();
        this.random = new Random();
        this.h = true;
        this.e = context;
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
