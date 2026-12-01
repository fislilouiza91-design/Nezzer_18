package com.aliexpress.component.ship.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b$\u0010\u001bJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/aliexpress/component/ship/widget/ShippingFromView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/component/ship/widget/ShippingRadioGroup$a;", "listener", "Lkotlin/l;", "setOnShippingFromSelectListener", "(Lcom/aliexpress/component/ship/widget/ShippingRadioGroup$a;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "mEntries", "setEntries", "([Ljava/lang/CharSequence;)V", "getEntries", "()[Ljava/lang/CharSequence;", "mEntryValues", "setEntryValues", "getEntryValues", InitSecurityBridge.BLANK_STRING, "index", "setEntryIndex", "(I)V", "getEntryIndex", "()Ljava/lang/Integer;", InitSecurityBridge.BLANK_STRING, "countryName", "setCountryName", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "initDefaultCheckedItem", "hideCountrySelector", "()V", "component-ship_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShippingFromView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final TextView a;

    @Nullable
    public final TextView b;

    @Nullable
    public final ShippingRadioGroup c;

    @Nullable
    public CharSequence[] d;

    @Nullable
    public CharSequence[] e;

    @Nullable
    public Integer f;

    public ShippingFromView(@Nullable Context context) {
        this(context, null);
    }

    @Nullable
    public final CharSequence[] getEntries() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188864194") ? (CharSequence[]) iSurgeon.surgeon$dispatch("-1188864194", new Object[]{this}) : this.d;
    }

    @Nullable
    public final Integer getEntryIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "207897644") ? (Integer) iSurgeon.surgeon$dispatch("207897644", new Object[]{this}) : this.f;
    }

    @Nullable
    public final CharSequence[] getEntryValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-310972134") ? (CharSequence[]) iSurgeon.surgeon$dispatch("-310972134", new Object[]{this}) : this.e;
    }

    public final void hideCountrySelector() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27018712")) {
            iSurgeon.surgeon$dispatch("-27018712", new Object[]{this});
            return;
        }
        ShippingRadioGroup shippingRadioGroup = this.c;
        if (shippingRadioGroup == null) {
            return;
        }
        shippingRadioGroup.setVisibility(8);
    }

    public final void initDefaultCheckedItem(int index) {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864305219")) {
            iSurgeon.surgeon$dispatch("-1864305219", new Object[]{this, Integer.valueOf(index)});
            return;
        }
        if (index >= 0) {
            CharSequence[] charSequenceArr = this.d;
            if (index < (charSequenceArr != null ? charSequenceArr.length : 0)) {
                ShippingRadioGroup shippingRadioGroup = this.c;
                if (index < (shippingRadioGroup != null ? shippingRadioGroup.getChildCount() : 0)) {
                    if (shippingRadioGroup != null) {
                        shippingRadioGroup.initDefauleCheckItem(index);
                    }
                    CharSequence[] charSequenceArr2 = this.d;
                    setCountryName((charSequenceArr2 == null || (charSequence = charSequenceArr2[index]) == null) ? null : charSequence.toString());
                }
            }
        }
    }

    public final void setCountryName(@Nullable String countryName) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663902694")) {
            iSurgeon.surgeon$dispatch("-1663902694", new Object[]{this, countryName});
        } else {
            if (countryName == null || (textView = this.b) == null) {
                return;
            }
            textView.setText(countryName);
        }
    }

    public final void setEntries(@NotNull CharSequence[] mEntries) {
        ShippingRadioGroup shippingRadioGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874970808")) {
            iSurgeon.surgeon$dispatch("874970808", new Object[]{this, mEntries});
            return;
        }
        i.f(mEntries, "mEntries");
        this.d = mEntries;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1069387313")) {
            iSurgeon2.surgeon$dispatch("-1069387313", new Object[]{this, mEntries});
            return;
        }
        if (!(mEntries.length == 0)) {
            int length = mEntries.length;
            int i = 0;
            while (true) {
                shippingRadioGroup = this.c;
                if (i >= length) {
                    break;
                }
                ShippingRadioButton shippingRadioButton = new ShippingRadioButton(getContext(), i, mEntries[i].toString());
                if (shippingRadioGroup != null) {
                    shippingRadioGroup.addView(shippingRadioButton);
                }
                i++;
            }
            if (shippingRadioGroup == null) {
                return;
            }
            shippingRadioGroup.setVisibility(0);
        }
    }

    public final void setEntryIndex(int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617893226")) {
            iSurgeon.surgeon$dispatch("1617893226", new Object[]{this, Integer.valueOf(index)});
        } else {
            this.f = Integer.valueOf(index);
        }
    }

    public final void setEntryValues(@NotNull CharSequence[] mEntryValues) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394921052")) {
            iSurgeon.surgeon$dispatch("1394921052", new Object[]{this, mEntryValues});
        } else {
            i.f(mEntryValues, "mEntryValues");
            this.e = mEntryValues;
        }
    }

    public final void setOnShippingFromSelectListener(@NotNull ShippingRadioGroup.a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738186433")) {
            iSurgeon.surgeon$dispatch("1738186433", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ShippingRadioGroup shippingRadioGroup = this.c;
        if (shippingRadioGroup != null) {
            shippingRadioGroup.setOnShippingFromSelectListener(listener);
        }
    }

    public final void setSubtitle(@Nullable String subtitle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756122027")) {
            iSurgeon.surgeon$dispatch("1756122027", new Object[]{this, subtitle});
            return;
        }
        if (subtitle != null) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(subtitle);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }

    public ShippingFromView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(2131560713, (ViewGroup) this, true);
        this.b = (TextView) findViewById(2131366389);
        this.a = (TextView) findViewById(2131366390);
        this.c = (ShippingRadioGroup) findViewById(2131365809);
    }
}
