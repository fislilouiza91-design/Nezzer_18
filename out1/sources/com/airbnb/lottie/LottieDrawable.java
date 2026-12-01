package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f6400a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.airbnb.lottie.d f6401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.f f6402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<q> f6406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f6407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public ImageView.ScaleType f6408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public a7.b f6409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f6410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.b f6411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public a7.a f6412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.a f6413n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public s f6414o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6415p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public CompositionLayer f6416q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6417r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6418s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6419t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6420u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6421v;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    public class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6422a;

        public a(String str) {
            this.f6422a = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMinAndMaxFrame(this.f6422a);
        }
    }

    public class b implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f6425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f6426c;

        public b(String str, String str2, boolean z10) {
            this.f6424a = str;
            this.f6425b = str2;
            this.f6426c = z10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.n(this.f6424a, this.f6425b, this.f6426c);
        }
    }

    public class c implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f6429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LottieDrawable f6430c;

        public c(int i10, int i11, LottieDrawable lottieDrawable) {
            this.f6430c = lottieDrawable;
            this.f6428a = i10;
            this.f6429b = i11;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            this.f6430c.m(this.f6428a, this.f6429b);
        }
    }

    public class d implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f6431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f6432b;

        public d(float f10, float f11) {
            this.f6431a = f10;
            this.f6432b = f11;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.o(this.f6431a, this.f6432b);
        }
    }

    public class e implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6434a;

        public e(int i10) {
            this.f6434a = i10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setFrame(this.f6434a);
        }
    }

    public class f implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f6436a;

        public f(float f10) {
            this.f6436a = f10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setProgress(this.f6436a);
        }
    }

    public class g implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ KeyPath f6438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f6439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e7.c f6440c;

        public g(KeyPath keyPath, Object obj, e7.c cVar) {
            this.f6438a = keyPath;
            this.f6439b = obj;
            this.f6440c = cVar;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.a(this.f6438a, this.f6439b, this.f6440c);
        }
    }

    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            LottieDrawable lottieDrawable = LottieDrawable.this;
            CompositionLayer compositionLayer = lottieDrawable.f6416q;
            if (compositionLayer != null) {
                compositionLayer.setProgress(lottieDrawable.f6402c.c());
            }
        }
    }

    public class i implements q {
        public i() {
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.i();
        }
    }

    public class j implements q {
        public j() {
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.k();
        }
    }

    public class k implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6445a;

        public k(int i10) {
            this.f6445a = i10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMinFrame(this.f6445a);
        }
    }

    public class l implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f6447a;

        public l(float f10) {
            this.f6447a = f10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMinProgress(this.f6447a);
        }
    }

    public class m implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6449a;

        public m(int i10) {
            this.f6449a = i10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMaxFrame(this.f6449a);
        }
    }

    public class n implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f6451a;

        public n(float f10) {
            this.f6451a = f10;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMaxProgress(this.f6451a);
        }
    }

    public class o implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6453a;

        public o(String str) {
            this.f6453a = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMinFrame(this.f6453a);
        }
    }

    public class p implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6455a;

        public p(String str) {
            this.f6455a = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.q
        public final void run() {
            LottieDrawable.this.setMaxFrame(this.f6455a);
        }
    }

    public interface q {
        void run();
    }

    public LottieDrawable() {
        d7.f fVar = new d7.f();
        fVar.f12827c = 1.0f;
        fVar.f12828d = false;
        fVar.f12829e = 0L;
        fVar.f12830f = 0.0f;
        fVar.f12831g = 0;
        fVar.f12832h = -2.1474836E9f;
        fVar.f12833i = 2.1474836E9f;
        fVar.f12835k = false;
        this.f6402c = fVar;
        this.f6403d = 1.0f;
        this.f6404e = true;
        this.f6405f = false;
        new HashSet();
        this.f6406g = new ArrayList<>();
        h hVar = new h();
        this.f6407h = hVar;
        this.f6417r = 255;
        this.f6420u = true;
        this.f6421v = false;
        fVar.addUpdateListener(hVar);
    }

    @Nullable
    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private a7.a getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f6412m == null) {
            this.f6412m = new a7.a(getCallback(), this.f6413n);
        }
        return this.f6412m;
    }

    private a7.b getImageAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        a7.b bVar = this.f6409j;
        if (bVar != null) {
            Context context = getContext();
            Context context2 = bVar.f58a;
            if ((context != null || context2 != null) && !context2.equals(context)) {
                this.f6409j = null;
            }
        }
        if (this.f6409j == null) {
            this.f6409j = new a7.b(getCallback(), this.f6410k, this.f6411l, this.f6401b.f6461d);
        }
        return this.f6409j;
    }

    public final <T> void a(KeyPath keyPath, T t7, e7.c<T> cVar) {
        CompositionLayer compositionLayer = this.f6416q;
        if (compositionLayer == null) {
            this.f6406g.add(new g(keyPath, t7, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.COMPOSITION) {
            compositionLayer.addValueCallback(t7, cVar);
        } else if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(t7, cVar);
        } else {
            List<KeyPath> listJ = j(keyPath);
            for (int i10 = 0; i10 < listJ.size(); i10++) {
                listJ.get(i10).getResolvedElement().addValueCallback(t7, cVar);
            }
            zIsEmpty = true ^ listJ.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t7 == com.airbnb.lottie.m.f6514w) {
                setProgress(getProgress());
            }
        }
    }

    public final void c() {
        com.airbnb.lottie.d dVar = this.f6401b;
        JsonReader.a aVar = c7.s.f4672a;
        Rect rect = dVar.f6467j;
        List list = Collections.EMPTY_LIST;
        Layer layer = new Layer(list, dVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer.MatteType.NONE, null, false);
        com.airbnb.lottie.d dVar2 = this.f6401b;
        this.f6416q = new CompositionLayer(this, layer, dVar2.f6466i, dVar2);
    }

    public final void d() {
        this.f6406g.clear();
        this.f6402c.cancel();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f6421v = false;
        if (this.f6405f) {
            try {
                f(canvas);
            } catch (Throwable unused) {
                d7.e.f12826a.getClass();
            }
        } else {
            f(canvas);
        }
        com.airbnb.lottie.c.a();
    }

    public final void e() {
        d7.f fVar = this.f6402c;
        if (fVar.f12835k) {
            fVar.cancel();
        }
        this.f6401b = null;
        this.f6416q = null;
        this.f6409j = null;
        fVar.f12834j = null;
        fVar.f12832h = -2.1474836E9f;
        fVar.f12833i = 2.1474836E9f;
        invalidateSelf();
    }

    public final void f(@NonNull Canvas canvas) {
        float f10;
        float f11;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView.ScaleType scaleType2 = this.f6408i;
        Matrix matrix = this.f6400a;
        int iSave = -1;
        if (scaleType != scaleType2) {
            if (this.f6416q == null) {
                return;
            }
            float f12 = this.f6403d;
            float fMin = Math.min(canvas.getWidth() / this.f6401b.f6467j.width(), canvas.getHeight() / this.f6401b.f6467j.height());
            if (f12 > fMin) {
                f10 = this.f6403d / fMin;
            } else {
                fMin = f12;
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                iSave = canvas.save();
                float fWidth = this.f6401b.f6467j.width() / 2.0f;
                float fHeight = this.f6401b.f6467j.height() / 2.0f;
                float f13 = fWidth * fMin;
                float f14 = fHeight * fMin;
                canvas.translate((getScale() * fWidth) - f13, (getScale() * fHeight) - f14);
                canvas.scale(f10, f10, f13, f14);
            }
            matrix.reset();
            matrix.preScale(fMin, fMin);
            this.f6416q.draw(canvas, matrix, this.f6417r);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
                return;
            }
            return;
        }
        if (this.f6416q == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth2 = bounds.width() / this.f6401b.f6467j.width();
        float fHeight2 = bounds.height() / this.f6401b.f6467j.height();
        if (this.f6420u) {
            float fMin2 = Math.min(fWidth2, fHeight2);
            if (fMin2 < 1.0f) {
                f11 = 1.0f / fMin2;
                fWidth2 /= f11;
                fHeight2 /= f11;
            } else {
                f11 = 1.0f;
            }
            if (f11 > 1.0f) {
                iSave = canvas.save();
                float fWidth3 = bounds.width() / 2.0f;
                float fHeight3 = bounds.height() / 2.0f;
                float f15 = fWidth3 * fMin2;
                float f16 = fMin2 * fHeight3;
                canvas.translate(fWidth3 - f15, fHeight3 - f16);
                canvas.scale(f11, f11, f15, f16);
            }
        }
        matrix.reset();
        matrix.preScale(fWidth2, fHeight2);
        this.f6416q.draw(canvas, matrix, this.f6417r);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    @Nullable
    public final Bitmap g(String str) {
        a7.b imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            String str2 = imageAssetManager.f59b;
            com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) imageAssetManager.f61d.get(str);
            if (jVar != null) {
                Bitmap bitmap = jVar.f6491d;
                if (bitmap != null) {
                    return bitmap;
                }
                com.airbnb.lottie.b bVar = imageAssetManager.f60c;
                if (bVar != null) {
                    Bitmap bitmapFetchBitmap = bVar.fetchBitmap(jVar);
                    if (bitmapFetchBitmap != null) {
                        imageAssetManager.a(str, bitmapFetchBitmap);
                    }
                    return bitmapFetchBitmap;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                String str3 = jVar.f6490c;
                if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                        }
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(imageAssetManager.f58a.getAssets().open(str2 + str3), null, options);
                        PathMeasure pathMeasure = d7.i.f12838a;
                        int width = bitmapDecodeStream.getWidth();
                        int i10 = jVar.f6488a;
                        int i11 = jVar.f6489b;
                        if (width != i10 || bitmapDecodeStream.getHeight() != i11) {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateScaledBitmap;
                        }
                        imageAssetManager.a(str, bitmapDecodeStream);
                        return bitmapDecodeStream;
                    } catch (IOException unused) {
                        d7.e.f12826a.getClass();
                        HashSet hashSet = d7.d.f12825a;
                        if (!hashSet.contains("Unable to open asset.")) {
                            hashSet.add("Unable to open asset.");
                        }
                    }
                } else {
                    try {
                        byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        imageAssetManager.a(str, bitmapDecodeByteArray);
                        return bitmapDecodeByteArray;
                    } catch (IllegalArgumentException unused2) {
                        d7.e.f12826a.getClass();
                        HashSet hashSet2 = d7.d.f12825a;
                        if (!hashSet2.contains("data URL did not have correct base64 format.")) {
                            hashSet2.add("data URL did not have correct base64 format.");
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6417r;
    }

    public com.airbnb.lottie.d getComposition() {
        return this.f6401b;
    }

    public int getFrame() {
        return (int) this.f6402c.f12830f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f6410k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            return -1;
        }
        return (int) (getScale() * dVar.f6467j.height());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            return -1;
        }
        return (int) (getScale() * dVar.f6467j.width());
    }

    public float getMaxFrame() {
        return this.f6402c.d();
    }

    public float getMinFrame() {
        return this.f6402c.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Nullable
    public com.airbnb.lottie.q getPerformanceTracker() {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar != null) {
            return dVar.f6458a;
        }
        return null;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f6402c.c();
    }

    public int getRepeatCount() {
        return this.f6402c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f6402c.getRepeatMode();
    }

    public float getScale() {
        return this.f6403d;
    }

    public float getSpeed() {
        return this.f6402c.f12827c;
    }

    @Nullable
    public s getTextDelegate() {
        return this.f6414o;
    }

    @Nullable
    public final Typeface h(String str, String str2) {
        int i10;
        String strB;
        a7.a fontAssetManager = getFontAssetManager();
        if (fontAssetManager == null) {
            return null;
        }
        MutablePair<String> mutablePair = fontAssetManager.f51a;
        mutablePair.set(str, str2);
        HashMap map = fontAssetManager.f52b;
        Typeface typeface = (Typeface) map.get(mutablePair);
        if (typeface != null) {
            return typeface;
        }
        HashMap map2 = fontAssetManager.f53c;
        Typeface typefaceCreate = (Typeface) map2.get(str);
        if (typefaceCreate == null) {
            com.airbnb.lottie.a aVar = fontAssetManager.f55e;
            Typeface typefaceA = aVar != null ? aVar.a(str) : null;
            com.airbnb.lottie.a aVar2 = fontAssetManager.f55e;
            AssetManager assetManager = fontAssetManager.f54d;
            if (aVar2 != null && typefaceA == null && (strB = aVar2.b(str)) != null) {
                typefaceA = Typeface.createFromAsset(assetManager, strB);
            }
            if (typefaceA == null) {
                typefaceCreate = Typeface.createFromAsset(assetManager, "fonts/" + str + fontAssetManager.f56f);
            } else {
                typefaceCreate = typefaceA;
            }
            map2.put(str, typefaceCreate);
        }
        boolean zContains = str2.contains("Italic");
        boolean zContains2 = str2.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        if (typefaceCreate.getStyle() != i10) {
            typefaceCreate = Typeface.create(typefaceCreate, i10);
        }
        map.put(mutablePair, typefaceCreate);
        return typefaceCreate;
    }

    @MainThread
    public final void i() {
        if (this.f6416q == null) {
            this.f6406g.add(new i());
            return;
        }
        boolean z10 = this.f6404e;
        d7.f fVar = this.f6402c;
        if (z10 || getRepeatCount() == 0) {
            fVar.f12835k = true;
            boolean zF = fVar.f();
            for (Animator.AnimatorListener animatorListener : fVar.f12824b) {
                if (Build.VERSION.SDK_INT >= 26) {
                    animatorListener.onAnimationStart(fVar, zF);
                } else {
                    animatorListener.onAnimationStart(fVar);
                }
            }
            fVar.i((int) (fVar.f() ? fVar.d() : fVar.e()));
            fVar.f12829e = 0L;
            fVar.f12831g = 0;
            if (fVar.f12835k) {
                fVar.g(false);
                Choreographer.getInstance().postFrameCallback(fVar);
            }
        }
        if (this.f6404e) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        fVar.g(true);
        fVar.a(fVar.f());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f6421v) {
            return;
        }
        this.f6421v = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        d7.f fVar = this.f6402c;
        if (fVar == null) {
            return false;
        }
        return fVar.f12835k;
    }

    public final List<KeyPath> j(KeyPath keyPath) {
        if (this.f6416q == null) {
            d7.e.b("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f6416q.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    @MainThread
    public final void k() {
        if (this.f6416q == null) {
            this.f6406g.add(new j());
            return;
        }
        boolean z10 = this.f6404e;
        d7.f fVar = this.f6402c;
        if (z10 || getRepeatCount() == 0) {
            fVar.f12835k = true;
            fVar.g(false);
            Choreographer.getInstance().postFrameCallback(fVar);
            fVar.f12829e = 0L;
            if (fVar.f() && fVar.f12830f == fVar.e()) {
                fVar.f12830f = fVar.d();
            } else if (!fVar.f() && fVar.f12830f == fVar.d()) {
                fVar.f12830f = fVar.e();
            }
        }
        if (this.f6404e) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        fVar.g(true);
        fVar.a(fVar.f());
    }

    public final boolean l(com.airbnb.lottie.d dVar) {
        if (this.f6401b == dVar) {
            return false;
        }
        this.f6421v = false;
        e();
        this.f6401b = dVar;
        c();
        d7.f fVar = this.f6402c;
        boolean z10 = fVar.f12834j == null;
        fVar.f12834j = dVar;
        if (z10) {
            fVar.j((int) Math.max(fVar.f12832h, dVar.f6468k), (int) Math.min(fVar.f12833i, dVar.f6469l));
        } else {
            fVar.j((int) dVar.f6468k, (int) dVar.f6469l);
        }
        float f10 = fVar.f12830f;
        fVar.f12830f = 0.0f;
        fVar.i((int) f10);
        fVar.b();
        setProgress(fVar.getAnimatedFraction());
        setScale(this.f6403d);
        q();
        ArrayList<q> arrayList = this.f6406g;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            ((q) it.next()).run();
            it.remove();
        }
        arrayList.clear();
        dVar.f6458a.f6563a = this.f6418s;
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void m(int i10, int i11) {
        if (this.f6401b == null) {
            this.f6406g.add(new c(i10, i11, this));
        } else {
            this.f6402c.j(i10, i11 + 0.99f);
        }
    }

    public final void n(String str, String str2, boolean z10) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new b(str, str2, z10));
            return;
        }
        Marker markerC = dVar.c(str);
        if (markerC == null) {
            throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) markerC.startFrame;
        Marker markerC2 = this.f6401b.c(str2);
        if (str2 == null) {
            throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Cannot find marker with name ", str2, "."));
        }
        m(i10, (int) (markerC2.startFrame + (z10 ? 1.0f : 0.0f)));
    }

    public final void o(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new d(f10, f11));
            return;
        }
        int iD = (int) d7.h.d(dVar.f6468k, dVar.f6469l, f10);
        com.airbnb.lottie.d dVar2 = this.f6401b;
        m(iD, (int) d7.h.d(dVar2.f6468k, dVar2.f6469l, f11));
    }

    @Nullable
    public final Bitmap p(String str, @Nullable Bitmap bitmap) {
        Bitmap bitmap2;
        a7.b imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            d7.e.b("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        HashMap map = imageAssetManager.f61d;
        if (bitmap == null) {
            com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) map.get(str);
            bitmap2 = jVar.f6491d;
            jVar.f6491d = null;
        } else {
            Bitmap bitmap3 = ((com.airbnb.lottie.j) map.get(str)).f6491d;
            imageAssetManager.a(str, bitmap);
            bitmap2 = bitmap3;
        }
        invalidateSelf();
        return bitmap2;
    }

    public final void q() {
        if (this.f6401b == null) {
            return;
        }
        float scale = getScale();
        setBounds(0, 0, (int) (this.f6401b.f6467j.width() * scale), (int) (this.f6401b.f6467j.height() * scale));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i10) {
        this.f6417r = i10;
        invalidateSelf();
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f6419t = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        d7.e.b("Use addColorFilter instead.");
    }

    public void setFontAssetDelegate(com.airbnb.lottie.a aVar) {
        this.f6413n = aVar;
        a7.a aVar2 = this.f6412m;
        if (aVar2 != null) {
            aVar2.f55e = aVar;
        }
    }

    public void setFrame(int i10) {
        if (this.f6401b == null) {
            this.f6406g.add(new e(i10));
        } else {
            this.f6402c.i(i10);
        }
    }

    public void setImageAssetDelegate(com.airbnb.lottie.b bVar) {
        this.f6411l = bVar;
        a7.b bVar2 = this.f6409j;
        if (bVar2 != null) {
            bVar2.f60c = bVar;
        }
    }

    public void setImagesAssetsFolder(@Nullable String str) {
        this.f6410k = str;
    }

    public void setMaxFrame(int i10) {
        if (this.f6401b == null) {
            this.f6406g.add(new m(i10));
            return;
        }
        d7.f fVar = this.f6402c;
        fVar.j(fVar.f12832h, i10 + 0.99f);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new n(f10));
        } else {
            setMaxFrame((int) d7.h.d(dVar.f6468k, dVar.f6469l, f10));
        }
    }

    public void setMinAndMaxFrame(String str) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new a(str));
            return;
        }
        Marker markerC = dVar.c(str);
        if (markerC == null) {
            throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) markerC.startFrame;
        m(i10, ((int) markerC.durationFrames) + i10);
    }

    public void setMinFrame(int i10) {
        if (this.f6401b == null) {
            this.f6406g.add(new k(i10));
        } else {
            d7.f fVar = this.f6402c;
            fVar.j(i10, (int) fVar.f12833i);
        }
    }

    public void setMinProgress(float f10) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new l(f10));
        } else {
            setMinFrame((int) d7.h.d(dVar.f6468k, dVar.f6469l, f10));
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f6418s = z10;
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar != null) {
            dVar.f6458a.f6563a = z10;
        }
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new f(f10));
            return;
        }
        this.f6402c.i(d7.h.d(dVar.f6468k, dVar.f6469l, f10));
        com.airbnb.lottie.c.a();
    }

    public void setRepeatCount(int i10) {
        this.f6402c.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.f6402c.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f6405f = z10;
    }

    public void setScale(float f10) {
        this.f6403d = f10;
        q();
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        this.f6408i = scaleType;
    }

    public void setSpeed(float f10) {
        this.f6402c.f12827c = f10;
    }

    public void setSystemAnimationsAreEnabled(Boolean bool) {
        this.f6404e = bool.booleanValue();
    }

    public void setTextDelegate(s sVar) {
        this.f6414o = sVar;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void start() {
        i();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void stop() {
        this.f6406g.clear();
        d7.f fVar = this.f6402c;
        fVar.g(true);
        fVar.a(fVar.f());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void setMaxFrame(String str) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new p(str));
            return;
        }
        Marker markerC = dVar.c(str);
        if (markerC != null) {
            setMaxFrame((int) (markerC.startFrame + markerC.durationFrames));
            return;
        }
        throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Cannot find marker with name ", str, "."));
    }

    public void setMinFrame(String str) {
        com.airbnb.lottie.d dVar = this.f6401b;
        if (dVar == null) {
            this.f6406g.add(new o(str));
            return;
        }
        Marker markerC = dVar.c(str);
        if (markerC != null) {
            setMinFrame((int) markerC.startFrame);
            return;
        }
        throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Cannot find marker with name ", str, "."));
    }
}
