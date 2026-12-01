package com.aliexpress.component.ahe.view.ai.multitext;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NativeMultiTextView extends View implements e5.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public boolean b;
    public AHELayout c;
    public e5.g d;
    public b e;

    public final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public boolean b;
        public final h6.a[] c;

        public a(h6.a[] aVarArr) {
            this.c = aVarArr;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1574999639")) {
                iSurgeon.surgeon$dispatch("-1574999639", new Object[]{this});
            } else {
                this.b = NativeMultiTextView.this.isPressed();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1134248248")) {
                iSurgeon.surgeon$dispatch("1134248248", new Object[]{this});
            } else {
                this.a = NativeMultiTextView.this.getWindowAttachCount();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116980378")) {
                iSurgeon.surgeon$dispatch("2116980378", new Object[]{this});
                return;
            }
            boolean z = this.b;
            NativeMultiTextView nativeMultiTextView = NativeMultiTextView.this;
            if (z == nativeMultiTextView.isPressed() && nativeMultiTextView.getParent() != null && this.a == nativeMultiTextView.getWindowAttachCount()) {
                boolean z2 = false;
                for (h6.a aVar : this.c) {
                    z2 = z2 || aVar.b(nativeMultiTextView);
                }
                nativeMultiTextView.b = z2;
            }
        }
    }

    public NativeMultiTextView(Context context) {
        super(context);
        this.b = false;
        this.d = null;
    }

    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353912509")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-353912509", new Object[]{this, aHEWidgetNode});
        }
        return null;
    }

    public e5.g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364129492")) {
            return (e5.g) iSurgeon.surgeon$dispatch("-1364129492", new Object[]{this});
        }
        if (this.d == null) {
            this.d = new e5.g();
        }
        return this.d;
    }

    public b getMultiTextRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1065685310") ? (b) iSurgeon.surgeon$dispatch("-1065685310", new Object[]{this}) : this.e;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-818698129") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-818698129", new Object[]{this}) : this.c;
    }

    public boolean handleSpanTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1852046511")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1852046511", new Object[]{this, motionEvent})).booleanValue();
        }
        b bVar = this.e;
        if (bVar != null) {
            int iF = bVar.f(motionEvent.getX(), motionEvent.getY());
            h6.b[] bVarArr = (h6.b[]) this.e.e(iF, iF, h6.b.class);
            if (bVarArr != null) {
                z = false;
                for (h6.b bVar2 : bVarArr) {
                    z = z || bVar2.a() != null;
                }
            } else {
                z = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                h6.a[] aVarArr = (h6.a[]) this.e.e(iF, iF, h6.a.class);
                if (aVarArr == null || aVarArr.length == 0) {
                    z2 = false;
                } else {
                    z2 = false;
                    for (h6.a aVar : aVarArr) {
                        z2 = z2 || aVar.a() != null;
                    }
                    if (z2) {
                        setPressed(true);
                        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1334376231")) {
                            iSurgeon2.surgeon$dispatch("1334376231", new Object[]{this, Long.valueOf(longPressTimeout), aVarArr});
                        } else {
                            this.b = false;
                            a aVar2 = new a(aVarArr);
                            this.a = aVar2;
                            aVar2.a();
                            this.a.b();
                            postDelayed(this.a, longPressTimeout);
                        }
                    }
                }
                if (z || z2) {
                    return true;
                }
            } else {
                if (action == 1) {
                    if (!this.b) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1883363130")) {
                            iSurgeon3.surgeon$dispatch("1883363130", new Object[]{this});
                        } else {
                            a aVar3 = this.a;
                            if (aVar3 != null) {
                                removeCallbacks(aVar3);
                            }
                        }
                        if (z) {
                            for (h6.b bVar3 : bVarArr) {
                                if (bVar3.a() != null) {
                                    bVar3.onClick(this);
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
        if (InstrumentAPI.support(iSurgeon, "898501155")) {
            iSurgeon.surgeon$dispatch("898501155", new Object[]{this, canvas});
            return;
        }
        b bVar = this.e;
        if (bVar == null) {
            return;
        }
        bVar.c(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155278138")) {
            iSurgeon.surgeon$dispatch("-155278138", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        AHELayout aHELayout = this.c;
        if (aHELayout == null) {
            super.onMeasure(i, i2);
        } else {
            aHELayout.dispatchMeasure(i, i2);
            setMeasuredDimension(this.c.getMeasuredWidthAndState(), this.c.getMeasuredHeightAndState());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210752612")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1210752612", new Object[]{this, motionEvent})).booleanValue();
        }
        if (handleSpanTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setMultiTextRender(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1802373526")) {
            iSurgeon.surgeon$dispatch("1802373526", new Object[]{this, bVar});
        } else {
            this.e = bVar;
        }
    }

    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641783001")) {
            iSurgeon.surgeon$dispatch("641783001", new Object[]{this, aHEWidgetNode});
        } else {
            this.c = (AHELayout) aHEWidgetNode;
        }
    }

    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976790633")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1976790633", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue();
        }
        return false;
    }

    public NativeMultiTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
        this.d = null;
    }

    public NativeMultiTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = false;
        this.d = null;
    }
}
