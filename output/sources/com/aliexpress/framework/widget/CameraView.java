package com.aliexpress.framework.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaScannerConnection;
import android.os.Environment;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.q;
import com.aliexpress.service.utils.l;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.tao.log.TLogConstant;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CameraView extends SurfaceView implements SurfaceHolder.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceHolder f27617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Point f27618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f27619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Camera f27620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Point f27621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final File f27627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f27628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f27629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f27630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f27631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f27632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f27633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final byte[] f27634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f27635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f27636t;

    public class a implements Camera.PictureCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public final void onPictureTaken(byte[] bArr, Camera camera) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1107386036")) {
                iSurgeon.surgeon$dispatch("1107386036", new Object[]{this, bArr, camera});
                return;
            }
            (bArr == null ? "empty" : Integer.valueOf(bArr.length)).toString();
            CameraView cameraView = CameraView.this;
            cameraView.f27632p = false;
            CameraView.access$100(cameraView, bArr);
        }
    }

    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1780771788")) {
                iSurgeon.surgeon$dispatch("1780771788", new Object[]{this});
            } else {
                CameraView.access$200(CameraView.this);
            }
        }
    }

    public class c implements Camera.AutoFocusCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f27639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f27640b;

        public c(float f12, float f13) {
            this.f27639a = f12;
            this.f27640b = f13;
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public final void onAutoFocus(boolean z12, Camera camera) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "200061796")) {
                iSurgeon.surgeon$dispatch("200061796", new Object[]{this, Boolean.valueOf(z12), camera});
                return;
            }
            CameraView cameraView = CameraView.this;
            if (cameraView.f27629m != null) {
                ((q) cameraView.f27629m).a((int) this.f27639a, (int) this.f27640b, z12);
                cameraView.f27636t.c();
            }
        }
    }

    public interface d {
    }

    public interface e {
    }

    public static class f implements SensorEventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SensorManager f27642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Sensor f27643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f27647f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f27648g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f27649h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final b f27650i;

        public f(Context context, b bVar) {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.f27642a = sensorManager;
            if (sensorManager != null) {
                this.f27643b = sensorManager.getDefaultSensor(1);
                this.f27650i = bVar;
            }
        }

        public final void a() {
            Sensor sensor;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1588344292")) {
                iSurgeon.surgeon$dispatch("1588344292", new Object[]{this});
                return;
            }
            if (this.f27650i == null || (sensor = this.f27643b) == null) {
                return;
            }
            this.f27648g = false;
            this.f27649h = 1;
            this.f27644c = 0;
            this.f27645d = 0;
            this.f27646e = 0;
            this.f27642a.registerListener(this, sensor, 3);
        }

        public final void b() {
            Sensor sensor;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "202580994")) {
                iSurgeon.surgeon$dispatch("202580994", new Object[]{this});
            } else {
                if (this.f27650i == null || (sensor = this.f27643b) == null) {
                    return;
                }
                this.f27642a.unregisterListener(this, sensor);
                this.f27648g = false;
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1456738738")) {
                iSurgeon.surgeon$dispatch("-1456738738", new Object[]{this});
            } else {
                this.f27648g = false;
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "128879438")) {
                iSurgeon.surgeon$dispatch("128879438", new Object[]{this, sensor, Integer.valueOf(i12)});
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1802701986")) {
                iSurgeon.surgeon$dispatch("1802701986", new Object[]{this, sensorEvent});
                return;
            }
            Sensor sensor = sensorEvent.sensor;
            if (sensor == null || this.f27648g || sensor.getType() != 1) {
                return;
            }
            float[] fArr = sensorEvent.values;
            int i12 = (int) fArr[0];
            int i13 = (int) fArr[1];
            int i14 = (int) fArr[2];
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iAbs = Math.abs(this.f27644c - i12);
            int iAbs2 = Math.abs(this.f27645d - i13);
            int iAbs3 = Math.abs(this.f27646e - i14);
            if (Math.sqrt((iAbs3 * iAbs3) + (iAbs2 * iAbs2) + (iAbs * iAbs)) > 1.4d) {
                this.f27649h = 2;
                this.f27647f = jCurrentTimeMillis;
            } else if (this.f27649h == 2 && jCurrentTimeMillis - this.f27647f > 500 && !this.f27648g) {
                this.f27648g = true;
                this.f27650i.a();
                this.f27649h = 1;
            }
            this.f27644c = i12;
            this.f27645d = i13;
            this.f27646e = i14;
        }
    }

    public CameraView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f27622f = 0;
        this.f27623g = 90;
        this.f27627k = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        this.f27628l = null;
        this.f27629m = null;
        this.f27630n = TLogConstant.TLOG_MODULE_OFF;
        this.f27631o = 0;
        this.f27632p = false;
        this.f27633q = false;
        this.f27634r = new byte[0];
        this.f27635s = new a();
        this.f27636t = new f(getContext(), new b());
        a(context);
    }

    public static void access$100(CameraView cameraView, byte[] bArr) {
        cameraView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1288900386")) {
            iSurgeon.surgeon$dispatch("1288900386", new Object[]{cameraView, bArr});
        } else {
            d61.e.b().a(new com.aliexpress.framework.widget.a(cameraView, bArr), new com.aliexpress.framework.widget.b(cameraView), true);
        }
    }

    public static void access$200(CameraView cameraView) {
        cameraView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435057123")) {
            iSurgeon.surgeon$dispatch("-435057123", new Object[]{cameraView});
        } else {
            if (cameraView.getResources() == null || cameraView.getResources().getDisplayMetrics() == null) {
                return;
            }
            DisplayMetrics displayMetrics = cameraView.getResources().getDisplayMetrics();
            cameraView.autofocus(displayMetrics.widthPixels / 2, displayMetrics.heightPixels / 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static String access$400(CameraView cameraView, byte[] bArr) {
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapCreateBitmap2;
        cameraView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995399333")) {
            return (String) iSurgeon.surgeon$dispatch("-1995399333", new Object[]{cameraView, bArr});
        }
        if (bArr == 0 || bArr.length == 0) {
            return null;
        }
        try {
            try {
                if (bArr.length > 1920000) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                } else {
                    bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
            } catch (OutOfMemoryError unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = 4;
                bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
            }
        } catch (OutOfMemoryError unused2) {
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inSampleSize = 2;
            bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options3);
        }
        ?? r6 = bArr;
        if (r6 == 0) {
            return null;
        }
        int i12 = cameraView.f27623g;
        ?? r12 = $surgeonFlag;
        if (InstrumentAPI.support(r12, "1611328644")) {
            bitmapCreateBitmap = (Bitmap) r12.surgeon$dispatch("1611328644", new Object[]{cameraView, r6, Integer.valueOf(i12)});
        } else {
            Matrix matrix = new Matrix();
            matrix.setRotate(i12, r6.getWidth(), r6.getHeight());
            try {
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) r6, 0, 0, r6.getWidth(), r6.getHeight(), matrix, false);
            } catch (OutOfMemoryError unused3) {
                bitmap = null;
            }
        }
        bitmap = bitmapCreateBitmap;
        if (bitmap == null) {
            return null;
        }
        if (cameraView.getFacing() == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2044778715")) {
                bitmapCreateBitmap2 = (Bitmap) iSurgeon2.surgeon$dispatch("2044778715", new Object[]{cameraView, bitmap, Float.valueOf(-1.0f), Float.valueOf(1.0f)});
            } else {
                Matrix matrix2 = new Matrix();
                matrix2.setScale(-1.0f, 1.0f);
                try {
                    bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                } catch (OutOfMemoryError unused4) {
                    bitmap = null;
                }
            }
            bitmap = bitmapCreateBitmap2;
            if (bitmap == null) {
                return null;
            }
        }
        String str = "ae_" + System.currentTimeMillis() + ".jpg";
        File file = cameraView.f27627k;
        File file2 = new File(file, str);
        try {
            file.mkdirs();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            MediaScannerConnection.scanFile(cameraView.getContext(), new String[]{file2.toString()}, null, new com.aliexpress.framework.widget.c());
        } catch (IOException unused5) {
            file2.toString();
        }
        return file2.getAbsolutePath();
    }

    private Camera.Parameters getCameraParam() {
        Camera camera;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562518790")) {
            return (Camera.Parameters) iSurgeon.surgeon$dispatch("562518790", new Object[]{this});
        }
        try {
            synchronized (this.f27634r) {
                try {
                    if (!this.f27633q || (camera = this.f27620d) == null) {
                        return null;
                    }
                    return camera.getParameters();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
            return null;
        }
    }

    private int getDisplayDeviceRotateDegree() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915271609")) {
            return ((Integer) iSurgeon.surgeon$dispatch("915271609", new Object[]{this})).intValue();
        }
        int i12 = this.f27622f;
        if (i12 == 0) {
            return 0;
        }
        if (i12 == 1) {
            return 90;
        }
        if (i12 != 2) {
            return i12 != 3 ? 0 : 270;
        }
        return 180;
    }

    @TargetApi(9)
    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215355933")) {
            iSurgeon.surgeon$dispatch("-215355933", new Object[]{this, context});
            return;
        }
        SurfaceHolder holder = getHolder();
        this.f27617a = holder;
        holder.setType(3);
        this.f27617a.addCallback(this);
        Display defaultDisplay = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
        this.f27621e = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        this.f27622f = defaultDisplay.getRotation();
        this.f27624h = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i12 = 0; i12 < this.f27624h; i12++) {
            Camera.getCameraInfo(i12, cameraInfo);
            if (cameraInfo.facing == 0) {
                this.f27626j = i12;
            }
        }
    }

    public void autofocus(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934007822")) {
            iSurgeon.surgeon$dispatch("-934007822", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        Camera camera = this.f27620d;
        if (camera == null) {
            return;
        }
        try {
            camera.cancelAutoFocus();
            this.f27620d.autoFocus(new c(f12, f13));
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
    }

    public final Point b(ArrayList arrayList, Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71934979")) {
            return (Point) iSurgeon.surgeon$dispatch("-71934979", new Object[]{this, arrayList, point});
        }
        Collections.sort(arrayList, new com.aliexpress.framework.widget.d());
        int i12 = point.x;
        int i13 = point.y;
        float f12 = i12 / i13;
        int i14 = i12 * i13;
        Iterator it = arrayList.iterator();
        Point point2 = null;
        float f13 = Float.POSITIVE_INFINITY;
        int i15 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            int i16 = size.width;
            int i17 = size.height;
            int i18 = i16 * i17;
            if (i18 >= 150400 && i18 <= 2073600 && i18 <= i14) {
                boolean z12 = i16 > i17;
                int i19 = z12 ? i17 : i16;
                int i22 = z12 ? i16 : i17;
                if (i19 == point.x && i22 == point.y) {
                    Point point3 = new Point(i16, i17);
                    point3.toString();
                    return point3;
                }
                float fAbs = Math.abs((i19 / i22) - f12);
                int iAbs = Math.abs(i22 - point.y) + Math.abs(i19 - point.x);
                if (fAbs < f13 || (fAbs == f13 && iAbs < i15)) {
                    point2 = new Point(i16, i17);
                    i15 = iAbs;
                    f13 = fAbs;
                }
            }
        }
        Objects.toString(point2);
        return point2;
    }

    public final void c(int i12, Camera camera) {
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139797560")) {
            iSurgeon.surgeon$dispatch("2139797560", new Object[]{this, Integer.valueOf(i12), camera});
            return;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
        int displayDeviceRotateDegree = getDisplayDeviceRotateDegree();
        if (cameraInfo.facing == 1) {
            int i14 = (cameraInfo.orientation + displayDeviceRotateDegree) % 360;
            this.f27623g = i14;
            i13 = (360 - i14) % 360;
        } else {
            i13 = ((cameraInfo.orientation - displayDeviceRotateDegree) + 360) % 360;
            this.f27623g = i13;
        }
        try {
            camera.setDisplayOrientation(i13);
        } catch (Exception unused) {
        }
        this.f27631o = cameraInfo.facing;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765182048")) {
            iSurgeon.surgeon$dispatch("-765182048", new Object[]{this});
            return;
        }
        synchronized (this.f27634r) {
            this.f27633q = true;
        }
    }

    public final void e(Camera camera, Camera.Parameters parameters) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667115059")) {
            iSurgeon.surgeon$dispatch("1667115059", new Object[]{this, camera, parameters});
            return;
        }
        try {
            camera.setParameters(parameters);
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435026743")) {
            iSurgeon.surgeon$dispatch("-435026743", new Object[]{this});
            return;
        }
        Camera camera = this.f27620d;
        if (camera != null) {
            try {
                camera.startPreview();
                this.f27636t.a();
            } catch (Exception e12) {
                l.d("", e12, new Object[0]);
            }
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547558155")) {
            iSurgeon.surgeon$dispatch("-547558155", new Object[]{this});
            return;
        }
        Camera camera = this.f27620d;
        if (camera != null) {
            try {
                camera.stopPreview();
                this.f27636t.b();
            } catch (Exception e12) {
                l.d("", e12, new Object[0]);
            }
        }
    }

    public Camera getCamera() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965773403") ? (Camera) iSurgeon.surgeon$dispatch("-965773403", new Object[]{this}) : this.f27620d;
    }

    public int getFacing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1419036862") ? ((Integer) iSurgeon.surgeon$dispatch("1419036862", new Object[]{this})).intValue() : this.f27631o;
    }

    public String getFlashMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862942354") ? (String) iSurgeon.surgeon$dispatch("-862942354", new Object[]{this}) : this.f27630n;
    }

    public int getFlashRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976439224")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1976439224", new Object[]{this})).intValue();
        }
        if (this.f27630n.equals("on")) {
            return 2131232301;
        }
        return (!this.f27630n.equals(TLogConstant.TLOG_MODULE_OFF) && this.f27630n.equals("auto")) ? 2131232299 : 2131232300;
    }

    public int getNumberOfCameras() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1488484458") ? ((Integer) iSurgeon.surgeon$dispatch("1488484458", new Object[]{this})).intValue() : this.f27624h;
    }

    public void nextMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340042855")) {
            iSurgeon.surgeon$dispatch("-1340042855", new Object[]{this});
            return;
        }
        if (m.f(this.f27630n)) {
            return;
        }
        if (this.f27630n.equals(TLogConstant.TLOG_MODULE_OFF)) {
            setFlashMode("on");
        } else if (this.f27630n.equals("on")) {
            setFlashMode("auto");
        } else if (this.f27630n.equals("auto")) {
            setFlashMode(TLogConstant.TLOG_MODULE_OFF);
        }
    }

    public void openCamera() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234662304")) {
            iSurgeon.surgeon$dispatch("234662304", new Object[]{this});
            return;
        }
        releaseCamera();
        try {
            this.f27620d = Camera.open(this.f27626j);
            d();
        } catch (Exception unused) {
        }
        this.f27625i = this.f27626j;
    }

    public void releaseCamera() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289300239")) {
            iSurgeon.surgeon$dispatch("1289300239", new Object[]{this});
            return;
        }
        synchronized (this.f27634r) {
            try {
                this.f27633q = false;
                this.f27631o = 0;
                if (this.f27620d != null) {
                    g();
                    this.f27620d.release();
                    this.f27620d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setFlashMode(String str) {
        Camera.Parameters cameraParam;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348353224")) {
            iSurgeon.surgeon$dispatch("1348353224", new Object[]{this, str});
            return;
        }
        if (m.f(str) || this.f27620d == null || (cameraParam = getCameraParam()) == null) {
            return;
        }
        List<String> supportedFlashModes = cameraParam.getSupportedFlashModes();
        String flashMode = cameraParam.getFlashMode();
        if (supportedFlashModes == null) {
            return;
        }
        supportedFlashModes.toString();
        if (!str.equals(flashMode) && supportedFlashModes.contains(str)) {
            cameraParam.setFlashMode(str);
            e(this.f27620d, cameraParam);
        }
        this.f27630n = str;
    }

    public void setOnAutoFocusListener(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378158477")) {
            iSurgeon.surgeon$dispatch("-378158477", new Object[]{this, dVar});
        } else {
            this.f27629m = dVar;
        }
    }

    public void setOnTakePhotoListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388926191")) {
            iSurgeon.surgeon$dispatch("1388926191", new Object[]{this, eVar});
        } else {
            this.f27628l = eVar;
        }
    }

    public void setOrientation(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637185369")) {
            iSurgeon.surgeon$dispatch("-1637185369", new Object[]{this, context});
        } else {
            this.f27622f = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getRotation();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i12, int i13, int i14) {
        Point point;
        Point point2;
        Point pointB;
        Point point3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090636357")) {
            iSurgeon.surgeon$dispatch("-1090636357", new Object[]{this, surfaceHolder, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        Camera camera = this.f27620d;
        if (camera == null) {
            return;
        }
        try {
            camera.setPreviewDisplay(this.f27617a);
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
        Camera.Parameters cameraParam = getCameraParam();
        if (cameraParam == null) {
            return;
        }
        Point point4 = this.f27621e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1702351915")) {
            point2 = (Point) iSurgeon2.surgeon$dispatch("-1702351915", new Object[]{this, cameraParam, point4});
        } else {
            String str = cameraParam.get("preview-size-values");
            if (str == null) {
                str = cameraParam.get("preview-size-value");
            }
            if (str != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-292568673")) {
                    point = (Point) iSurgeon3.surgeon$dispatch("-292568673", new Object[]{this, cameraParam, point4});
                } else {
                    point = b(new ArrayList(cameraParam.getSupportedPreviewSizes()), point4);
                    if (point == null) {
                        Camera.Size previewSize = cameraParam.getPreviewSize();
                        Point point5 = new Point(previewSize.width, previewSize.height);
                        point5.toString();
                        point = point5;
                    }
                    point.toString();
                }
            } else {
                point = null;
            }
            if (point == null) {
                point = new Point((point4.x >> 3) << 3, (point4.y >> 3) << 3);
            }
            point2 = point;
        }
        this.f27618b = point2;
        Point point6 = this.f27621e;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1586634839")) {
            point3 = (Point) iSurgeon4.surgeon$dispatch("-1586634839", new Object[]{this, cameraParam, point6});
        } else {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "402739625")) {
                pointB = (Point) iSurgeon5.surgeon$dispatch("402739625", new Object[]{this, cameraParam, point6});
            } else {
                pointB = b(new ArrayList(cameraParam.getSupportedPictureSizes()), point6);
                if (pointB == null) {
                    Camera.Size pictureSize = cameraParam.getPictureSize();
                    Point point7 = new Point(pictureSize.width, pictureSize.height);
                    point7.toString();
                    pointB = point7;
                }
                pointB.toString();
            }
            if (pointB == null) {
                pointB = new Point((point6.x >> 3) << 3, (point6.y >> 3) << 3);
            }
            point3 = pointB;
        }
        this.f27619c = point3;
        Point point8 = this.f27618b;
        cameraParam.setPreviewSize(point8.x, point8.y);
        Point point9 = this.f27619c;
        cameraParam.setPictureSize(point9.x, point9.y);
        cameraParam.setPictureFormat(256);
        cameraParam.setFlashMode(this.f27630n);
        c(this.f27626j, this.f27620d);
        e(this.f27620d, cameraParam);
        try {
            this.f27620d.startPreview();
            this.f27636t.a();
        } catch (Throwable th2) {
            l.d("", th2, new Object[0]);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246012108")) {
            iSurgeon.surgeon$dispatch("-1246012108", new Object[]{this, surfaceHolder});
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780493789")) {
            iSurgeon.surgeon$dispatch("-1780493789", new Object[]{this, surfaceHolder});
        } else {
            g();
        }
    }

    @TargetApi(9)
    public void switchCamera() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485193590")) {
            iSurgeon.surgeon$dispatch("1485193590", new Object[]{this});
            return;
        }
        if (this.f27624h < 2) {
            return;
        }
        releaseCamera();
        Camera cameraOpen = Camera.open((this.f27625i + 1) % this.f27624h);
        this.f27620d = cameraOpen;
        this.f27625i = (this.f27625i + 1) % this.f27624h;
        try {
            cameraOpen.setPreviewDisplay(this.f27617a);
        } catch (IOException unused) {
        }
        d();
        Camera.Parameters cameraParam = getCameraParam();
        if (cameraParam == null) {
            return;
        }
        cameraParam.setFlashMode(this.f27630n);
        Point point = this.f27618b;
        if (point != null) {
            cameraParam.setPreviewSize(point.x, point.y);
        }
        Point point2 = this.f27619c;
        if (point2 != null) {
            cameraParam.setPictureSize(point2.x, point2.y);
        }
        cameraParam.setPictureFormat(256);
        c(this.f27625i, this.f27620d);
        e(this.f27620d, cameraParam);
        f();
    }

    public void takeOnePhoto() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633615460")) {
            iSurgeon.surgeon$dispatch("-1633615460", new Object[]{this});
            return;
        }
        Camera camera = this.f27620d;
        if (camera == null || this.f27632p) {
            return;
        }
        try {
            this.f27632p = true;
            camera.takePicture(null, null, this.f27635s);
        } catch (Exception unused) {
            this.f27632p = false;
        }
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27622f = 0;
        this.f27623g = 90;
        this.f27627k = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        this.f27628l = null;
        this.f27629m = null;
        this.f27630n = TLogConstant.TLOG_MODULE_OFF;
        this.f27631o = 0;
        this.f27632p = false;
        this.f27633q = false;
        this.f27634r = new byte[0];
        this.f27635s = new a();
        this.f27636t = new f(getContext(), new b());
        a(context);
    }

    public CameraView(Context context) {
        super(context);
        this.f27622f = 0;
        this.f27623g = 90;
        this.f27627k = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        this.f27628l = null;
        this.f27629m = null;
        this.f27630n = TLogConstant.TLOG_MODULE_OFF;
        this.f27631o = 0;
        this.f27632p = false;
        this.f27633q = false;
        this.f27634r = new byte[0];
        this.f27635s = new a();
        this.f27636t = new f(getContext(), new b());
        a(context);
    }
}
