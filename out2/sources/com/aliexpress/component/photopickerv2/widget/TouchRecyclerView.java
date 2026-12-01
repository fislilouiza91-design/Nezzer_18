package com.aliexpress.component.photopickerv2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TouchRecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public View a;
    float firstY;
    float lastY;

    public interface a {
    }

    public TouchRecyclerView(@NonNull Context context) {
        super(context);
        this.firstY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.lastY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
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
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969761725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1969761725", new Object[]{this, motionEvent})).booleanValue();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lastY = motionEvent.getY();
        } else if (action == 1) {
            this.lastY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        } else if (action != 2) {
            if (action == 3) {
                this.lastY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            }
        } else if (motionEvent.getY() < this.lastY) {
            View view = this.a;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2136553250")) {
                ((Boolean) iSurgeon2.surgeon$dispatch("2136553250", new Object[]{this, view, Float.valueOf(x), Float.valueOf(y)})).booleanValue();
            } else if (view != null) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                int measuredWidth = view.getMeasuredWidth() + i;
                int measuredHeight = view.getMeasuredHeight() + i2;
                if (y >= i2 && y <= measuredHeight && x >= i) {
                    int i3 = (x > measuredWidth ? 1 : (x == measuredWidth ? 0 : -1));
                }
            }
        }
        return super/*android.view.ViewGroup*/.dispatchTouchEvent(motionEvent);
    }

    public void setDragScrollListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384300419")) {
            iSurgeon.surgeon$dispatch("-1384300419", new Object[]{this, aVar});
        }
    }

    public void setTouchView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210833285")) {
            iSurgeon.surgeon$dispatch("-210833285", new Object[]{this, view});
        } else {
            this.a = view;
        }
    }

    public TouchRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.firstY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.lastY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    public TouchRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.firstY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.lastY = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }
}
