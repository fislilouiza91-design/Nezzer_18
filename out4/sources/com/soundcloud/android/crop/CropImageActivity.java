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
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.taobao.accs.data.Message;
import com.taobao.analysis.v3.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CropImageActivity extends k {
    public final Handler b = new Handler();
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Uri h;
    public Uri i;
    public boolean j;
    public int k;
    public l l;
    public CropImageView m;
    public HighlightView n;

    public class a {
        public a() {
        }
    }

    public static void access$000(CropImageActivity cropImageActivity) throws Throwable {
        int i;
        HighlightView highlightView = cropImageActivity.n;
        if (highlightView == null || cropImageActivity.j) {
            return;
        }
        cropImageActivity.j = true;
        float f = cropImageActivity.k;
        RectF rectF = highlightView.a;
        Rect rect = new Rect((int) (rectF.left * f), (int) (rectF.top * f), (int) (rectF.right * f), (int) (rectF.bottom * f));
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i2 = cropImageActivity.e;
        if (i2 > 0 && (i = cropImageActivity.f) > 0 && (iWidth > i2 || iHeight > i)) {
            float f2 = iWidth / iHeight;
            float f3 = i2;
            float f4 = i;
            if (f3 / f4 > f2) {
                iWidth = (int) ((f4 * f2) + 0.5f);
                iHeight = i;
            } else {
                iHeight = (int) ((f3 / f2) + 0.5f);
                iWidth = i2;
            }
        }
        try {
            Bitmap bitmapB = cropImageActivity.b(rect, iWidth, iHeight);
            if (bitmapB != null) {
                cropImageActivity.m.setImageRotateBitmapResetBase(new l(bitmapB, cropImageActivity.g), true);
                cropImageActivity.m.center();
                cropImageActivity.m.highlightViews.clear();
            }
            if (bitmapB == null) {
                cropImageActivity.finish();
            } else {
                new Thread(new i.a(cropImageActivity, new f(cropImageActivity, bitmapB, 0), ProgressDialog.show(cropImageActivity, null, cropImageActivity.getResources().getString(2131887419), true, false), cropImageActivity.b)).start();
            }
        } catch (IllegalArgumentException e) {
            cropImageActivity.c(e);
            cropImageActivity.finish();
        }
    }

    public static void access$900(CropImageActivity cropImageActivity, Bitmap bitmap) {
        if (cropImageActivity.i != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = cropImageActivity.getContentResolver().openOutputStream(cropImageActivity.i);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                    }
                } catch (IOException e) {
                    cropImageActivity.c(e);
                    Objects.toString(cropImageActivity.i);
                }
                i.a(outputStreamOpenOutputStream);
                File fileB = i.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.h);
                File fileB2 = i.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.i);
                if (fileB != null && fileB2 != null) {
                    try {
                        ExifInterface exifInterface = new ExifInterface(fileB.getAbsolutePath());
                        ExifInterface exifInterface2 = new ExifInterface(fileB2.getAbsolutePath());
                        exifInterface2.setAttribute("Orientation", exifInterface.getAttribute("Orientation"));
                        exifInterface2.saveAttributes();
                    } catch (IOException unused) {
                    }
                }
                cropImageActivity.setResult(-1, new Intent().putExtra("output", cropImageActivity.i));
            } catch (Throwable th) {
                i.a(outputStreamOpenOutputStream);
                throw th;
            }
        }
        cropImageActivity.b.post(new g(cropImageActivity, bitmap, 0));
        cropImageActivity.finish();
    }

    public final int a(Uri uri) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                i.a(inputStreamOpenInputStream);
                int[] iArr = new int[1];
                GLES10.glGetIntegerv(3379, iArr, 0);
                int i2 = iArr[0];
                int iMin = i2 == 0 ? Message.FLAG_RET : Math.min(i2, Message.FLAG_ERR);
                while (true) {
                    if (options.outHeight / i <= iMin && options.outWidth / i <= iMin) {
                        return i;
                    }
                    i <<= 1;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                i.a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.soundcloud.android.crop.k
    public /* bridge */ /* synthetic */ void addLifeCycleListener(k.b bVar) {
        super.addLifeCycleListener(bVar);
    }

    public final Bitmap b(Rect rect, int i, int i2) throws Throwable {
        Bitmap bitmapDecodeRegion;
        Rect rect2;
        Bitmap bitmap;
        this.m.clear();
        l lVar = this.l;
        InputStream inputStream = null;
        bitmap = null;
        bitmap = null;
        Bitmap bitmap2 = null;
        InputStream inputStream2 = null;
        inputStream = null;
        if (lVar != null && (bitmap = lVar.a) != null) {
            bitmap.recycle();
            lVar.a = null;
        }
        System.gc();
        try {
            try {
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
                            matrix.mapRect(rectF, new RectF(rect));
                            float f = rectF.left;
                            float f2 = BitmapDescriptorFactory.HUE_RED;
                            float f3 = f < BitmapDescriptorFactory.HUE_RED ? width : BitmapDescriptorFactory.HUE_RED;
                            if (rectF.top < BitmapDescriptorFactory.HUE_RED) {
                                f2 = height;
                            }
                            rectF.offset(f3, f2);
                            rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        } else {
                            rect2 = rect;
                        }
                        try {
                            bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect2, new BitmapFactory.Options());
                            try {
                                if (rect2.width() > i || rect2.height() > i2) {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postScale(i / rect2.width(), i2 / rect2.height());
                                    bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                                }
                                i.a(inputStreamOpenInputStream);
                                return bitmapDecodeRegion;
                            } catch (IOException e) {
                                e = e;
                                inputStream = inputStreamOpenInputStream;
                                e.getMessage();
                                c(e);
                                i.a(inputStream);
                                return bitmapDecodeRegion;
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                bitmap2 = bitmapDecodeRegion;
                                throw new IllegalArgumentException("Rectangle " + rect2 + " is outside of the image (" + width + Constants.Symbol.COMMA + height + Constants.Symbol.COMMA + this.g + ")", e);
                            } catch (OutOfMemoryError e3) {
                                e = e3;
                                inputStream = inputStreamOpenInputStream;
                                e.getMessage();
                                c(e);
                                i.a(inputStream);
                                return bitmapDecodeRegion;
                            }
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStreamOpenInputStream;
                        i.a(inputStream2);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    bitmapDecodeRegion = bitmap2;
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    bitmapDecodeRegion = bitmap2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
            bitmapDecodeRegion = null;
        } catch (OutOfMemoryError e8) {
            e = e8;
            bitmapDecodeRegion = null;
        }
    }

    public final void c(Throwable th) {
        setResult(AEWVPasskey.ERROR_CODE_NOT_SUPPORT, new Intent().putExtra("error", th));
    }

    public boolean isSaving() {
        return this.j;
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
        ?? r0;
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
        this.m = cropImageView;
        cropImageView.context = this;
        cropImageView.setRecycler(new b());
        findViewById(2131362482).setOnClickListener(new c(this));
        findViewById(2131362500).setOnClickListener(new d(this));
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.c = extras.getInt("aspect_x");
            this.d = extras.getInt("aspect_y");
            this.e = extras.getInt("max_x");
            this.f = extras.getInt("max_y");
            this.i = (Uri) extras.getParcelable("output");
        }
        Uri data = intent.getData();
        this.h = data;
        ?? r2 = 0;
        if (data != null) {
            File fileB = i.b(this, getContentResolver(), this.h);
            if (fileB == null) {
                r0 = 0;
            } else {
                try {
                    int attributeInt = new ExifInterface(fileB.getAbsolutePath()).getAttributeInt("Orientation", 0);
                    if (attributeInt == 3) {
                        r0 = 180;
                    } else if (attributeInt == 6) {
                        r0 = 90;
                    } else if (attributeInt != 8) {
                        r0 = 0;
                    } else {
                        r0 = 270;
                    }
                } catch (IOException unused) {
                }
            }
            this.g = r0;
            try {
                try {
                    this.k = a(this.h);
                    inputStreamOpenInputStream = getContentResolver().openInputStream(this.h);
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = this.k;
                        this.l = new l(BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options), this.g);
                        r0 = inputStreamOpenInputStream;
                    } catch (IOException e) {
                        e = e;
                        e.getMessage();
                        c(e);
                        r0 = inputStreamOpenInputStream;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        e.getMessage();
                        c(e);
                        r0 = inputStreamOpenInputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    r2 = r0;
                    i.a(r2);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                inputStreamOpenInputStream = null;
            } catch (OutOfMemoryError e4) {
                e = e4;
                inputStreamOpenInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                i.a(r2);
                throw th;
            }
            i.a(r0);
        }
        if (this.l == null) {
            finish();
            return;
        }
        if (isFinishing()) {
            return;
        }
        this.m.setImageRotateBitmapResetBase(this.l, true);
        new Thread(new i.a(this, new e(this), ProgressDialog.show(this, null, getResources().getString(2131887420), true, false), this.b)).start();
    }

    @Override // com.soundcloud.android.crop.k, android.app.Activity
    public void onDestroy() {
        Bitmap bitmap;
        super.onDestroy();
        l lVar = this.l;
        if (lVar == null || (bitmap = lVar.a) == null) {
            return;
        }
        bitmap.recycle();
        lVar.a = null;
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
