package com.aliexpress.android.globalhouyi.factory.view.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PenetrateFrame extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<WeakReference<View>> f20370e;

    public PenetrateFrame(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f20366a = 204;
        this.f20368c = true;
        this.f20369d = false;
        this.f20370e = new ArrayList();
        c(context);
    }

    public final boolean a(MotionEvent motionEvent) {
        List<WeakReference<View>> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214707428")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1214707428", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            if (motionEvent.getAction() == 0 || (list = this.f20370e) == null || list.isEmpty()) {
                this.f20370e = b(this);
            }
            if (!this.f20370e.isEmpty()) {
                for (WeakReference<View> weakReference : this.f20370e) {
                    Rect rect = new Rect();
                    if (weakReference.get() != null) {
                        weakReference.get().getGlobalVisibleRect(rect);
                        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                            return false;
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            f.h("determineTouchActingOnTextureSurfaceViews error", th2);
            return true;
        }
    }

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
    public final List b(PenetrateFrame penetrateFrame) {
        ISurgeon iSurgeon = $surgeonFlag;
        ViewGroup viewGroup = penetrateFrame;
        if (InstrumentAPI.support(iSurgeon, "-1834706436")) {
            return (List) iSurgeon.surgeon$dispatch("-1834706436", new Object[]{this, penetrateFrame});
        }
        while (true) {
            try {
                ViewParent parent = viewGroup.getParent();
                if (!(parent instanceof View)) {
                    ArrayList arrayList = new ArrayList();
                    d(viewGroup, arrayList);
                    return arrayList;
                }
                viewGroup = (ViewGroup) parent;
            } catch (Throwable th2) {
                f.h("findTextureAndSurfaceView error", th2);
                return new ArrayList();
            }
        }
    }

    public final void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928604334")) {
            iSurgeon.surgeon$dispatch("-1928604334", new Object[]{this, context});
        } else {
            setLayoutTransition(null);
        }
    }

    public final void d(View view, List<WeakReference<View>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659423999")) {
            iSurgeon.surgeon$dispatch("-1659423999", new Object[]{this, view, list});
            return;
        }
        try {
            if (!(view instanceof TextureView) && !(view instanceof SurfaceView)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        d(viewGroup.getChildAt(i12), list);
                    }
                    return;
                }
                return;
            }
            list.add(new WeakReference<>(view));
        } catch (Throwable th2) {
            f.h("internalSelectTextureViewAndSurfaceView error", th2);
        }
    }

    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338653578")) {
            iSurgeon.surgeon$dispatch("338653578", new Object[]{this});
        } else {
            removeAllViews();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958328189")) {
            iSurgeon.surgeon$dispatch("1958328189", new Object[]{this, canvas});
            return;
        }
        try {
            super.dispatchDraw(canvas);
            this.f20367b = true;
        } catch (Throwable th2) {
            f.h("PenetrateFrame.dispatchDraw.error", th2);
        }
    }

    public final int getPenetrateAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661223765") ? ((Integer) iSurgeon.surgeon$dispatch("-661223765", new Object[]{this})).intValue() : this.f20366a;
    }

    public Bitmap getSnapshot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001041496") ? (Bitmap) iSurgeon.surgeon$dispatch("-2001041496", new Object[]{this}) : getDrawingCache();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208237377")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1208237377", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            int i12 = this.f20366a;
            if (255 != i12) {
                if (i12 != 0) {
                    int x12 = (int) motionEvent.getX();
                    int y12 = (int) motionEvent.getY();
                    if (x12 >= 0 && y12 >= 0) {
                        if (motionEvent.getAction() == 0) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1175283111")) {
                                iSurgeon2.surgeon$dispatch("1175283111", new Object[]{this});
                            } else if (!this.f20368c || this.f20367b) {
                                destroyDrawingCache();
                                buildDrawingCache();
                                this.f20367b = false;
                            }
                        }
                        Bitmap snapshot = getSnapshot();
                        if (x12 <= snapshot.getWidth() && y12 <= snapshot.getHeight()) {
                            if (CommonSearchBar.STROKE_ALPHA_OPAQUE - Color.alpha(snapshot.getPixel(x12, y12)) > this.f20366a) {
                                if (this.f20369d) {
                                    return a(motionEvent);
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable th2) {
            f.h("PenetrateFrame.onInterceptTouchEvent.error", th2);
            return true;
        }
    }

    public void setFindTextureSurfaceViewRectWhenTouch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10397981")) {
            iSurgeon.surgeon$dispatch("10397981", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20369d = z12;
        }
    }

    public final void setPenetrateAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781826729")) {
            iSurgeon.surgeon$dispatch("-781826729", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 > 255) {
            i12 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        } else if (i12 < 0) {
            i12 = 0;
        }
        this.f20366a = i12;
        f.f("PenetrateFrame.setPenetrateAlpha.penetrateAlpha{%s}", Integer.valueOf(i12));
    }

    public void setUseCacheMark(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061199174")) {
            iSurgeon.surgeon$dispatch("-1061199174", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20368c = z12;
        }
    }

    public PenetrateFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20366a = 204;
        this.f20368c = true;
        this.f20369d = false;
        this.f20370e = new ArrayList();
        c(context);
    }

    public PenetrateFrame(Context context) {
        super(context);
        this.f20366a = 204;
        this.f20368c = true;
        this.f20369d = false;
        this.f20370e = new ArrayList();
        c(context);
    }
}
