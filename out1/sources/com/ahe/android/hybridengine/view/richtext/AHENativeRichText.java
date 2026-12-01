package com.ahe.android.hybridengine.view.richtext;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import e5.g;
import e5.i;
import f6.f;
import h6.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeRichText extends View implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f5493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f5494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHELayout f5496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f5497e;

    public final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h6.a[] f5500c;

        public a(h6.a[] aVarArr) {
            this.f5500c = aVarArr;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-600547366")) {
                iSurgeon.surgeon$dispatch("-600547366", new Object[]{this});
            } else {
                this.f5499b = AHENativeRichText.this.isPressed();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1372422567")) {
                iSurgeon.surgeon$dispatch("1372422567", new Object[]{this});
            } else {
                this.f5498a = AHENativeRichText.this.getWindowAttachCount();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-613102519")) {
                iSurgeon.surgeon$dispatch("-613102519", new Object[]{this});
                return;
            }
            boolean z10 = this.f5499b;
            AHENativeRichText aHENativeRichText = AHENativeRichText.this;
            if (z10 == aHENativeRichText.isPressed() && aHENativeRichText.getParent() != null && this.f5498a == aHENativeRichText.getWindowAttachCount()) {
                boolean z11 = false;
                for (h6.a aVar : this.f5500c) {
                    z11 = z11 || aVar.b(aHENativeRichText);
                }
                aHENativeRichText.f5495c = z11;
            }
        }
    }

    public AHENativeRichText(Context context) {
        super(context);
        this.f5495c = false;
        this.f5497e = null;
    }

    @Override // e5.i
    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824878286")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1824878286", new Object[]{this, aHEWidgetNode});
        }
        return null;
    }

    @Override // e5.i
    public g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771916259")) {
            return (g) iSurgeon.surgeon$dispatch("-1771916259", new Object[]{this});
        }
        if (this.f5497e == null) {
            this.f5497e = new g();
        }
        return this.f5497e;
    }

    public f getRichTextRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-299499165") ? (f) iSurgeon.surgeon$dispatch("-299499165", new Object[]{this}) : this.f5493a;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1433589026") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1433589026", new Object[]{this}) : this.f5496d;
    }

    public boolean handleSpanTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788035842")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("788035842", new Object[]{this, motionEvent})).booleanValue();
        }
        f fVar = this.f5493a;
        if (fVar != null) {
            int iF = fVar.f(motionEvent.getX(), motionEvent.getY());
            b[] bVarArr = (b[]) this.f5493a.e(iF, iF, b.class);
            if (bVarArr != null) {
                z10 = false;
                for (b bVar : bVarArr) {
                    z10 = z10 || bVar.a() != null;
                }
            } else {
                z10 = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                h6.a[] aVarArr = (h6.a[]) this.f5493a.e(iF, iF, h6.a.class);
                if (aVarArr == null || aVarArr.length == 0) {
                    z11 = false;
                } else {
                    z11 = false;
                    for (h6.a aVar : aVarArr) {
                        z11 = z11 || aVar.a() != null;
                    }
                    if (z11) {
                        setPressed(true);
                        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-120250600")) {
                            iSurgeon2.surgeon$dispatch("-120250600", new Object[]{this, Long.valueOf(longPressTimeout), aVarArr});
                        } else {
                            this.f5495c = false;
                            a aVar2 = new a(aVarArr);
                            this.f5494b = aVar2;
                            aVar2.a();
                            this.f5494b.b();
                            postDelayed(this.f5494b, longPressTimeout);
                        }
                    }
                }
                if (z10 || z11) {
                    return true;
                }
            } else {
                if (action == 1) {
                    if (!this.f5495c) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "964011947")) {
                            iSurgeon3.surgeon$dispatch("964011947", new Object[]{this});
                        } else {
                            a aVar3 = this.f5494b;
                            if (aVar3 != null) {
                                removeCallbacks(aVar3);
                            }
                        }
                        if (z10) {
                            for (b bVar2 : bVarArr) {
                                if (bVar2.a() != null) {
                                    bVar2.onClick(this);
                                }
                            }
                        }
                    }
                    return true;
                }
                if (action == 3) {
                    setPressed(false);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198510738")) {
            iSurgeon.surgeon$dispatch("198510738", new Object[]{this, canvas});
            return;
        }
        f fVar = this.f5493a;
        if (fVar == null) {
            return;
        }
        fVar.a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026821963")) {
            iSurgeon.surgeon$dispatch("-1026821963", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        AHELayout aHELayout = this.f5496d;
        if (aHELayout == null) {
            super.onMeasure(i10, i11);
        } else {
            aHELayout.dispatchMeasure(i10, i11);
            setMeasuredDimension(this.f5496d.getMeasuredWidthAndState(), this.f5496d.getMeasuredHeightAndState());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816941845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1816941845", new Object[]{this, motionEvent})).booleanValue();
        }
        if (handleSpanTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setRichTextRender(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825725855")) {
            iSurgeon.surgeon$dispatch("-825725855", new Object[]{this, fVar});
        } else {
            this.f5493a = fVar;
        }
    }

    @Override // e5.i
    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239965622")) {
            iSurgeon.surgeon$dispatch("-1239965622", new Object[]{this, aHEWidgetNode});
        } else {
            this.f5496d = (AHELayout) aHEWidgetNode;
        }
    }

    @Override // e5.i
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287417190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-287417190", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue();
        }
        return false;
    }

    public AHENativeRichText(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5495c = false;
        this.f5497e = null;
    }

    public AHENativeRichText(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5495c = false;
        this.f5497e = null;
    }

    @RequiresApi(api = JSONToken.SET)
    public AHENativeRichText(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f5495c = false;
        this.f5497e = null;
    }
}
