package com.aliexpress.component.ahe.view.snap;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class OrientationAwareRecyclerView extends AHENativeRecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public float m;
    public float n;
    public boolean o;

    public class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1566905737")) {
                iSurgeon.surgeon$dispatch("-1566905737", new Object[]{this, recyclerView, Integer.valueOf(i)});
            } else {
                super.onScrollStateChanged(recyclerView, i);
                OrientationAwareRecyclerView.this.o = i != 0;
            }
        }
    }

    public OrientationAwareRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zCanScrollVertically = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611502206")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("611502206", new Object[]{this, motionEvent})).booleanValue();
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return super/*androidx.recyclerview.widget.RecyclerView*/.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.m = motionEvent.getX();
            this.n = motionEvent.getY();
            if (this.o) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(1);
                return super/*androidx.recyclerview.widget.RecyclerView*/.onInterceptTouchEvent(motionEventObtain);
            }
        } else if (actionMasked == 2) {
            zCanScrollVertically = Math.abs(motionEvent.getY() - this.n) > Math.abs(motionEvent.getX() - this.m) ? layoutManager.canScrollVertically() : layoutManager.canScrollHorizontally();
        }
        if (zCanScrollVertically) {
            return super/*androidx.recyclerview.widget.RecyclerView*/.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.n = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.o = false;
        addOnScrollListener(new a());
    }
}
