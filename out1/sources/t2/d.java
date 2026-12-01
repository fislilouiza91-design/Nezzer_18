package t2;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.aliexpress.android.aeflash.health.v;
import java.io.IOException;
import java.util.ArrayList;
import n1.i;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends g implements t2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f15988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f15989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArgbEvaluator f15990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f15991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<t2.c.a> f15992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15993g;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            d.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            d.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            d.this.unscheduleSelf(runnable);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            ArrayList arrayList = new ArrayList(dVar.f15992f);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((t2.c.a) arrayList.get(i10)).a(dVar);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(d.this.f15992f);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((t2.c.a) arrayList.get(i10)).getClass();
            }
        }
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f15996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AnimatorSet f15997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f15998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.collection.a<Animator, String> f15999d;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public d(@Nullable Context context) {
        this.f15990d = null;
        this.f15991e = null;
        this.f15992f = null;
        this.f15993g = new a();
        this.f15989c = context;
        this.f15988b = new c();
    }

    private void setupColorAnimator(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i10 = 0; i10 < childAnimations.size(); i10++) {
                setupColorAnimator(childAnimations.get(i10));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f15990d == null) {
                    this.f15990d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f15990d);
            }
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.a(drawable, theme);
        }
    }

    @Override // t2.c
    public final void b(@NonNull t2.c.a aVar) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (aVar.f15987a == null) {
                aVar.f15987a = new t2.b((com.aliexpress.module.myae.floors.elitepopup.d) aVar);
            }
            v.c(animatedVectorDrawable, aVar.f15987a);
            return;
        }
        if (this.f15992f == null) {
            this.f15992f = new ArrayList<>();
        }
        if (this.f15992f.contains(aVar)) {
            return;
        }
        this.f15992f.add(aVar);
        if (this.f15991e == null) {
            this.f15991e = new b();
        }
        this.f15988b.f15997b.addListener(this.f15991e);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return p1.a.b.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        c cVar = this.f15988b;
        cVar.f15996a.draw(canvas);
        if (cVar.f15997b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.C0174a.a(drawable) : this.f15988b.f15996a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f15988b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.b.c(drawable) : this.f15988b.f15996a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f16003a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C0192d(this.f16003a.getConstantState());
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f15988b.f15996a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f15988b.f15996a.getIntrinsicWidth();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getOpacity() : this.f15988b.f15996a.getOpacity();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar;
        Animator animatorA;
        h hVar;
        int next;
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            cVar = this.f15988b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                XmlResourceParser xmlResourceParser = null;
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayD = i.d(resources, theme, attributeSet, t2.a.f15979e);
                    int resourceId = typedArrayD.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = h.f16004j;
                        if (Build.VERSION.SDK_INT >= 24) {
                            hVar = new h();
                            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
                            hVar.f16003a = androidx.core.content.res.a.C0015a.a(resources, resourceId, theme);
                            new h.C0193h(hVar.f16003a.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                hVar = new h();
                                hVar.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException | XmlPullParserException unused) {
                                hVar = null;
                            }
                        }
                        hVar.setAllowCaching(false);
                        hVar.setCallback(this.f15993g);
                        h hVar2 = cVar.f15996a;
                        if (hVar2 != null) {
                            hVar2.setCallback(null);
                        }
                        cVar.f15996a = hVar;
                    }
                    typedArrayD.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, t2.a.f15980f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f15989c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    XmlResourceParser animation = resources2.getAnimation(resourceId2);
                                    try {
                                        animatorA = e.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                        animation.close();
                                    } catch (IOException e10) {
                                        e = e10;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e11) {
                                        e = e11;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        xmlResourceParser = animation;
                                        if (xmlResourceParser != null) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (IOException e12) {
                                e = e12;
                            } catch (XmlPullParserException e13) {
                                e = e13;
                            }
                        }
                        animatorA.setTarget(cVar.f15996a.f16005b.f16055b.f16053o.get(string));
                        if (cVar.f15998c == null) {
                            cVar.f15998c = new ArrayList<>();
                            cVar.f15999d = new androidx.collection.a<>();
                        }
                        cVar.f15998c.add(animatorA);
                        cVar.f15999d.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (cVar.f15997b == null) {
            cVar.f15997b = new AnimatorSet();
        }
        cVar.f15997b.playTogether(cVar.f15998c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.C0174a.d(drawable) : this.f15988b.f15996a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f16003a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f15988b.f15997b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.isStateful() : this.f15988b.f15996a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f15988b.f15996a.setBounds(rect);
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.setLevel(i10) : this.f15988b.f15996a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.setState(iArr) : this.f15988b.f15996a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f15988b.f15996a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.C0174a.e(drawable, z10);
        } else {
            this.f15988b.f15996a.setAutoMirrored(z10);
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15988b.f15996a.setColorFilter(colorFilter);
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.g(drawable, i10);
        } else {
            this.f15988b.f15996a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.h(drawable, colorStateList);
        } else {
            this.f15988b.f15996a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.i(drawable, mode);
        } else {
            this.f15988b.f15996a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f15988b.f15996a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        c cVar = this.f15988b;
        if (cVar.f15997b.isStarted()) {
            return;
        }
        cVar.f15997b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f15988b.f15997b.end();
        }
    }

    /* JADX INFO: renamed from: t2.d$d, reason: collision with other inner class name */
    @RequiresApi(24)
    public static class C0192d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f16000a;

        public C0192d(Drawable.ConstantState constantState) {
            this.f16000a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f16000a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f16000a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f16000a.newDrawable();
            dVar.f16003a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f15993g);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f16000a.newDrawable(resources);
            dVar.f16003a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f15993g);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f16000a.newDrawable(resources, theme);
            dVar.f16003a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f15993g);
            return dVar;
        }
    }

    public d() {
        this(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
