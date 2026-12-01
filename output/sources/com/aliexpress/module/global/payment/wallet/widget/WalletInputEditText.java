package com.aliexpress.module.global.payment.wallet.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/aliexpress/module/global/payment/wallet/widget/WalletInputEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "getMyParent", "()Landroid/view/View;", "Landroid/graphics/Rect;", "rect", "Lkotlin/l;", "getFocusedRect", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Point;", "globalOffset", "", "getGlobalVisibleRect", "(Landroid/graphics/Rect;Landroid/graphics/Point;)Z", "requestRectangleOnScreen", "(Landroid/graphics/Rect;)Z", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View$OnFocusChangeListener;", "listener", "setOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "addOnFocusChangedListener", "removeOnFocusChangedListener", "module-global-payment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletInputEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletInputEditText.kt\ncom/aliexpress/module/global/payment/wallet/widget/WalletInputEditText\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1855#2,2:143\n*S KotlinDebug\n*F\n+ 1 WalletInputEditText.kt\ncom/aliexpress/module/global/payment/wallet/widget/WalletInputEditText\n*L\n61#1:143,2\n*E\n"})
public class WalletInputEditText extends TextInputEditText {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ArrayList f31129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Drawable f31130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Rect f31131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletInputEditText(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.f31131e = new Rect();
        c(context, null, 0);
    }

    public static void a(WalletInputEditText this$0, View view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233028961")) {
            iSurgeon.surgeon$dispatch("233028961", new Object[]{this$0, view, Boolean.valueOf(z12)});
            return;
        }
        i.f(this$0, "this$0");
        i.d(view, "null cannot be cast to non-null type android.widget.EditText");
        Editable text = ((EditText) view).getText();
        i.e(text, "v as EditText).text");
        this$0.d(this$0, z12, text);
    }

    public static void b(WalletInputEditText this$0, View view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658492692")) {
            iSurgeon.surgeon$dispatch("-1658492692", new Object[]{this$0, view, Boolean.valueOf(z12)});
            return;
        }
        i.f(this$0, "this$0");
        ArrayList arrayList = this$0.f31129c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z12);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View getMyParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176021105")) {
            return (View) iSurgeon.surgeon$dispatch("-176021105", new Object[]{this});
        }
        ViewParent parent = getParent();
        while (!(parent instanceof TextInputLayout) && parent != 0) {
            parent = parent.getParent();
        }
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public final void addOnFocusChangedListener(@NotNull View.OnFocusChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026714224")) {
            iSurgeon.surgeon$dispatch("-1026714224", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ArrayList arrayList = this.f31129c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f31129c = arrayList;
        }
        if (arrayList.contains(listener)) {
            return;
        }
        arrayList.add(listener);
    }

    public final void c(Context context, AttributeSet attributeSet, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1852005444")) {
            iSurgeon.surgeon$dispatch("-1852005444", new Object[]{this, context, attributeSet, Integer.valueOf(i12)});
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Z3, i12, 0);
            this.f31130d = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
        }
        Drawable drawable = this.f31130d;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            addTextChangedListener(new g(this));
            setOnFocusChangeListener(new e(this, 0));
        }
        super.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.module.global.payment.wallet.widget.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z12) {
                WalletInputEditText.b(this.f31138a, view, z12);
            }
        });
    }

    public final void d(EditText editText, boolean z12, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786380203")) {
            iSurgeon.surgeon$dispatch("-786380203", new Object[]{this, editText, Boolean.valueOf(z12), charSequence});
            return;
        }
        Drawable drawable = (!z12 || charSequence.length() <= 0) ? null : this.f31130d;
        if (i.a(drawable, getCompoundDrawables()[2])) {
            return;
        }
        editText.setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], drawable, getCompoundDrawables()[3]);
    }

    @Override // com.google.android.material.textfield.TextInputEditText, android.widget.TextView, android.view.View
    public void getFocusedRect(@Nullable Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84462451")) {
            iSurgeon.surgeon$dispatch("-84462451", new Object[]{this, rect});
            return;
        }
        super.getFocusedRect(rect);
        View myParent = getMyParent();
        Rect rect2 = this.f31131e;
        if (myParent != null) {
            myParent.getFocusedRect(rect2);
        }
        if (rect == null) {
            return;
        }
        rect.bottom = rect2.bottom;
    }

    @Override // com.google.android.material.textfield.TextInputEditText, android.view.View
    public boolean getGlobalVisibleRect(@Nullable Rect rect, @Nullable Point globalOffset) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374557556")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1374557556", new Object[]{this, rect, globalOffset})).booleanValue();
        }
        boolean globalVisibleRect = super.getGlobalVisibleRect(rect, globalOffset);
        View myParent = getMyParent();
        Rect rect2 = this.f31131e;
        if (myParent != null) {
            myParent.getGlobalVisibleRect(rect2, globalOffset);
        }
        if (rect == null) {
            return globalVisibleRect;
        }
        rect.bottom = rect2.bottom;
        return globalVisibleRect;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716726704")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("716726704", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if (event.getAction() == 0 && this.f31130d != null && event.getX() > getWidth() - getTotalPaddingRight() && event.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(event);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void removeOnFocusChangedListener(@NotNull View.OnFocusChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495715131")) {
            iSurgeon.surgeon$dispatch("495715131", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ArrayList arrayList = this.f31129c;
        if (arrayList != null) {
            arrayList.remove(listener);
        }
    }

    @Override // com.google.android.material.textfield.TextInputEditText, android.view.View
    public boolean requestRectangleOnScreen(@Nullable Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711063095")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("711063095", new Object[]{this, rect})).booleanValue();
        }
        boolean zRequestRectangleOnScreen = super.requestRectangleOnScreen(rect);
        View myParent = getMyParent();
        if (myParent != null) {
            int height = myParent.getHeight() - 10;
            int right = myParent.getRight();
            int height2 = myParent.getHeight();
            Rect rect2 = this.f31131e;
            rect2.set(0, height, right, height2);
            myParent.requestRectangleOnScreen(rect2, true);
        }
        return zRequestRectangleOnScreen;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(@Nullable View.OnFocusChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569015453")) {
            iSurgeon.surgeon$dispatch("-569015453", new Object[]{this, listener});
            return;
        }
        ArrayList arrayList = this.f31129c;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (listener != null) {
            addOnFocusChangedListener(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletInputEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f31131e = new Rect();
        c(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletInputEditText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        this.f31131e = new Rect();
        c(context, attributeSet, i12);
    }
}
