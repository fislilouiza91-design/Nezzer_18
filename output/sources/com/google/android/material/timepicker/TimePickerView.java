package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f46122n = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MaterialButtonToggleGroup f46123m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i12 = TimePickerView.f46122n;
            TimePickerView.this.getClass();
        }
    }

    public class b implements MaterialButtonToggleGroup.e {
        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public final void a() {
            int i12 = TimePickerView.f46122n;
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void c() {
        if (this.f46123m.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.d(this);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            char c12 = ViewCompat.e.d(this) == 0 ? (char) 2 : (char) 1;
            HashMap<Integer, androidx.constraintlayout.widget.b.a> map = bVar.f2064c;
            if (map.containsKey(2131364993)) {
                androidx.constraintlayout.widget.b.a aVar = map.get(2131364993);
                switch (c12) {
                    case 1:
                        androidx.constraintlayout.widget.b.C0023b c0023b = aVar.f2068d;
                        c0023b.f2088i = -1;
                        c0023b.f2086h = -1;
                        c0023b.D = -1;
                        c0023b.J = -1;
                        break;
                    case 2:
                        androidx.constraintlayout.widget.b.C0023b c0023b2 = aVar.f2068d;
                        c0023b2.f2092k = -1;
                        c0023b2.f2090j = -1;
                        c0023b2.E = -1;
                        c0023b2.L = -1;
                        break;
                    case 3:
                        androidx.constraintlayout.widget.b.C0023b c0023b3 = aVar.f2068d;
                        c0023b3.f2094m = -1;
                        c0023b3.f2093l = -1;
                        c0023b3.F = -1;
                        c0023b3.K = -1;
                        break;
                    case 4:
                        androidx.constraintlayout.widget.b.C0023b c0023b4 = aVar.f2068d;
                        c0023b4.f2095n = -1;
                        c0023b4.f2096o = -1;
                        c0023b4.G = -1;
                        c0023b4.M = -1;
                        break;
                    case 5:
                        aVar.f2068d.f2097p = -1;
                        break;
                    case 6:
                        androidx.constraintlayout.widget.b.C0023b c0023b5 = aVar.f2068d;
                        c0023b5.f2098q = -1;
                        c0023b5.f2099r = -1;
                        c0023b5.I = -1;
                        c0023b5.O = -1;
                        break;
                    case 7:
                        androidx.constraintlayout.widget.b.C0023b c0023b6 = aVar.f2068d;
                        c0023b6.f2100s = -1;
                        c0023b6.f2101t = -1;
                        c0023b6.H = -1;
                        c0023b6.N = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i12) {
        super.onVisibilityChanged(view, i12);
        if (view == this && i12 == 0) {
            c();
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a aVar = new a();
        LayoutInflater.from(context).inflate(2131559947, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(2131364998);
        this.f46123m = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new b());
        Chip chip = (Chip) findViewById(2131365004);
        Chip chip2 = (Chip) findViewById(2131365001);
        c cVar = new c(new GestureDetector(getContext(), new com.google.android.material.timepicker.b(this)));
        chip.setOnTouchListener(cVar);
        chip2.setOnTouchListener(cVar);
        chip.setTag(2131366301, 12);
        chip2.setTag(2131366301, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }
}
