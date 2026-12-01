package com.aliexpress.component.astudio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CustomViewPager extends ViewPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    boolean isScroll;
    private float mStartX;
    private float mStartY;
    private OnMockClickListener onMockClickListener;
    boolean useDown;

    public interface OnMockClickListener {
        void onClick();
    }

    public CustomViewPager(@NonNull Context context) {
        super(context);
        this.isScroll = false;
        this.useDown = false;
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
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnMockClickListener onMockClickListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834427443")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-834427443", new Object[]{this, motionEvent})).booleanValue();
        }
        super.onTouchEvent(motionEvent);
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() / 2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mStartX = motionEvent.getX();
            this.mStartY = motionEvent.getY();
            this.useDown = true;
            this.isScroll = false;
        } else if (action == 1) {
            if (!this.isScroll && this.useDown && (onMockClickListener = this.onMockClickListener) != null) {
                onMockClickListener.onClick();
            }
            this.useDown = false;
            this.isScroll = false;
        } else if (action == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float fAbs = Math.abs(x - this.mStartX);
            float fAbs2 = Math.abs(y - this.mStartY);
            float f = scaledTouchSlop;
            if (fAbs > f || fAbs2 > f) {
                this.isScroll = true;
            }
            if (fAbs > fAbs2) {
                return true;
            }
        }
        return false;
    }

    public void setOnMockClickListener(OnMockClickListener onMockClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606799191")) {
            iSurgeon.surgeon$dispatch("-1606799191", new Object[]{this, onMockClickListener});
        } else {
            this.onMockClickListener = onMockClickListener;
        }
    }

    public CustomViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isScroll = false;
        this.useDown = false;
    }
}
