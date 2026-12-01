package com.aliexpress.android.moduleaisku.ui.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.global.payment.ui.widgets.k0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuQuantityModifyView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STOCK_NODATA = -1;
    public TextView a;
    public int b;
    View bt_quantity_minus;
    View bt_quantity_minus_action;
    View bt_quantity_plus;
    View bt_quantity_plus_action;
    View bt_quantity_text_action;
    public int c;
    public int d;
    public int e;
    public Context f;
    public String g;
    public boolean h;
    public String i;
    public b j;

    public class a implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1105035830")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1105035830", new Object[]{this, textView, Integer.valueOf(i), keyEvent})).booleanValue();
            }
            AISkuQuantityModifyView aISkuQuantityModifyView = AISkuQuantityModifyView.this;
            if (i != 6 || x.c(aISkuQuantityModifyView.a.getText().toString())) {
                aISkuQuantityModifyView.setText(aISkuQuantityModifyView.b);
                return false;
            }
            try {
                int i2 = Integer.parseInt(aISkuQuantityModifyView.a.getText().toString());
                if (aISkuQuantityModifyView.c != -1 && i2 > aISkuQuantityModifyView.c) {
                    aISkuQuantityModifyView.b = aISkuQuantityModifyView.c;
                } else if (aISkuQuantityModifyView.b > aISkuQuantityModifyView.d) {
                    aISkuQuantityModifyView.b = aISkuQuantityModifyView.d;
                } else if (i2 < 1) {
                    aISkuQuantityModifyView.b = 1;
                } else {
                    aISkuQuantityModifyView.b = i2;
                }
            } catch (NumberFormatException e) {
                l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
            ((InputMethodManager) aISkuQuantityModifyView.f.getSystemService("input_method")).hideSoftInputFromWindow(aISkuQuantityModifyView.a.getWindowToken(), 0);
            if (aISkuQuantityModifyView.j != null) {
                aISkuQuantityModifyView.j.a(aISkuQuantityModifyView.b);
            }
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.b);
            return true;
        }
    }

    public interface b {
        void a(int i);

        boolean b();

        void c(int i);
    }

    public AISkuQuantityModifyView(Context context) {
        super(context);
        this.b = 1;
        this.c = -1;
        this.d = 9999;
        this.e = 1;
        this.h = true;
        c(context, null);
    }

    public static /* synthetic */ void a(AISkuQuantityModifyView aISkuQuantityModifyView) {
        b bVar = aISkuQuantityModifyView.j;
        if (bVar == null || !bVar.b()) {
            int i = aISkuQuantityModifyView.b;
            if (i > aISkuQuantityModifyView.e) {
                int i2 = i - 1;
                aISkuQuantityModifyView.b = i2;
                b bVar2 = aISkuQuantityModifyView.j;
                if (bVar2 != null) {
                    bVar2.a(i2);
                }
            } else {
                if (!TextUtils.isEmpty(aISkuQuantityModifyView.g)) {
                    ToastUtil.b(aISkuQuantityModifyView.getContext(), 1, aISkuQuantityModifyView.g);
                }
                aISkuQuantityModifyView.b = aISkuQuantityModifyView.e;
            }
            aISkuQuantityModifyView.d();
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.b);
            String str = aISkuQuantityModifyView.i;
            if (str != null) {
                ke.i.F(str, "QuantityMinus", new HashMap());
            }
        }
    }

    public static /* synthetic */ void b(AISkuQuantityModifyView aISkuQuantityModifyView) {
        b bVar = aISkuQuantityModifyView.j;
        if (bVar == null || !bVar.b()) {
            int i = aISkuQuantityModifyView.c;
            int iMin = 9999;
            if (i != -1 && i > 0) {
                iMin = Math.min(9999, i);
            }
            int i2 = aISkuQuantityModifyView.d;
            if (i2 > 0) {
                iMin = Math.min(iMin, i2);
            }
            int i3 = aISkuQuantityModifyView.b + 1;
            aISkuQuantityModifyView.b = i3;
            b bVar2 = aISkuQuantityModifyView.j;
            if (bVar2 != null) {
                bVar2.c(i3);
            }
            z zVar = z.a;
            if (!zVar.H()) {
                aISkuQuantityModifyView.d();
            }
            int i4 = aISkuQuantityModifyView.b;
            if (i4 > iMin) {
                aISkuQuantityModifyView.b = iMin;
            } else {
                b bVar3 = aISkuQuantityModifyView.j;
                if (bVar3 != null) {
                    bVar3.a(i4);
                }
            }
            if (zVar.H()) {
                aISkuQuantityModifyView.d();
            }
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.b);
            String str = aISkuQuantityModifyView.i;
            if (str != null) {
                ke.i.F(str, "QuantityPlus", new HashMap());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728400197")) {
            iSurgeon.surgeon$dispatch("728400197", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.setText(String.valueOf(i));
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564539117")) {
            iSurgeon.surgeon$dispatch("-564539117", new Object[]{this, context, attributeSet});
            return;
        }
        this.f = context;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131560740, (ViewGroup) null);
        this.bt_quantity_minus_action = viewInflate.findViewById(2131362440);
        this.bt_quantity_minus = viewInflate.findViewById(2131362439);
        this.bt_quantity_plus_action = viewInflate.findViewById(2131362442);
        this.bt_quantity_plus = viewInflate.findViewById(2131362441);
        this.bt_quantity_text_action = viewInflate.findViewById(2131367780);
        this.a = (TextView) viewInflate.findViewById(2131367779);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-920677071")) {
            iSurgeon2.surgeon$dispatch("-920677071", new Object[]{this, context, attributeSet});
        } else if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.c, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    if (!isInEditMode()) {
                        int color = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(2131100054));
                        float dimension = typedArrayObtainStyledAttributes.getDimension(3, getResources().getDimension(2131165472));
                        this.h = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        Typeface font = Typeface.DEFAULT;
                        try {
                            font = Build.VERSION.SDK_INT >= 26 ? typedArrayObtainStyledAttributes.getFont(2) : androidx.core.content.res.a.c(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
                        } catch (Exception e) {
                            l.d("AISkuQuantityModifyView", e, new Object[0]);
                        }
                        this.a.setTextColor(color);
                        this.a.setTextSize(0, dimension);
                        this.a.setTypeface(font);
                    }
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        setText(this.e);
        addView(viewInflate);
        this.bt_quantity_minus_action.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, 3));
        this.bt_quantity_plus_action.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 3));
        this.bt_quantity_text_action.setOnClickListener(new k0(this, 2));
        this.a.setOnEditorActionListener(new a());
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374840252")) {
            iSurgeon.surgeon$dispatch("-1374840252", new Object[]{this});
            return;
        }
        if (this.b == 1 && z.a.H()) {
            this.bt_quantity_minus_action.setEnabled(false);
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else if (this.b <= this.e) {
            this.bt_quantity_minus_action.setEnabled(!TextUtils.isEmpty(this.g));
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else {
            this.bt_quantity_minus_action.setEnabled(true);
            this.bt_quantity_minus_action.setContentDescription("minus, enabled");
            this.bt_quantity_minus.setEnabled(true);
        }
        int i = this.c;
        if ((i == -1 || i <= 0 || this.b < i) && this.b < this.d) {
            this.bt_quantity_plus_action.setEnabled(true);
            this.bt_quantity_plus_action.setContentDescription("plus, enabled");
            this.bt_quantity_plus.setEnabled(true);
        } else {
            this.bt_quantity_plus_action.setEnabled(!this.h);
            this.bt_quantity_plus_action.setContentDescription("plus, disabled");
            this.bt_quantity_plus.setEnabled(false);
        }
        if (this.b < this.d) {
            this.bt_quantity_text_action.setEnabled(true);
        } else {
            this.bt_quantity_text_action.setEnabled(false);
        }
    }

    public int getNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1555180800") ? ((Integer) iSurgeon.surgeon$dispatch("1555180800", new Object[]{this})).intValue() : this.b;
    }

    public void setData(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779791361")) {
            iSurgeon.surgeon$dispatch("1779791361", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        this.c = i2;
        if (i <= 0) {
            this.b = this.e;
        } else {
            this.b = i;
        }
        setText(this.b);
        d();
    }

    public void setLimitData(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41063849")) {
            iSurgeon.surgeon$dispatch("41063849", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (i3 >= 0) {
            this.d = i3;
        }
        this.e = i2;
        setData(i, i3);
    }

    public void setMinLimitToast(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613432437")) {
            iSurgeon.surgeon$dispatch("-1613432437", new Object[]{this, str});
        } else {
            this.g = str;
        }
    }

    public void setOnTextChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87199133")) {
            iSurgeon.surgeon$dispatch("87199133", new Object[]{this, bVar});
        } else {
            this.j = bVar;
        }
    }

    public void setTrackPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372080465")) {
            iSurgeon.surgeon$dispatch("-372080465", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public void setData(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661013214")) {
            iSurgeon.surgeon$dispatch("-661013214", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (i3 >= 0) {
            this.d = i3;
        }
        setData(i, i2);
    }

    public AISkuQuantityModifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 1;
        this.c = -1;
        this.d = 9999;
        this.e = 1;
        this.h = true;
        c(context, attributeSet);
    }
}
