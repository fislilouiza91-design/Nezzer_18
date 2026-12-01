package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int n = 0;
    public final MaterialButtonToggleGroup m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = TimePickerView.n;
            TimePickerView.this.getClass();
        }
    }

    public class b implements MaterialButtonToggleGroup.e {
        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public final void a() {
            int i = TimePickerView.n;
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        if (this.m.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.d(this);
            WeakHashMap weakHashMap = ViewCompat.a;
            char c = ViewCompat.e.d(this) == 0 ? (char) 2 : (char) 1;
            HashMap map = bVar.c;
            if (map.containsKey(2131364993)) {
                androidx.constraintlayout.widget.b.a aVar = (androidx.constraintlayout.widget.b.a) map.get(2131364993);
                switch (c) {
                    case 1:
                        androidx.constraintlayout.widget.b.b bVar2 = aVar.d;
                        bVar2.i = -1;
                        bVar2.h = -1;
                        bVar2.D = -1;
                        bVar2.J = -1;
                        break;
                    case 2:
                        androidx.constraintlayout.widget.b.b bVar3 = aVar.d;
                        bVar3.k = -1;
                        bVar3.j = -1;
                        bVar3.E = -1;
                        bVar3.L = -1;
                        break;
                    case 3:
                        androidx.constraintlayout.widget.b.b bVar4 = aVar.d;
                        bVar4.m = -1;
                        bVar4.l = -1;
                        bVar4.F = -1;
                        bVar4.K = -1;
                        break;
                    case 4:
                        androidx.constraintlayout.widget.b.b bVar5 = aVar.d;
                        bVar5.n = -1;
                        bVar5.o = -1;
                        bVar5.G = -1;
                        bVar5.M = -1;
                        break;
                    case 5:
                        aVar.d.p = -1;
                        break;
                    case 6:
                        androidx.constraintlayout.widget.b.b bVar6 = aVar.d;
                        bVar6.q = -1;
                        bVar6.r = -1;
                        bVar6.I = -1;
                        bVar6.O = -1;
                        break;
                    case 7:
                        androidx.constraintlayout.widget.b.b bVar7 = aVar.d;
                        bVar7.s = -1;
                        bVar7.t = -1;
                        bVar7.H = -1;
                        bVar7.N = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAttachedToWindow() {
        super/*android.view.ViewGroup*/.onAttachedToWindow();
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onVisibilityChanged(@NonNull View view, int i) {
        super/*android.view.ViewGroup*/.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.OnClickListener aVar = new a();
        LayoutInflater.from(context).inflate(2131559947, (ViewGroup) this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(2131364998);
        this.m = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new b());
        AppCompatCheckBox appCompatCheckBox = (Chip) findViewById(2131365004);
        AppCompatCheckBox appCompatCheckBox2 = (Chip) findViewById(2131365001);
        View.OnTouchListener cVar = new c(new GestureDetector(getContext(), new com.google.android.material.timepicker.b(this)));
        appCompatCheckBox.setOnTouchListener(cVar);
        appCompatCheckBox2.setOnTouchListener(cVar);
        appCompatCheckBox.setTag(2131366301, 12);
        appCompatCheckBox2.setTag(2131366301, 10);
        appCompatCheckBox.setOnClickListener(aVar);
        appCompatCheckBox2.setOnClickListener(aVar);
    }
}
