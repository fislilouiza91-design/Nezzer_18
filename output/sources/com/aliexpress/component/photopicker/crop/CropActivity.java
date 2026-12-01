package com.aliexpress.component.photopicker.crop;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.service.utils.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CropActivity extends MonitoredActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String BROADCAST_CANCEL_ACTION = "crop.action.cancel";
    public static final String BROADCAST_COMPLETE_ACTION = "crop.action.ok";
    public static final String BROADCAST_ERROR_ACTION = "crop.action.error";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f26550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uri f26551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f26552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26553k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26554l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26555m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f26556n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CropImageView f26557o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HighlightView f26558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26559q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f26560r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f26561s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f26544b = new Handler();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f26562t = 1;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.component.photopicker.crop.CropActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0222a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0222a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "859347488")) {
                    iSurgeon.surgeon$dispatch("859347488", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                a.a(aVar);
                CropActivity cropActivity = CropActivity.this;
                cropActivity.f26557o.invalidate();
                if (cropActivity.f26557o.highlightViews.size() == 1) {
                    cropActivity.f26558p = cropActivity.f26557o.highlightViews.get(0);
                    cropActivity.f26558p.h();
                }
            }
        }

        public a() {
        }

        public static void a(a aVar) {
            int i12;
            RectF rectF;
            boolean z12 = false;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "666611883")) {
                iSurgeon.surgeon$dispatch("666611883", new Object[]{aVar});
                return;
            }
            CropActivity cropActivity = CropActivity.this;
            if (cropActivity.f26556n == null) {
                return;
            }
            HighlightView highlightView = new HighlightView(cropActivity.f26557o);
            int iE = cropActivity.f26556n.e();
            int iB = cropActivity.f26556n.b();
            Rect rect = new Rect(0, 0, iE, iB);
            if (cropActivity.f26560r != null) {
                rectF = new RectF(cropActivity.f26560r.left / cropActivity.f26555m, cropActivity.f26560r.top / cropActivity.f26555m, cropActivity.f26560r.right / cropActivity.f26555m, cropActivity.f26560r.bottom / cropActivity.f26555m);
            } else {
                int iMin = (Math.min(iE, iB) * 4) / 5;
                if (cropActivity.f26545c == 0 || cropActivity.f26546d == 0) {
                    i12 = iMin;
                } else if (cropActivity.f26545c > cropActivity.f26546d) {
                    i12 = (cropActivity.f26546d * iMin) / cropActivity.f26545c;
                } else {
                    i12 = iMin;
                    iMin = (cropActivity.f26545c * iMin) / cropActivity.f26546d;
                }
                int i13 = (iE - iMin) / 2;
                int i14 = (iB - i12) / 2;
                rectF = new RectF(i13, i14, i13 + iMin, i14 + i12);
            }
            Matrix unrotatedMatrix = cropActivity.f26557o.getUnrotatedMatrix();
            if (cropActivity.f26545c != 0 && cropActivity.f26546d != 0) {
                z12 = true;
            }
            highlightView.j(unrotatedMatrix, rect, rectF, z12);
            cropActivity.f26557o.add(highlightView);
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2084691844")) {
                iSurgeon.surgeon$dispatch("-2084691844", new Object[]{this});
            } else {
                CropActivity.this.f26544b.post(new RunnableC0222a());
            }
        }
    }

    public static void access$000(CropActivity cropActivity) {
        cropActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406544113")) {
            iSurgeon.surgeon$dispatch("1406544113", new Object[]{cropActivity});
            return;
        }
        if (!cropActivity.f26553k) {
            Intent intent = new Intent();
            intent.setAction(BROADCAST_CANCEL_ACTION);
            cropActivity.setResult(0);
            l2.a.b(cropActivity.getApplicationContext()).d(intent);
            cropActivity.finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("resume to take photo", true);
        intent2.setAction(BROADCAST_COMPLETE_ACTION);
        cropActivity.setResult(-1, intent2);
        l2.a.b(cropActivity.getApplicationContext()).d(intent2);
        cropActivity.finish();
    }

    public static void access$100(CropActivity cropActivity) throws Throwable {
        int i12;
        cropActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615311158")) {
            iSurgeon.surgeon$dispatch("-1615311158", new Object[]{cropActivity});
            return;
        }
        HighlightView highlightView = cropActivity.f26558p;
        if (highlightView == null || cropActivity.f26554l) {
            return;
        }
        cropActivity.f26554l = true;
        Rect rectE = highlightView.e(cropActivity.f26555m);
        if (cropActivity.f26559q) {
            cropActivity.setResult(-1, new Intent().putExtra("outputRect", rectE));
            cropActivity.finish();
            return;
        }
        int iWidth = rectE.width();
        int iHeight = rectE.height();
        int i13 = cropActivity.f26547e;
        if (i13 > 0 && (i12 = cropActivity.f26548f) > 0 && (iWidth > i13 || iHeight > i12)) {
            float f12 = iWidth / iHeight;
            float f13 = i13;
            float f14 = i12;
            if (f13 / f14 > f12) {
                iWidth = (int) ((f14 * f12) + 0.5f);
                iHeight = i12;
            } else {
                iHeight = (int) ((f13 / f12) + 0.5f);
                iWidth = i13;
            }
        }
        try {
            Bitmap bitmapB = cropActivity.b(rectE, iWidth, iHeight);
            if (bitmapB != null) {
                cropActivity.f26557o.setImageRotateBitmapResetBase(new i(bitmapB, cropActivity.f26549g), true);
                cropActivity.f26557o.center();
                cropActivity.f26557o.highlightViews.clear();
            }
            Uri uri = cropActivity.f26551i;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1652806832")) {
                iSurgeon2.surgeon$dispatch("1652806832", new Object[]{cropActivity, bitmapB, uri});
            } else if (bitmapB != null) {
                h.g(cropActivity, cropActivity.getResources().getString(R.string.save), new f(cropActivity, bitmapB, uri), cropActivity.f26544b);
            } else {
                cropActivity.finish();
            }
        } catch (IllegalArgumentException e12) {
            cropActivity.c(e12);
            cropActivity.finish();
        }
    }

    public static void access$1200(CropActivity cropActivity, Bitmap bitmap, Uri uri) {
        cropActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312491568")) {
            iSurgeon.surgeon$dispatch("312491568", new Object[]{cropActivity, bitmap, uri});
            return;
        }
        if (uri != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = cropActivity.getContentResolver().openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                    }
                } catch (IOException e12) {
                    cropActivity.c(e12);
                    l.d("Cannot open file: " + uri, e12, new Object[0]);
                }
                h.a(outputStreamOpenOutputStream);
                h.b(h.d(cropActivity, cropActivity.getContentResolver(), cropActivity.f26550h), h.d(cropActivity, cropActivity.getContentResolver(), uri));
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "271018879")) {
                    iSurgeon2.surgeon$dispatch("271018879", new Object[]{cropActivity, uri});
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("outputRect", uri);
                    intent.setAction(BROADCAST_COMPLETE_ACTION);
                    cropActivity.setResult(-1, intent);
                    l2.a.b(cropActivity.getApplicationContext()).d(intent);
                }
                cropActivity.finish();
                synchronized (cropActivity) {
                    try {
                        int i12 = cropActivity.f26562t + 1;
                        cropActivity.f26562t = i12;
                        if (i12 == 2) {
                            cropActivity.f26544b.post(new g(cropActivity, bitmap));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                h.a(outputStreamOpenOutputStream);
                throw th3;
            }
        }
    }

    public final int a(Uri uri) throws Throwable {
        int iIntValue;
        int iMin;
        int i12;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545399419")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-545399419", new Object[]{this, uri})).intValue();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                h.a(inputStreamOpenInputStream);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "722277114")) {
                    iMin = ((Integer) iSurgeon2.surgeon$dispatch("722277114", new Object[]{this})).intValue();
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1294916678")) {
                        iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-1294916678", new Object[]{this})).intValue();
                    } else {
                        int[] iArr = new int[1];
                        GLES10.glGetIntegerv(3379, iArr, 0);
                        iIntValue = iArr[0];
                    }
                    if (iIntValue == 0) {
                        i12 = 2048;
                    } else {
                        iMin = Math.min(iIntValue, 4096);
                    }
                    i13 = 1;
                    while (true) {
                        if (options.outHeight / i13 > i12 && options.outWidth / i13 <= i12) {
                            return i13;
                        }
                        i13 <<= 1;
                    }
                }
                i12 = iMin;
                i13 = 1;
                while (true) {
                    if (options.outHeight / i13 > i12) {
                    }
                    i13 <<= 1;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                h.a(inputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity
    public /* bridge */ /* synthetic */ void addLifeCycleListener(MonitoredActivity.b bVar) {
        super.addLifeCycleListener(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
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
    public final Bitmap b(Rect rect, int i12, int i13) throws Throwable {
        i iVar;
        ?? r6;
        InputStream inputStream;
        InputStream inputStream2;
        Bitmap bitmapDecodeRegion;
        InputStream inputStream3;
        InputStream inputStream4;
        Rect rect2 = rect;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842634420")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("842634420", new Object[]{this, rect2, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-773578750")) {
            Object[] objArr = {this};
            iSurgeon2.surgeon$dispatch("-773578750", objArr);
            r6 = objArr;
        } else {
            this.f26557o.clear();
            iVar = this.f26556n;
            if (iVar != null) {
                r6 = iVar;
                iVar.g();
                r6 = iVar;
            }
        }
        try {
            try {
                r6 = iVar;
                InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.f26550h);
                try {
                    try {
                        BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                        int width = bitmapRegionDecoderNewInstance.getWidth();
                        int height = bitmapRegionDecoderNewInstance.getHeight();
                        if (this.f26549g != 0) {
                            Matrix matrix = new Matrix();
                            matrix.setRotate(-this.f26549g);
                            RectF rectF = new RectF();
                            matrix.mapRect(rectF, new RectF(rect2));
                            rectF.offset(rectF.left < 0.0f ? width : 0.0f, rectF.top < 0.0f ? height : 0.0f);
                            rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        }
                        Rect rect3 = rect2;
                        try {
                            bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect3, new BitmapFactory.Options());
                            if (bitmapDecodeRegion != null) {
                                try {
                                    try {
                                        if (rect3.width() > i12 || rect3.height() > i13) {
                                            Matrix matrix2 = new Matrix();
                                            matrix2.setRotate(this.f26549g);
                                            matrix2.postScale(i12 / rect3.width(), i13 / rect3.height());
                                            bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                                        }
                                    } catch (IllegalArgumentException e12) {
                                        e = e12;
                                        throw new IllegalArgumentException("Rectangle " + rect3 + " is outside of the image (" + width + "," + height + "," + this.f26549g + ")", e);
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                    inputStream4 = inputStreamOpenInputStream;
                                    l.d("Error cropping image: " + e.getMessage(), e, new Object[0]);
                                    c(e);
                                    r6 = inputStream4;
                                    h.a(r6);
                                    return bitmapDecodeRegion;
                                } catch (OutOfMemoryError e14) {
                                    e = e14;
                                    inputStream3 = inputStreamOpenInputStream;
                                    l.d("OOM cropping image: " + e.getMessage(), e, new Object[0]);
                                    c(e);
                                    r6 = inputStream3;
                                    h.a(r6);
                                    return bitmapDecodeRegion;
                                }
                            }
                            h.a(inputStreamOpenInputStream);
                            return bitmapDecodeRegion;
                        } catch (IllegalArgumentException e15) {
                            e = e15;
                            bitmapDecodeRegion = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r6 = inputStreamOpenInputStream;
                        h.a(r6);
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                    inputStream2 = inputStreamOpenInputStream;
                    bitmapDecodeRegion = null;
                    inputStream4 = inputStream2;
                    l.d("Error cropping image: " + e.getMessage(), e, new Object[0]);
                    c(e);
                    r6 = inputStream4;
                    h.a(r6);
                    return bitmapDecodeRegion;
                } catch (OutOfMemoryError e17) {
                    e = e17;
                    inputStream = inputStreamOpenInputStream;
                    bitmapDecodeRegion = null;
                    inputStream3 = inputStream;
                    l.d("OOM cropping image: " + e.getMessage(), e, new Object[0]);
                    c(e);
                    r6 = inputStream3;
                    h.a(r6);
                    return bitmapDecodeRegion;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e18) {
            e = e18;
            inputStream2 = null;
        } catch (OutOfMemoryError e19) {
            e = e19;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            r6 = 0;
        }
    }

    public final void c(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129817776")) {
            iSurgeon.surgeon$dispatch("-129817776", new Object[]{this, th2});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("error", th2);
        intent.setAction(BROADCAST_ERROR_ACTION);
        setResult(-1, intent);
        l2.a.b(getApplicationContext()).d(intent);
    }

    public boolean isSaving() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1896268683") ? ((Boolean) iSurgeon.surgeon$dispatch("-1896268683", new Object[]{this})).booleanValue() : this.f26554l;
    }

    @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180074618")) {
            iSurgeon.surgeon$dispatch("180074618", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "324349883")) {
            iSurgeon2.surgeon$dispatch("324349883", new Object[]{this});
        } else {
            requestWindowFeature(1);
            getWindow().clearFlags(67108864);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1417973724")) {
            iSurgeon3.surgeon$dispatch("-1417973724", new Object[]{this});
        } else {
            setContentView(2131558781);
            this.f26561s = (TextView) findViewById(2131368072);
            CropImageView cropImageView = (CropImageView) findViewById(2131363011);
            this.f26557o = cropImageView;
            cropImageView.context = this;
            cropImageView.setRecycler(new b());
            findViewById(2131362482).setOnClickListener(new c(this));
            findViewById(2131362500).setOnClickListener(new d(this));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-155339215")) {
            iSurgeon4.surgeon$dispatch("-155339215", new Object[]{this});
        } else {
            Intent intent = getIntent();
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.f26545c = extras.getInt("aspect_x");
                this.f26546d = extras.getInt("aspect_y");
                this.f26547e = extras.getInt("max_x");
                this.f26548f = extras.getInt("max_y");
                this.f26551i = (Uri) extras.getParcelable("output");
                this.f26560r = (Rect) extras.getParcelable("crop_pos");
                this.f26559q = extras.getBoolean("justCropPos");
                this.f26552j = extras.getString("title tip");
                this.f26553k = extras.getBoolean("resume to take photo", false);
            }
            Uri data = intent.getData();
            this.f26550h = data;
            if (data != null) {
                this.f26549g = h.c(h.d(this, getContentResolver(), this.f26550h));
                InputStream inputStream = null;
                try {
                    try {
                        this.f26555m = a(this.f26550h);
                        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.f26550h);
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = this.f26555m;
                            this.f26556n = new i(BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options), this.f26549g);
                            h.a(inputStreamOpenInputStream);
                        } catch (IOException e12) {
                            e = e12;
                            inputStream = inputStreamOpenInputStream;
                            l.d("Error reading image: " + e.getMessage(), e, new Object[0]);
                            h.a(inputStream);
                        } catch (OutOfMemoryError e13) {
                            e = e13;
                            inputStream = inputStreamOpenInputStream;
                            l.d("OOM reading image: " + e.getMessage(), e, new Object[0]);
                            c(e);
                            h.a(inputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStreamOpenInputStream;
                            h.a(inputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e14) {
                    e = e14;
                } catch (OutOfMemoryError e15) {
                    e = e15;
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1432901257")) {
            iSurgeon5.surgeon$dispatch("1432901257", new Object[]{this});
        } else {
            if (!TextUtils.isEmpty(this.f26552j)) {
                this.f26561s.setText(this.f26552j);
            }
            if (this.f26553k) {
                ((TextView) findViewById(2131367142)).setText(2131888805);
            }
        }
        if (this.f26556n == null) {
            finish();
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1006062621")) {
            iSurgeon6.surgeon$dispatch("-1006062621", new Object[]{this});
        } else {
            if (isFinishing()) {
                return;
            }
            this.f26557o.setImageRotateBitmapResetBase(this.f26556n, true);
            h.g(this, " ", new e(this), this.f26544b);
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity, android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404126150")) {
            iSurgeon.surgeon$dispatch("-1404126150", new Object[]{this});
            return;
        }
        super.onDestroy();
        i iVar = this.f26556n;
        if (iVar != null) {
            iVar.g();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212217618")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("212217618", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity
    public /* bridge */ /* synthetic */ void removeLifeCycleListener(MonitoredActivity.b bVar) {
        super.removeLifeCycleListener(bVar);
    }
}
