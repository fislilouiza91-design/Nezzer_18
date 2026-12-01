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
    public dj.a f12151a;

    public FelinHintSeekBar(Context context) {
        super(context);
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i12) {
        if (isInEditMode()) {
            return;
        }
        dj.a aVar = new dj.a();
        aVar.f12164l = new FelinProgressHintDelegate.c();
        aVar.f12165m = new Handler();
        aVar.f12167o = new FelinProgressHintDelegate.a(aVar);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.G0, i12, 2131952084);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 2131559255);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        int i13 = typedArrayObtainStyledAttributes.getInt(5, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 2131952085);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        FelinProgressHintDelegate.b bVar = FelinProgressHintDelegate.f12152p;
        aVar.f12153a = this;
        aVar.f12157e = resourceId;
        aVar.f12158f = dimension;
        aVar.f12159g = z12;
        aVar.f12160h = z13;
        aVar.f12161i = i13;
        aVar.f12162j = resourceId2;
        aVar.f12163k = bVar;
        String strValueOf = String.valueOf(getProgress());
        View viewInflate = ((LayoutInflater) aVar.f12153a.getContext().getSystemService("layout_inflater")).inflate(aVar.f12157e, (ViewGroup) null);
        aVar.f12155c = viewInflate;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        TextView textView = (TextView) aVar.f12155c.findViewById(R.id.text1);
        aVar.f12156d = textView;
        if (strValueOf == null) {
            strValueOf = String.valueOf(aVar.f12153a.getProgress());
        }
        textView.setText(strValueOf);
        PopupWindow popupWindow = new PopupWindow(aVar.f12155c, -2, -2, false);
        aVar.f12154b = popupWindow;
        popupWindow.setAnimationStyle(aVar.f12162j);
        aVar.f12153a.addOnAttachStateChangeListener(new a(aVar, new b(aVar)));
        aVar.f12164l.f12169a = aVar;
        this.f12151a = aVar;
    }

    public FelinProgressHintDelegate getHintDelegate() {
        return this.f12151a;
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        dj.a aVar = this.f12151a;
        aVar.getClass();
        if (onSeekBarChangeListener instanceof FelinProgressHintDelegate.c) {
            aVar.f12164l = (FelinProgressHintDelegate.c) onSeekBarChangeListener;
        } else {
            aVar.f12164l.f12170b = onSeekBarChangeListener;
        }
        super.setOnSeekBarChangeListener(aVar.f12164l);
    }

    public FelinHintSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0);
    }

    public FelinHintSeekBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(attributeSet, i12);
    }
}
