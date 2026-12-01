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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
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
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Uri h;
    public Uri i;
    public String j;
    public boolean k;
    public boolean l;
    public int m;
    public i n;
    public CropImageView o;
    public HighlightView p;
    public boolean q;
    public Rect r;
    public TextView s;
    public final Handler b = new Handler();
    public int t = 1;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.component.photopicker.crop.CropActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0090a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0090a() {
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
                cropActivity.o.invalidate();
                if (cropActivity.o.highlightViews.size() == 1) {
                    cropActivity.p = cropActivity.o.highlightViews.get(0);
                    cropActivity.p.h();
                }
            }
        }

        public a() {
        }

        public static void a(a aVar) {
            int i;
            RectF rectF;
            boolean z = false;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "666611883")) {
                iSurgeon.surgeon$dispatch("666611883", new Object[]{aVar});
                return;
            }
            CropActivity cropActivity = CropActivity.this;
            if (cropActivity.n == null) {
                return;
            }
            HighlightView highlightView = new HighlightView(cropActivity.o);
            int iE = cropActivity.n.e();
            int iB = cropActivity.n.b();
            Rect rect = new Rect(0, 0, iE, iB);
            if (cropActivity.r != null) {
                rectF = new RectF(cropActivity.r.left / cropActivity.m, cropActivity.r.top / cropActivity.m, cropActivity.r.right / cropActivity.m, cropActivity.r.bottom / cropActivity.m);
            } else {
                int iMin = (Math.min(iE, iB) * 4) / 5;
                if (cropActivity.c == 0 || cropActivity.d == 0) {
                    i = iMin;
                } else if (cropActivity.c > cropActivity.d) {
                    i = (cropActivity.d * iMin) / cropActivity.c;
                } else {
                    i = iMin;
                    iMin = (cropActivity.c * iMin) / cropActivity.d;
                }
                int i2 = (iE - iMin) / 2;
                int i3 = (iB - i) / 2;
                rectF = new RectF(i2, i3, i2 + iMin, i3 + i);
            }
            Matrix unrotatedMatrix = cropActivity.o.getUnrotatedMatrix();
            if (cropActivity.c != 0 && cropActivity.d != 0) {
                z = true;
            }
            highlightView.j(unrotatedMatrix, rect, rectF, z);
            cropActivity.o.add(highlightView);
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2084691844")) {
                iSurgeon.surgeon$dispatch("-2084691844", new Object[]{this});
            } else {
                CropActivity.this.b.post(new RunnableC0090a());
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
        if (!cropActivity.k) {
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
        int i;
        cropActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615311158")) {
            iSurgeon.surgeon$dispatch("-1615311158", new Object[]{cropActivity});
            return;
        }
        HighlightView highlightView = cropActivity.p;
        if (highlightView == null || cropActivity.l) {
            return;
        }
        cropActivity.l = true;
        Rect rectE = highlightView.e(cropActivity.m);
        if (cropActivity.q) {
            cropActivity.setResult(-1, new Intent().putExtra("outputRect", rectE));
            cropActivity.finish();
            return;
        }
        int iWidth = rectE.width();
        int iHeight = rectE.height();
        int i2 = cropActivity.e;
        if (i2 > 0 && (i = cropActivity.f) > 0 && (iWidth > i2 || iHeight > i)) {
            float f = iWidth / iHeight;
            float f2 = i2;
            float f3 = i;
            if (f2 / f3 > f) {
                iWidth = (int) ((f3 * f) + 0.5f);
                iHeight = i;
            } else {
                iHeight = (int) ((f2 / f) + 0.5f);
                iWidth = i2;
            }
        }
        try {
            Bitmap bitmapB = cropActivity.b(rectE, iWidth, iHeight);
            if (bitmapB != null) {
                cropActivity.o.setImageRotateBitmapResetBase(new i(bitmapB, cropActivity.g), true);
                cropActivity.o.center();
                cropActivity.o.highlightViews.clear();
            }
            Uri uri = cropActivity.i;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1652806832")) {
                iSurgeon2.surgeon$dispatch("1652806832", new Object[]{cropActivity, bitmapB, uri});
            } else if (bitmapB != null) {
                h.g(cropActivity, cropActivity.getResources().getString(2131890606), new f(cropActivity, bitmapB, uri), cropActivity.b);
            } else {
                cropActivity.finish();
            }
        } catch (IllegalArgumentException e) {
            cropActivity.c(e);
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
                } catch (IOException e) {
                    cropActivity.c(e);
                    l.d("Cannot open file: " + uri, e, new Object[0]);
                }
                h.a(outputStreamOpenOutputStream);
                h.b(h.d(cropActivity, cropActivity.getContentResolver(), cropActivity.h), h.d(cropActivity, cropActivity.getContentResolver(), uri));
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
                        int i = cropActivity.t + 1;
                        cropActivity.t = i;
                        if (i == 2) {
                            cropActivity.b.post(new g(cropActivity, bitmap));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                h.a(outputStreamOpenOutputStream);
                throw th2;
            }
        }
    }

    public final int a(Uri uri) throws Throwable {
        int iIntValue;
        int iMin;
        int i;
        int i2;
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
                        i = 2048;
                    } else {
                        iMin = Math.min(iIntValue, 4096);
                    }
                    i2 = 1;
                    while (true) {
                        if (options.outHeight / i2 > i && options.outWidth / i2 <= i) {
                            return i2;
                        }
                        i2 <<= 1;
                    }
                }
                i = iMin;
                i2 = 1;
                while (true) {
                    if (options.outHeight / i2 > i) {
                    }
                    i2 <<= 1;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                h.a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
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
    public final Bitmap b(Rect rect, int i, int i2) throws Throwable {
        i iVar;
        ?? r4;
        InputStream inputStream;
        InputStream inputStream2;
        Bitmap bitmapDecodeRegion;
        InputStream inputStream3;
        InputStream inputStream4;
        Rect rect2 = rect;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842634420")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("842634420", new Object[]{this, rect2, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-773578750")) {
            Object[] objArr = {this};
            iSurgeon2.surgeon$dispatch("-773578750", objArr);
            r4 = objArr;
        } else {
            this.o.clear();
            iVar = this.n;
            if (iVar != null) {
                r4 = iVar;
                iVar.g();
                r4 = iVar;
            }
        }
        try {
            try {
                r4 = iVar;
                InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.h);
                try {
                    try {
                        BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                        int width = bitmapRegionDecoderNewInstance.getWidth();
                        int height = bitmapRegionDecoderNewInstance.getHeight();
                        if (this.g != 0) {
                            Matrix matrix = new Matrix();
                            matrix.setRotate(-this.g);
                            RectF rectF = new RectF();
                            matrix.mapRect(rectF, new RectF(rect2));
                            float f = rectF.left;
                            float f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                            float f3 = f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? width : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                            if (rectF.top < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                f2 = height;
                            }
                            rectF.offset(f3, f2);
                            rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        }
                        Rect rect3 = rect2;
                        try {
                            bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect3, new BitmapFactory.Options());
                            if (bitmapDecodeRegion != null) {
                                try {
                                    try {
                                        if (rect3.width() > i || rect3.height() > i2) {
                                            Matrix matrix2 = new Matrix();
                                            matrix2.setRotate(this.g);
                                            matrix2.postScale(i / rect3.width(), i2 / rect3.height());
                                            bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                                        }
                                    } catch (IllegalArgumentException e) {
                                        e = e;
                                        throw new IllegalArgumentException("Rectangle " + rect3 + " is outside of the image (" + width + "," + height + "," + this.g + ")", e);
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    inputStream4 = inputStreamOpenInputStream;
                                    l.d("Error cropping image: " + e.getMessage(), e, new Object[0]);
                                    c(e);
                                    r4 = inputStream4;
                                    h.a(r4);
                                    return bitmapDecodeRegion;
                                } catch (OutOfMemoryError e3) {
                                    e = e3;
                                    inputStream3 = inputStreamOpenInputStream;
                                    l.d("OOM cropping image: " + e.getMessage(), e, new Object[0]);
                                    c(e);
                                    r4 = inputStream3;
                                    h.a(r4);
                                    return bitmapDecodeRegion;
                                }
                            }
                            h.a(inputStreamOpenInputStream);
                            return bitmapDecodeRegion;
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            bitmapDecodeRegion = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r4 = inputStreamOpenInputStream;
                        h.a(r4);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    inputStream2 = inputStreamOpenInputStream;
                    bitmapDecodeRegion = null;
                    inputStream4 = inputStream2;
                    l.d("Error cropping image: " + e.getMessage(), e, new Object[0]);
                    c(e);
                    r4 = inputStream4;
                    h.a(r4);
                    return bitmapDecodeRegion;
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    inputStream = inputStreamOpenInputStream;
                    bitmapDecodeRegion = null;
                    inputStream3 = inputStream;
                    l.d("OOM cropping image: " + e.getMessage(), e, new Object[0]);
                    c(e);
                    r4 = inputStream3;
                    h.a(r4);
                    return bitmapDecodeRegion;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
            inputStream2 = null;
        } catch (OutOfMemoryError e8) {
            e = e8;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            r4 = 0;
        }
    }

    public final void c(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129817776")) {
            iSurgeon.surgeon$dispatch("-129817776", new Object[]{this, th});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("error", th);
        intent.setAction(BROADCAST_ERROR_ACTION);
        setResult(-1, intent);
        l2.a.b(getApplicationContext()).d(intent);
    }

    public boolean isSaving() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1896268683") ? ((Boolean) iSurgeon.surgeon$dispatch("-1896268683", new Object[]{this})).booleanValue() : this.l;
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
            this.s = (TextView) findViewById(2131368072);
            CropImageView cropImageView = (CropImageView) findViewById(2131363011);
            this.o = cropImageView;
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
                this.c = extras.getInt("aspect_x");
                this.d = extras.getInt("aspect_y");
                this.e = extras.getInt("max_x");
                this.f = extras.getInt("max_y");
                this.i = (Uri) extras.getParcelable("output");
                this.r = (Rect) extras.getParcelable("crop_pos");
                this.q = extras.getBoolean("justCropPos");
                this.j = extras.getString("title tip");
                this.k = extras.getBoolean("resume to take photo", false);
            }
            Uri data = intent.getData();
            this.h = data;
            if (data != null) {
                this.g = h.c(h.d(this, getContentResolver(), this.h));
                InputStream inputStream = null;
                try {
                    try {
                        this.m = a(this.h);
                        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.h);
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = this.m;
                            this.n = new i(BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options), this.g);
                            h.a(inputStreamOpenInputStream);
                        } catch (IOException e) {
                            e = e;
                            inputStream = inputStreamOpenInputStream;
                            l.d("Error reading image: " + e.getMessage(), e, new Object[0]);
                            h.a(inputStream);
                        } catch (OutOfMemoryError e2) {
                            e = e2;
                            inputStream = inputStreamOpenInputStream;
                            l.d("OOM reading image: " + e.getMessage(), e, new Object[0]);
                            c(e);
                            h.a(inputStream);
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpenInputStream;
                            h.a(inputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e3) {
                    e = e3;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1432901257")) {
            iSurgeon5.surgeon$dispatch("1432901257", new Object[]{this});
        } else {
            if (!TextUtils.isEmpty(this.j)) {
                this.s.setText(this.j);
            }
            if (this.k) {
                ((TextView) findViewById(2131367142)).setText(2131888805);
            }
        }
        if (this.n == null) {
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
            this.o.setImageRotateBitmapResetBase(this.n, true);
            h.g(this, " ", new e(this), this.b);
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
        i iVar = this.n;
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
