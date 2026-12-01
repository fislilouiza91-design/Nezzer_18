package com.aliexpress.component.ship.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.core.widget.TextViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.widget.ShippingRadioButton;
import com.aliexpress.service.utils.a;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010(\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010+\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/aliexpress/component/ship/widget/ShippingRadioButton;", "Landroid/widget/RadioButton;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", InitSecurityBridge.BLANK_STRING, "countryName", "(Landroid/content/Context;ILjava/lang/String;)V", "Lkotlin/l;", "setAttributes", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", InitSecurityBridge.BLANK_STRING, "checked", "setChecked", "(Z)V", "setDefaultItemChecked", "()V", "a", "Ljava/lang/String;", "getCountryName", "()Ljava/lang/String;", "setCountryName", "(Ljava/lang/String;)V", "b", "I", "getValueId", "()I", "setValueId", "(I)V", "valueId", "c", "Ljava/lang/Boolean;", "isCheckedAsDefaultItem", "()Ljava/lang/Boolean;", "setCheckedAsDefaultItem", "(Ljava/lang/Boolean;)V", "component-ship_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShippingRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShippingRadioButton.kt\ncom/aliexpress/component/ship/widget/ShippingRadioButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class ShippingRadioButton extends RadioButton {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String countryName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int valueId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Boolean isCheckedAsDefaultItem;

    public ShippingRadioButton(@Nullable Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public static void a(ShippingRadioButton shippingRadioButton, CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595434071")) {
            iSurgeon.surgeon$dispatch("-595434071", new Object[]{shippingRadioButton, compoundButton, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            if (i.a(shippingRadioButton.isCheckedAsDefaultItem, Boolean.TRUE)) {
                shippingRadioButton.isCheckedAsDefaultItem = Boolean.FALSE;
            } else if (compoundButton.getParent() instanceof ShippingRadioGroup) {
                ViewParent parent = compoundButton.getParent();
                i.d(parent, "null cannot be cast to non-null type com.aliexpress.component.ship.widget.ShippingRadioGroup");
                ((ShippingRadioGroup) parent).checkItem(shippingRadioButton.valueId, shippingRadioButton.countryName);
            }
        }
    }

    private final void setAttributes(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160490420")) {
            iSurgeon.surgeon$dispatch("1160490420", new Object[]{this, context});
            return;
        }
        TextViewCompat.f(this, 2131953079);
        setButtonDrawable((Drawable) null);
        setGravity(17);
        setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int iA = a.a(context, context.getResources().getDimension(2131166590));
        int iA2 = a.a(context, context.getResources().getDimension(2131166564));
        setPadding(iA, iA2, iA, iA2);
    }

    @Nullable
    public final String getCountryName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1765915282") ? (String) iSurgeon.surgeon$dispatch("-1765915282", new Object[]{this}) : this.countryName;
    }

    public final int getValueId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70363814") ? ((Integer) iSurgeon.surgeon$dispatch("-70363814", new Object[]{this})).intValue() : this.valueId;
    }

    @Nullable
    public final Boolean isCheckedAsDefaultItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1658779509") ? (Boolean) iSurgeon.surgeon$dispatch("1658779509", new Object[]{this}) : this.isCheckedAsDefaultItem;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(@Nullable Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1356301803")) {
            iSurgeon.surgeon$dispatch("1356301803", new Object[]{this, canvas});
            return;
        }
        if (isChecked()) {
            setTextColor(getContext().getResources().getColor(2131099914));
            setTypeface(Typeface.defaultFromStyle(1));
            setBackground(getContext().getResources().getDrawable(2131234092));
        } else {
            setTextColor(getContext().getResources().getColor(2131099903));
            setTypeface(Typeface.defaultFromStyle(0));
            setBackground(getContext().getResources().getDrawable(2131234091));
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958122628")) {
            iSurgeon.surgeon$dispatch("-958122628", new Object[]{this, Boolean.valueOf(checked)});
        } else {
            super.setChecked(checked);
            postInvalidate();
        }
    }

    public final void setCheckedAsDefaultItem(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148765091")) {
            iSurgeon.surgeon$dispatch("-148765091", new Object[]{this, bool});
        } else {
            this.isCheckedAsDefaultItem = bool;
        }
    }

    public final void setCountryName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208750136")) {
            iSurgeon.surgeon$dispatch("-1208750136", new Object[]{this, str});
        } else {
            this.countryName = str;
        }
    }

    public final void setDefaultItemChecked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485481560")) {
            iSurgeon.surgeon$dispatch("1485481560", new Object[]{this});
        } else {
            this.isCheckedAsDefaultItem = Boolean.TRUE;
            setChecked(true);
        }
    }

    public final void setValueId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341982704")) {
            iSurgeon.surgeon$dispatch("341982704", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.valueId = i;
        }
    }

    public ShippingRadioButton(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShippingRadioButton(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.valueId = -1;
        this.isCheckedAsDefaultItem = Boolean.FALSE;
        i.c(context);
        setAttributes(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShippingRadioButton(@Nullable Context context, int i, @NotNull String str) {
        this(context);
        i.f(str, "countryName");
        this.countryName = str;
        setText(str);
        this.valueId = i;
        setClickable(true);
        setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ie0.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ShippingRadioButton.a(this.a, compoundButton, z);
            }
        });
    }
}
