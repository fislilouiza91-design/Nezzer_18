package com.alibaba.felin.core.seekbar;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.aliexpress.app.d;
import dj.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinHintSeekBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dj.a f10042a;

    public FelinHintSeekBar(Context context) {
        super(context);
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i10) {
        if (isInEditMode()) {
            return;
        }
        dj.a aVar = new dj.a();
        aVar.f10055l = new FelinProgressHintDelegate.c();
        aVar.f10056m = new Handler();
        aVar.f10058o = new FelinProgressHintDelegate.a(aVar);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.G0, i10, 2131952084);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 2131559255);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        int i11 = typedArrayObtainStyledAttributes.getInt(5, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 2131952085);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        FelinProgressHintDelegate.b bVar = FelinProgressHintDelegate.f10043p;
        aVar.f10044a = this;
        aVar.f10048e = resourceId;
        aVar.f10049f = dimension;
        aVar.f10050g = z10;
        aVar.f10051h = z11;
        aVar.f10052i = i11;
        aVar.f10053j = resourceId2;
        aVar.f10054k = bVar;
        String strValueOf = String.valueOf(getProgress());
        View viewInflate = ((LayoutInflater) aVar.f10044a.getContext().getSystemService("layout_inflater")).inflate(aVar.f10048e, (ViewGroup) null);
        aVar.f10046c = viewInflate;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        TextView textView = (TextView) aVar.f10046c.findViewById(R.id.text1);
        aVar.f10047d = textView;
        if (strValueOf == null) {
            strValueOf = String.valueOf(aVar.f10044a.getProgress());
        }
        textView.setText(strValueOf);
        PopupWindow popupWindow = new PopupWindow(aVar.f10046c, -2, -2, false);
        aVar.f10045b = popupWindow;
        popupWindow.setAnimationStyle(aVar.f10053j);
        aVar.f10044a.addOnAttachStateChangeListener(new a(aVar, new b(aVar)));
        aVar.f10055l.f10060a = aVar;
        this.f10042a = aVar;
    }

    public FelinProgressHintDelegate getHintDelegate() {
        return this.f10042a;
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        dj.a aVar = this.f10042a;
        aVar.getClass();
        if (onSeekBarChangeListener instanceof FelinProgressHintDelegate.c) {
            aVar.f10055l = (FelinProgressHintDelegate.c) onSeekBarChangeListener;
        } else {
            aVar.f10055l.f10061b = onSeekBarChangeListener;
        }
        super.setOnSeekBarChangeListener(aVar.f10055l);
    }

    public FelinHintSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0);
    }

    public FelinHintSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(attributeSet, i10);
    }
}
