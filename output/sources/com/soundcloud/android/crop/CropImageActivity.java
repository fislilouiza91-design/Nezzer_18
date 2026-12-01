package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CropImageActivity extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f48645b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f48651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uri f48652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f48653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f48654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f48655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CropImageView f48656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HighlightView f48657n;

    public class a {
        public a() {
        }
    }

    public static void access$000(CropImageActivity cropImageActivity) throws Throwable {
        int i12;
        HighlightView highlightView = cropImageActivity.f48657n;
        if (highlightView == null || cropImageActivity.f48653j) {
            return;
        }
        cropImageActivity.f48653j = true;
        float f12 = cropImageActivity.f48654k;
        RectF rectF = highlightView.f48663a;
        Rect rect = new Rect((int) (rectF.left * f12), (int) (rectF.top * f12), (int) (rectF.right * f12), (int) (rectF.bottom * f12));
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i13 = cropImageActivity.f48648e;
        if (i13 > 0 && (i12 = cropImageActivity.f48649f) > 0 && (iWidth > i13 || iHeight > i12)) {
            float f13 = iWidth / iHeight;
            float f14 = i13;
            float f15 = i12;
            if (f14 / f15 > f13) {
                iWidth = (int) ((f15 * f13) + 0.5f);
                iHeight = i12;
            } else {
                iHeight = (int) ((f14 / f13) + 0.5f);
                iWidth = i13;
            }
        }
        try {
            Bitmap bitmapB = cropImageActivity.b(rect, iWidth, iHeight);
            if (bitmapB != null) {
                cropImageActivity.f48656m.setImageRotateBitmapResetBase(new l(bitmapB, cropImageActivity.f48650g), true);
                cropImageActivity.f48656m.center();
                cropImageActivity.f48656m.highlightViews.clear();
            }
            if (bitmapB == null) {
                cropImageActivity.finish();
            } else {
                new Thread(new i.a(cropImageActivity, new f(cropImageActivity, bitmapB, 0), ProgressDialog.show(cropImageActivity, null, cropImageActivity.getResources().getString(2131887419), true, false), cropImageActivity.f48645b)).start();
            }
        } catch (IllegalArgumentException e12) {
            cropImageActivity.c(e12);
            cropImageActivity.finish();
        }
    }

    public static void access$900(CropImageActivity cropImageActivity, Bitmap bitmap) {
        if (cropImageActivity.f48652i != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = cropImageActivity.getContentResolver().openOutputStream(cropImageActivity.f48652i);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                    }
                } catch (IOException e12) {
                    cropImageActivity.c(e12);
                    Objects.toString(cropImageActivity.f48652i);
                }
                i.a(outputStreamOpenOutputStream);
                File fileB = i.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.f48651h);
                File fileB2 = i.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.f48652i);
                if (fileB != null && fileB2 != null) {
                    try {
                        ExifInterface exifInterface = new ExifInterface(fileB.getAbsolutePath());
                        ExifInterface exifInterface2 = new ExifInterface(fileB2.getAbsolutePath());
                        exifInterface2.setAttribute("Orientation", exifInterface.getAttribute("Orientation"));
                        exifInterface2.saveAttributes();
                    } catch (IOException unused) {
                    }
                }
                cropImageActivity.setResult(-1, new Intent().putExtra("output", cropImageActivity.f48652i));
            } catch (Throwable th2) {
                i.a(outputStreamOpenOutputStream);
                throw th2;
            }
        }
        cropImageActivity.f48645b.post(new g(cropImageActivity, bitmap, 0));
        cropImageActivity.finish();
    }

    public final int a(Uri uri) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i12 = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                i.a(inputStreamOpenInputStream);
                int[] iArr = new int[1];
                GLES10.glGetIntegerv(3379, iArr, 0);
                int i13 = iArr[0];
                int iMin = i13 == 0 ? 2048 : Math.min(i13, 4096);
                while (true) {
                    if (options.outHeight / i12 <= iMin && options.outWidth / i12 <= iMin) {
                        return i12;
                    }
                    i12 <<= 1;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                i.a(inputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.soundcloud.android.crop.k
    public /* bridge */ /* synthetic */ void addLifeCycleListener(k.b bVar) {
        super.addLifeCycleListener(bVar);
    }

    public final Bitmap b(Rect rect, int i12, int i13) throws Throwable {
        Bitmap bitmapDecodeRegion;
        Rect rect2;
        Bitmap bitmap;
        this.f48656m.clear();
        l lVar = this.f48655l;
        InputStream inputStream = null;
        bitmap = null;
        bitmap = null;
        Bitmap bitmap2 = null;
        InputStream inputStream2 = null;
        inputStream = null;
        if (lVar != null && (bitmap = lVar.f48716a) != null) {
            bitmap.recycle();
            lVar.f48716a = null;
        }
        System.gc();
        try {
            try {
                InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.f48651h);
                try {
                    try {
                        BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                        int width = bitmapRegionDecoderNewInstance.getWidth();
                        int height = bitmapRegionDecoderNewInstance.getHeight();
                        if (this.f48650g != 0) {
                            Matrix matrix = new Matrix();
                            matrix.setRotate(-this.f48650g);
                            RectF rectF = new RectF();
                            matrix.mapRect(rectF, new RectF(rect));
                            rectF.offset(rectF.left < 0.0f ? width : 0.0f, rectF.top < 0.0f ? height : 0.0f);
                            rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        } else {
                            rect2 = rect;
                        }
                        try {
                            bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect2, new BitmapFactory.Options());
                            try {
                                if (rect2.width() > i12 || rect2.height() > i13) {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postScale(i12 / rect2.width(), i13 / rect2.height());
                                    bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                                }
                                i.a(inputStreamOpenInputStream);
                                return bitmapDecodeRegion;
                            } catch (IOException e12) {
                                e = e12;
                                inputStream = inputStreamOpenInputStream;
                                e.getMessage();
                                c(e);
                                i.a(inputStream);
                                return bitmapDecodeRegion;
                            } catch (IllegalArgumentException e13) {
                                e = e13;
                                bitmap2 = bitmapDecodeRegion;
                                throw new IllegalArgumentException("Rectangle " + rect2 + " is outside of the image (" + width + "," + height + "," + this.f48650g + ")", e);
                            } catch (OutOfMemoryError e14) {
                                e = e14;
                                inputStream = inputStreamOpenInputStream;
                                e.getMessage();
                                c(e);
                                i.a(inputStream);
                                return bitmapDecodeRegion;
                            }
                        } catch (IllegalArgumentException e15) {
                            e = e15;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream2 = inputStreamOpenInputStream;
                        i.a(inputStream2);
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                    bitmapDecodeRegion = bitmap2;
                } catch (OutOfMemoryError e17) {
                    e = e17;
                    bitmapDecodeRegion = bitmap2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e18) {
            e = e18;
            bitmapDecodeRegion = null;
        } catch (OutOfMemoryError e19) {
            e = e19;
            bitmapDecodeRegion = null;
        }
    }

    public final void c(Throwable th2) {
        setResult(404, new Intent().putExtra("error", th2));
    }

    public boolean isSaving() {
        return this.f48653j;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x00b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // com.soundcloud.android.crop.k, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        ?? r1;
        InputStream inputStreamOpenInputStream;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().clearFlags(67108864);
        setContentView(2131559028);
        View viewFindViewById = findViewById(2131363153);
        View viewFindViewById2 = findViewById(2131363012);
        viewFindViewById2.setOnApplyWindowInsetsListener(new j(new com.soundcloud.android.crop.a(viewFindViewById)));
        viewFindViewById2.requestApplyInsets();
        CropImageView cropImageView = (CropImageView) findViewById(2131363011);
        this.f48656m = cropImageView;
        cropImageView.context = this;
        cropImageView.setRecycler(new b());
        findViewById(2131362482).setOnClickListener(new c(this));
        findViewById(2131362500).setOnClickListener(new d(this));
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.f48646c = extras.getInt("aspect_x");
            this.f48647d = extras.getInt("aspect_y");
            this.f48648e = extras.getInt("max_x");
            this.f48649f = extras.getInt("max_y");
            this.f48652i = (Uri) extras.getParcelable("output");
        }
        Uri data = intent.getData();
        this.f48651h = data;
        ?? r6 = 0;
        if (data != null) {
            File fileB = i.b(this, getContentResolver(), this.f48651h);
            if (fileB == null) {
                r1 = 0;
            } else {
                try {
                    int attributeInt = new ExifInterface(fileB.getAbsolutePath()).getAttributeInt("Orientation", 0);
                    if (attributeInt == 3) {
                        r1 = 180;
                    } else if (attributeInt == 6) {
                        r1 = 90;
                    } else if (attributeInt != 8) {
                        r1 = 0;
                    } else {
                        r1 = 270;
                    }
                } catch (IOException unused) {
                }
            }
            this.f48650g = r1;
            try {
                try {
                    this.f48654k = a(this.f48651h);
                    inputStreamOpenInputStream = getContentResolver().openInputStream(this.f48651h);
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = this.f48654k;
                        this.f48655l = new l(BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options), this.f48650g);
                        r1 = inputStreamOpenInputStream;
                    } catch (IOException e12) {
                        e = e12;
                        e.getMessage();
                        c(e);
                        r1 = inputStreamOpenInputStream;
                    } catch (OutOfMemoryError e13) {
                        e = e13;
                        e.getMessage();
                        c(e);
                        r1 = inputStreamOpenInputStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r6 = r1;
                    i.a(r6);
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
                inputStreamOpenInputStream = null;
            } catch (OutOfMemoryError e15) {
                e = e15;
                inputStreamOpenInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                i.a(r6);
                throw th;
            }
            i.a(r1);
        }
        if (this.f48655l == null) {
            finish();
            return;
        }
        if (isFinishing()) {
            return;
        }
        this.f48656m.setImageRotateBitmapResetBase(this.f48655l, true);
        new Thread(new i.a(this, new e(this), ProgressDialog.show(this, null, getResources().getString(2131887420), true, false), this.f48645b)).start();
    }

    @Override // com.soundcloud.android.crop.k, android.app.Activity
    public void onDestroy() {
        Bitmap bitmap;
        super.onDestroy();
        l lVar = this.f48655l;
        if (lVar == null || (bitmap = lVar.f48716a) == null) {
            return;
        }
        bitmap.recycle();
        lVar.f48716a = null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        return false;
    }

    @Override // com.soundcloud.android.crop.k
    public /* bridge */ /* synthetic */ void removeLifeCycleListener(k.b bVar) {
        super.removeLifeCycleListener(bVar);
    }
}
