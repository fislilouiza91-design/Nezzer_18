package com.aliexpress.component.ahe.view.snap;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GravitySnapRecyclerView extends OrientationAwareRecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final a p;
    public boolean q;

    public GravitySnapRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Boolean bool, Boolean bool2) {
        View viewB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005229486")) {
            iSurgeon.surgeon$dispatch("1005229486", new Object[]{this, bool, bool2});
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || (viewB = this.p.b(layoutManager, false)) == null) {
            return;
        }
        int childAdapterPosition = getChildAdapterPosition(viewB);
        if (bool.booleanValue()) {
            if (bool2.booleanValue()) {
                smoothScrollToPosition(childAdapterPosition + 1);
                return;
            } else {
                scrollToPosition(childAdapterPosition + 1);
                return;
            }
        }
        if (childAdapterPosition > 0) {
            if (bool2.booleanValue()) {
                smoothScrollToPosition(childAdapterPosition - 1);
            } else {
                scrollToPosition(childAdapterPosition - 1);
            }
        }
    }

    public void enableSnapping(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960155975")) {
            iSurgeon.surgeon$dispatch("-1960155975", new Object[]{this, bool});
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        a aVar = this.p;
        if (zBooleanValue) {
            aVar.attachToRecyclerView(this);
        } else {
            aVar.attachToRecyclerView(null);
        }
        this.q = bool.booleanValue();
    }

    public int getCurrentSnappedPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1022387551") ? ((Integer) iSurgeon.surgeon$dispatch("1022387551", new Object[]{this})).intValue() : this.p.d();
    }

    @NonNull
    public a getSnapHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748866269") ? (a) iSurgeon.surgeon$dispatch("-748866269", new Object[]{this}) : this.p;
    }

    public boolean isSnappingEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "383178272") ? ((Boolean) iSurgeon.surgeon$dispatch("383178272", new Object[]{this})).booleanValue() : this.q;
    }

    public void scrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127350143")) {
            iSurgeon.surgeon$dispatch("-2127350143", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (this.q && this.p.h(i)) {
                return;
            }
            super/*androidx.recyclerview.widget.RecyclerView*/.scrollToPosition(i);
        }
    }

    public void setSnapListener(@Nullable a.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726594591")) {
            iSurgeon.surgeon$dispatch("-1726594591", new Object[]{this, cVar});
        } else {
            this.p.n(cVar);
        }
    }

    public void smoothScrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394857009")) {
            iSurgeon.surgeon$dispatch("-1394857009", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (this.q && this.p.p(i)) {
                return;
            }
            super/*androidx.recyclerview.widget.RecyclerView*/.smoothScrollToPosition(i);
        }
    }

    public void snapToNextPosition(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883532005")) {
            iSurgeon.surgeon$dispatch("-1883532005", new Object[]{this, bool});
        } else {
            a(Boolean.TRUE, bool);
        }
    }

    public void snapToPreviousPosition(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360908129")) {
            iSurgeon.surgeon$dispatch("-360908129", new Object[]{this, bool});
        } else {
            a(Boolean.FALSE, bool);
        }
    }

    public GravitySnapRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GravitySnapRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.w1, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (i2 == 0) {
            this.p = new a(8388611);
        } else if (i2 == 1) {
            this.p = new a(48);
        } else if (i2 == 2) {
            this.p = new a(8388613);
        } else if (i2 == 3) {
            this.p = new a(80);
        } else if (i2 != 4) {
            this.p = new a(8388611);
        } else {
            this.p = new a(17);
        }
        this.p.o(typedArrayObtainStyledAttributes.getBoolean(5, false));
        this.p.m(typedArrayObtainStyledAttributes.getBoolean(2, false));
        this.p.k(typedArrayObtainStyledAttributes.getFloat(3, -1.0f));
        this.p.l(typedArrayObtainStyledAttributes.getFloat(4, 100.0f));
        enableSnapping(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, true)));
        typedArrayObtainStyledAttributes.recycle();
    }
}
