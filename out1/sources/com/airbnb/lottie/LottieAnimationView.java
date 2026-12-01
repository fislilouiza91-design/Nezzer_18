package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.CompositionLayer;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    private static final k<Throwable> DEFAULT_FAILURE_LISTENER = new a();
    private static final String TAG = "LottieAnimationView";
    private String animationName;

    @RawRes
    private int animationResId;
    private boolean autoPlay;
    private int buildDrawingCacheDepth;
    private boolean cacheComposition;

    @Nullable
    private com.airbnb.lottie.d composition;

    @Nullable
    private p<com.airbnb.lottie.d> compositionTask;

    @Nullable
    private k<Throwable> failureListener;

    @DrawableRes
    private int fallbackResource;
    private boolean isInitialized;
    private final k<com.airbnb.lottie.d> loadedListener;
    private final LottieDrawable lottieDrawable;
    private Set<l> lottieOnCompositionLoadedListeners;
    private boolean playAnimationWhenShown;
    private RenderMode renderMode;
    private boolean wasAnimatingWhenDetached;
    private boolean wasAnimatingWhenNotShown;
    private final k<Throwable> wrappedFailureListener;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f6393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f6394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6395f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6396g;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f6390a = parcel.readString();
                savedState.f6392c = parcel.readFloat();
                savedState.f6393d = parcel.readInt() == 1;
                savedState.f6394e = parcel.readString();
                savedState.f6395f = parcel.readInt();
                savedState.f6396g = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f6390a);
            parcel.writeFloat(this.f6392c);
            parcel.writeInt(this.f6393d ? 1 : 0);
            parcel.writeString(this.f6394e);
            parcel.writeInt(this.f6395f);
            parcel.writeInt(this.f6396g);
        }
    }

    public static class a implements k<Throwable> {
        @Override // com.airbnb.lottie.k
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            PathMeasure pathMeasure = d7.i.f12838a;
            if (!(th3 instanceof SocketException) && !(th3 instanceof ClosedChannelException) && !(th3 instanceof InterruptedIOException) && !(th3 instanceof ProtocolException) && !(th3 instanceof SSLException) && !(th3 instanceof UnknownHostException) && !(th3 instanceof UnknownServiceException)) {
                d7.e.f12826a.getClass();
                return;
            }
            d7.e.f12826a.getClass();
            HashSet hashSet = d7.d.f12825a;
            if (hashSet.contains("Unable to load composition.")) {
                return;
            }
            hashSet.add("Unable to load composition.");
        }
    }

    public class b implements k<com.airbnb.lottie.d> {
        public b() {
        }

        @Override // com.airbnb.lottie.k
        public final void onResult(com.airbnb.lottie.d dVar) {
            LottieAnimationView.this.setComposition(dVar);
        }
    }

    public class c implements k<Throwable> {
        public c() {
        }

        @Override // com.airbnb.lottie.k
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            if (lottieAnimationView.fallbackResource != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.fallbackResource);
            }
            (lottieAnimationView.failureListener == null ? LottieAnimationView.DEFAULT_FAILURE_LISTENER : lottieAnimationView.failureListener).onResult(th3);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class d<T> extends e7.c<T> {
        @Override // e7.c
        public final Object a() {
            throw null;
        }
    }

    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6399a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f6399a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6399a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6399a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = RenderMode.AUTOMATIC;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(null, 2130969762);
    }

    private void cancelLoaderTask() {
        p<com.airbnb.lottie.d> pVar = this.compositionTask;
        if (pVar != null) {
            pVar.d(this.loadedListener);
            p<com.airbnb.lottie.d> pVar2 = this.compositionTask;
            k<Throwable> kVar = this.wrappedFailureListener;
            synchronized (pVar2) {
                pVar2.f6524b.remove(kVar);
            }
        }
    }

    private void clearComposition() {
        this.composition = null;
        this.lottieDrawable.e();
    }

    private void enableOrDisableHardwareLayer() {
        com.airbnb.lottie.d dVar;
        int i10 = e.f6399a[this.renderMode.ordinal()];
        int i11 = 2;
        if (i10 != 1 && (i10 == 2 || i10 != 3 || (((dVar = this.composition) != null && dVar.f6471n && Build.VERSION.SDK_INT < 28) || (dVar != null && dVar.f6472o > 4)))) {
            i11 = 1;
        }
        if (i11 != getLayerType()) {
            setLayerType(i11, null);
        }
    }

    private void init(@Nullable AttributeSet attributeSet, @AttrRes int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Y1, i10, 0);
        if (!isInEditMode()) {
            this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(1, true);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(10);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(6);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(16);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(6);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(16)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(5, 0));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.wasAnimatingWhenDetached = true;
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(8, false)) {
            this.lottieDrawable.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(13, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(12, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(15, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(7));
        setProgress(typedArrayObtainStyledAttributes.getFloat(9, 0.0f));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(4, false));
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            addValueCallback(new KeyPath("**"), m.f6516y, (e7.c<ColorFilter>) new e7.c(new r(typedArrayObtainStyledAttributes.getColor(3, 0), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.lottieDrawable.setScale(typedArrayObtainStyledAttributes.getFloat(14, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(11, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (getScaleType() != null) {
            this.lottieDrawable.setScaleType(getScaleType());
        }
        typedArrayObtainStyledAttributes.recycle();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        Context context = getContext();
        PathMeasure pathMeasure = d7.i.f12838a;
        lottieDrawable.setSystemAnimationsAreEnabled(Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f));
        enableOrDisableHardwareLayer();
        this.isInitialized = true;
    }

    private void setCompositionTask(p<com.airbnb.lottie.d> pVar) {
        clearComposition();
        cancelLoaderTask();
        pVar.c(this.loadedListener);
        pVar.b(this.wrappedFailureListener);
        this.compositionTask = pVar;
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.f6402c.addListener(animatorListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.f6402c.addUpdateListener(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(@NonNull l lVar) {
        if (this.composition != null) {
            lVar.a();
        }
        return this.lottieOnCompositionLoadedListeners.add(lVar);
    }

    public <T> void addValueCallback(KeyPath keyPath, T t7, e7.c<T> cVar) {
        this.lottieDrawable.a(keyPath, t7, cVar);
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z10) {
        this.buildDrawingCacheDepth++;
        super.buildDrawingCache(z10);
        if (this.buildDrawingCacheDepth == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z10) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.buildDrawingCacheDepth--;
        com.airbnb.lottie.c.a();
    }

    @MainThread
    public void cancelAnimation() {
        this.wasAnimatingWhenDetached = false;
        this.wasAnimatingWhenNotShown = false;
        this.playAnimationWhenShown = false;
        this.lottieDrawable.d();
        enableOrDisableHardwareLayer();
    }

    public void cleanup() {
        cancelLoaderTask();
        removeAllLottieOnCompositionLoadedListener();
        if (isAnimating()) {
            cancelAnimation();
        }
        clearComposition();
    }

    public void disableExtraScaleModeInFitXY() {
        this.lottieDrawable.f6420u = false;
    }

    public void enableMergePathsForKitKatAndAbove(boolean z10) {
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable.f6415p == z10) {
            return;
        }
        lottieDrawable.f6415p = z10;
        if (lottieDrawable.f6401b != null) {
            lottieDrawable.c();
        }
    }

    @Nullable
    public com.airbnb.lottie.d getComposition() {
        return this.composition;
    }

    public long getDuration() {
        com.airbnb.lottie.d dVar = this.composition;
        if (dVar != null) {
            return (long) dVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return this.lottieDrawable.getFrame();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.lottieDrawable.getImageAssetsFolder();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.getMaxFrame();
    }

    public float getMinFrame() {
        return this.lottieDrawable.getMinFrame();
    }

    @Nullable
    public q getPerformanceTracker() {
        return this.lottieDrawable.getPerformanceTracker();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.lottieDrawable.getProgress();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.getRepeatMode();
    }

    public float getScale() {
        return this.lottieDrawable.getScale();
    }

    public float getSpeed() {
        return this.lottieDrawable.getSpeed();
    }

    public boolean hasMasks() {
        CompositionLayer compositionLayer = this.lottieDrawable.f6416q;
        return compositionLayer != null && compositionLayer.hasMasks();
    }

    public boolean hasMatte() {
        CompositionLayer compositionLayer = this.lottieDrawable.f6416q;
        return compositionLayer != null && compositionLayer.hasMatte();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        d7.f fVar = this.lottieDrawable.f6402c;
        if (fVar == null) {
            return false;
        }
        return fVar.f12835k;
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.lottieDrawable.f6415p;
    }

    @Deprecated
    public void loop(boolean z10) {
        this.lottieDrawable.setRepeatCount(z10 ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.autoPlay || this.wasAnimatingWhenDetached) {
            playAnimation();
            this.autoPlay = false;
            this.wasAnimatingWhenDetached = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (isAnimating()) {
            cancelAnimation();
            this.wasAnimatingWhenDetached = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.f6390a;
        this.animationName = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.animationName);
        }
        int i10 = savedState.f6391b;
        this.animationResId = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(savedState.f6392c);
        if (savedState.f6393d) {
            playAnimation();
        }
        this.lottieDrawable.setImagesAssetsFolder(savedState.f6394e);
        setRepeatMode(savedState.f6395f);
        setRepeatCount(savedState.f6396g);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6390a = this.animationName;
        savedState.f6391b = this.animationResId;
        savedState.f6392c = this.lottieDrawable.getProgress();
        d7.f fVar = this.lottieDrawable.f6402c;
        boolean z10 = false;
        if (fVar == null ? false : fVar.f12835k) {
            z10 = true;
        } else {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (!ViewCompat.g.b(this) && this.wasAnimatingWhenDetached) {
                z10 = true;
            }
        }
        savedState.f6393d = z10;
        savedState.f6394e = this.lottieDrawable.getImageAssetsFolder();
        savedState.f6395f = this.lottieDrawable.getRepeatMode();
        savedState.f6396g = this.lottieDrawable.getRepeatCount();
        return savedState;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        if (this.isInitialized) {
            if (!isShown()) {
                if (isAnimating()) {
                    pauseAnimation();
                    this.wasAnimatingWhenNotShown = true;
                    return;
                }
                return;
            }
            if (this.wasAnimatingWhenNotShown) {
                resumeAnimation();
            } else if (this.playAnimationWhenShown) {
                playAnimation();
            }
            this.wasAnimatingWhenNotShown = false;
            this.playAnimationWhenShown = false;
        }
    }

    @MainThread
    public void pauseAnimation() {
        this.autoPlay = false;
        this.wasAnimatingWhenDetached = false;
        this.wasAnimatingWhenNotShown = false;
        this.playAnimationWhenShown = false;
        LottieDrawable lottieDrawable = this.lottieDrawable;
        lottieDrawable.f6406g.clear();
        lottieDrawable.f6402c.g(true);
        enableOrDisableHardwareLayer();
    }

    @MainThread
    public void playAnimation() {
        if (!isShown()) {
            this.playAnimationWhenShown = true;
        } else {
            this.lottieDrawable.i();
            enableOrDisableHardwareLayer();
        }
    }

    public void removeAllAnimatorListeners() {
        this.lottieDrawable.f6402c.removeAllListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.lottieOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        LottieDrawable lottieDrawable = this.lottieDrawable;
        d7.f fVar = lottieDrawable.f6402c;
        fVar.removeAllUpdateListeners();
        fVar.addUpdateListener(lottieDrawable.f6407h);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.f6402c.removeListener(animatorListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(@NonNull l lVar) {
        return this.lottieOnCompositionLoadedListeners.remove(lVar);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.f6402c.removeUpdateListener(animatorUpdateListener);
    }

    public List<KeyPath> resolveKeyPath(KeyPath keyPath) {
        return this.lottieDrawable.j(keyPath);
    }

    @MainThread
    public void resumeAnimation() {
        if (isShown()) {
            this.lottieDrawable.k();
            enableOrDisableHardwareLayer();
        } else {
            this.playAnimationWhenShown = false;
            this.wasAnimatingWhenNotShown = true;
        }
    }

    public void reverseAnimationSpeed() {
        d7.f fVar = this.lottieDrawable.f6402c;
        fVar.f12827c = -fVar.f12827c;
    }

    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(com.airbnb.lottie.e.a(str, new i(inputStream, str)));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.cacheComposition ? com.airbnb.lottie.e.e(getContext(), str) : com.airbnb.lottie.e.a(null, new f(getContext(), str, null)));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.lottieDrawable.setApplyingOpacityToLayersEnabled(z10);
    }

    public void setCacheComposition(boolean z10) {
        this.cacheComposition = z10;
    }

    public void setComposition(@NonNull com.airbnb.lottie.d dVar) {
        this.lottieDrawable.setCallback(this);
        this.composition = dVar;
        boolean zL = this.lottieDrawable.l(dVar);
        enableOrDisableHardwareLayer();
        if (getDrawable() != this.lottieDrawable || zL) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<l> it = this.lottieOnCompositionLoadedListeners.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void setFailureListener(@Nullable k<Throwable> kVar) {
        this.failureListener = kVar;
    }

    public void setFallbackResource(@DrawableRes int i10) {
        this.fallbackResource = i10;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.a aVar) {
        this.lottieDrawable.setFontAssetDelegate(aVar);
    }

    public void setFrame(int i10) {
        this.lottieDrawable.setFrame(i10);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.b bVar) {
        this.lottieDrawable.setImageAssetDelegate(bVar);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        cancelLoaderTask();
        super.setImageResource(i10);
    }

    public void setMaxFrame(int i10) {
        this.lottieDrawable.setMaxFrame(i10);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.lottieDrawable.setMaxProgress(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.setMinAndMaxFrame(str);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.lottieDrawable.o(f10, f11);
    }

    public void setMinFrame(int i10) {
        this.lottieDrawable.setMinFrame(i10);
    }

    public void setMinProgress(float f10) {
        this.lottieDrawable.setMinProgress(f10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.lottieDrawable.setPerformanceTrackingEnabled(z10);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.lottieDrawable.setProgress(f10);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.renderMode = renderMode;
        enableOrDisableHardwareLayer();
    }

    public void setRepeatCount(int i10) {
        this.lottieDrawable.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.lottieDrawable.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.lottieDrawable.setSafeMode(z10);
    }

    public void setScale(float f10) {
        this.lottieDrawable.setScale(f10);
        if (getDrawable() == this.lottieDrawable) {
            setImageDrawable(null);
            setImageDrawable(this.lottieDrawable);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable != null) {
            lottieDrawable.setScaleType(scaleType);
        }
    }

    public void setSpeed(float f10) {
        this.lottieDrawable.setSpeed(f10);
    }

    public void setTextDelegate(s sVar) {
        this.lottieDrawable.setTextDelegate(sVar);
    }

    @Nullable
    public Bitmap updateBitmap(String str, @Nullable Bitmap bitmap) {
        return this.lottieDrawable.p(str, bitmap);
    }

    public <T> void addValueCallback(KeyPath keyPath, T t7, e7.e<T> eVar) {
        this.lottieDrawable.a(keyPath, t7, new d());
    }

    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.setMaxFrame(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z10) {
        this.lottieDrawable.n(str, str2, z10);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.setMinFrame(str);
    }

    public void setAnimation(@RawRes int i10) {
        p<com.airbnb.lottie.d> pVarA;
        this.animationResId = i10;
        this.animationName = null;
        if (this.cacheComposition) {
            Context context = getContext();
            pVarA = com.airbnb.lottie.e.a(com.airbnb.lottie.e.g(i10, context), new h(new WeakReference(context), context.getApplicationContext(), i10));
        } else {
            Context context2 = getContext();
            HashMap map = com.airbnb.lottie.e.f6473a;
            pVarA = com.airbnb.lottie.e.a(null, new h(new WeakReference(context2), context2.getApplicationContext(), i10));
        }
        setCompositionTask(pVarA);
    }

    public void setMinAndMaxFrame(int i10, int i11) {
        this.lottieDrawable.m(i10, i11);
    }

    public void setAnimationFromUrl(String str, @Nullable String str2) {
        setCompositionTask(com.airbnb.lottie.e.a(str2, new f(getContext(), str, str2)));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = RenderMode.AUTOMATIC;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(attributeSet, 2130969762);
    }

    public void setAnimation(String str) {
        p<com.airbnb.lottie.d> pVarA;
        this.animationName = str;
        this.animationResId = 0;
        if (this.cacheComposition) {
            pVarA = com.airbnb.lottie.e.b(getContext(), str);
        } else {
            Context context = getContext();
            HashMap map = com.airbnb.lottie.e.f6473a;
            pVarA = com.airbnb.lottie.e.a(null, new g(context.getApplicationContext(), str, null));
        }
        setCompositionTask(pVarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = RenderMode.AUTOMATIC;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(attributeSet, i10);
    }
}
