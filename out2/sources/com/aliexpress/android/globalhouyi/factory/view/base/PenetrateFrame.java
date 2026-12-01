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
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PenetrateFrame extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public List<WeakReference<View>> e;

    public PenetrateFrame(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = SecExceptionCode.SEC_ERROR_STA_STORE_INCORRECT_DATA_FILE;
        this.c = true;
        this.d = false;
        this.e = new ArrayList();
        c(context);
    }

    public final boolean a(MotionEvent motionEvent) {
        List<WeakReference<View>> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214707428")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1214707428", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            if (motionEvent.getAction() == 0 || (list = this.e) == null || list.isEmpty()) {
                this.e = b(this);
            }
            if (!this.e.isEmpty()) {
                for (WeakReference<View> weakReference : this.e) {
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
        } catch (Throwable th) {
            f.h("determineTouchActingOnTextureSurfaceViews error", th);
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
            } catch (Throwable th) {
                f.h("findTextureAndSurfaceView error", th);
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
                    for (int i = 0; i < childCount; i++) {
                        d(viewGroup.getChildAt(i), list);
                    }
                    return;
                }
                return;
            }
            list.add(new WeakReference<>(view));
        } catch (Throwable th) {
            f.h("internalSelectTextureViewAndSurfaceView error", th);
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
            this.b = true;
        } catch (Throwable th) {
            f.h("PenetrateFrame.dispatchDraw.error", th);
        }
    }

    public final int getPenetrateAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661223765") ? ((Integer) iSurgeon.surgeon$dispatch("-661223765", new Object[]{this})).intValue() : this.a;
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
            int i = this.a;
            if (255 != i) {
                if (i != 0) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x >= 0 && y >= 0) {
                        if (motionEvent.getAction() == 0) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1175283111")) {
                                iSurgeon2.surgeon$dispatch("1175283111", new Object[]{this});
                            } else if (!this.c || this.b) {
                                destroyDrawingCache();
                                buildDrawingCache();
                                this.b = false;
                            }
                        }
                        Bitmap snapshot = getSnapshot();
                        if (x <= snapshot.getWidth() && y <= snapshot.getHeight()) {
                            if (CommonSearchBar.STROKE_ALPHA_OPAQUE - Color.alpha(snapshot.getPixel(x, y)) > this.a) {
                                if (this.d) {
                                    return a(motionEvent);
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            f.h("PenetrateFrame.onInterceptTouchEvent.error", th);
            return true;
        }
    }

    public void setFindTextureSurfaceViewRectWhenTouch(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10397981")) {
            iSurgeon.surgeon$dispatch("10397981", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void setPenetrateAlpha(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781826729")) {
            iSurgeon.surgeon$dispatch("-781826729", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i > 255) {
            i = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        } else if (i < 0) {
            i = 0;
        }
        this.a = i;
        f.f("PenetrateFrame.setPenetrateAlpha.penetrateAlpha{%s}", Integer.valueOf(i));
    }

    public void setUseCacheMark(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061199174")) {
            iSurgeon.surgeon$dispatch("-1061199174", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public PenetrateFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = SecExceptionCode.SEC_ERROR_STA_STORE_INCORRECT_DATA_FILE;
        this.c = true;
        this.d = false;
        this.e = new ArrayList();
        c(context);
    }

    public PenetrateFrame(Context context) {
        super(context);
        this.a = SecExceptionCode.SEC_ERROR_STA_STORE_INCORRECT_DATA_FILE;
        this.c = true;
        this.d = false;
        this.e = new ArrayList();
        c(context);
    }
}
