package com.aliexpress.android.order.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;
    public final long b;
    public final long c;

    @NotNull
    public final Dialog d;

    @NotNull
    public final TextView e;

    @NotNull
    public final EditText f;

    @NotNull
    public final LinearLayout g;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1495683993")) {
                iSurgeon.surgeon$dispatch("1495683993", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-222248886")) {
                iSurgeon.surgeon$dispatch("-222248886", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "156903914")) {
                iSurgeon.surgeon$dispatch("156903914", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
                return;
            }
            String string = charSequence != null ? charSequence.toString() : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            u.c(u.this, string);
        }
    }

    public u(@NotNull Context context, long j, long j2) {
        this.a = context;
        this.b = j;
        this.c = j2;
        Dialog dialog = new Dialog(context, 2131951677);
        this.d = dialog;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131230897);
        linearLayout.setPadding(f(12), f(16), f(12), f(12));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(Color.parseColor("#191919"));
        textView.setText(textView.getContext().getString(2131886719));
        TextView textView2 = new TextView(context);
        textView2.setGravity(8388611);
        textView2.setTextSize(13.0f);
        textView2.setTextColor(Color.parseColor("#666666"));
        this.e = textView2;
        EditText editText = new EditText(context);
        editText.setInputType(2);
        editText.setTextSize(13.0f);
        editText.setHint(editText.getContext().getString(2131886718, Long.valueOf(j2)));
        this.f = editText;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        this.g = linearLayout2;
        linearLayout.addView(textView, g());
        LinearLayout.LayoutParams layoutParamsG = g();
        layoutParamsG.topMargin = f(12);
        kotlin.l lVar = kotlin.l.a;
        linearLayout.addView(textView2, layoutParamsG);
        LinearLayout.LayoutParams layoutParamsG2 = g();
        layoutParamsG2.topMargin = f(12);
        linearLayout.addView(editText, layoutParamsG2);
        LinearLayout.LayoutParams layoutParamsG3 = g();
        layoutParamsG3.topMargin = f(16);
        linearLayout.addView(linearLayout2, layoutParamsG3);
        dialog.setContentView(linearLayout, new ViewGroup.LayoutParams(f(280), -2));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.4f;
            window.setAttributes(attributes);
            window.setLayout(-2, -2);
        }
        i(0L);
        editText.addTextChangedListener(new a());
    }

    public static void a(u uVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192868574")) {
            iSurgeon.surgeon$dispatch("192868574", new Object[]{uVar, view});
        } else {
            kotlin.jvm.internal.i.f(uVar, "this$0");
            uVar.e();
        }
    }

    public static void b(u uVar, kv1.l lVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005392807")) {
            iSurgeon.surgeon$dispatch("-2005392807", new Object[]{uVar, lVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(uVar, "this$0");
        Editable text = uVar.f.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() == 0) {
            return;
        }
        uVar.e();
        lVar.invoke(string);
    }

    public static final void c(u uVar, String str) {
        uVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010818401")) {
            iSurgeon.surgeon$dispatch("-1010818401", new Object[]{uVar, str});
            return;
        }
        if (str.length() == 0) {
            uVar.i(0L);
            return;
        }
        Long lI = kotlin.text.s.i(str);
        long jLongValue = lI != null ? lI.longValue() : 0L;
        long j = uVar.c;
        if (j > 0 && jLongValue > j) {
            EditText editText = uVar.f;
            editText.setText(String.valueOf(j));
            editText.setSelection(editText.length());
            jLongValue = j;
        }
        uVar.i(jLongValue);
    }

    public final TextView d(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605754546")) {
            return (TextView) iSurgeon.surgeon$dispatch("605754546", new Object[]{this, str, Boolean.valueOf(z)});
        }
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setTypeface(null, 1);
        textView.setGravity(17);
        if (z) {
            textView.setBackgroundResource(2131230898);
            textView.setTextColor(-1);
            return textView;
        }
        textView.setBackgroundResource(2131230899);
        textView.setTextColor(Color.parseColor("#191919"));
        return textView;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204149378")) {
            iSurgeon.surgeon$dispatch("1204149378", new Object[]{this});
            return;
        }
        try {
            this.d.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final int f(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "825042948") ? ((Integer) iSurgeon.surgeon$dispatch("825042948", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final LinearLayout.LayoutParams g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "744113471") ? (LinearLayout.LayoutParams) iSurgeon.surgeon$dispatch("744113471", new Object[]{this}) : new LinearLayout.LayoutParams(-1, -2);
    }

    public final void h(@NotNull kv1.l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349832025")) {
            iSurgeon.surgeon$dispatch("-349832025", new Object[]{this, lVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1901639247")) {
            iSurgeon2.surgeon$dispatch("-1901639247", new Object[]{this, lVar});
        } else {
            LinearLayout linearLayout = this.g;
            linearLayout.removeAllViews();
            Context context = this.a;
            String string = context.getString(2131886715);
            kotlin.jvm.internal.i.e(string, "context.getString(R.string.aeai_order_cancel)");
            TextView textViewD = d(string, false);
            textViewD.setOnClickListener(new s(this, 0));
            linearLayout.addView(textViewD, new LinearLayout.LayoutParams(0, f(36), 1.0f));
            linearLayout.addView(new View(context), new LinearLayout.LayoutParams(f(8), -1));
            String string2 = context.getString(2131886723);
            kotlin.jvm.internal.i.e(string2, "context.getString(R.string.aeai_order_save)");
            TextView textViewD2 = d(string2, true);
            textViewD2.setOnClickListener(new t(this, lVar));
            linearLayout.addView(textViewD2, new LinearLayout.LayoutParams(0, f(36), 1.0f));
        }
        try {
            this.d.show();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570279359")) {
            iSurgeon.surgeon$dispatch("-570279359", new Object[]{this, Long.valueOf(j)});
            return;
        }
        TextView textView = this.e;
        long j2 = this.b;
        if (j2 <= 0) {
            textView.setVisibility(8);
            return;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date((j * 86400000) + j2));
        textView.setVisibility(0);
        textView.setText(this.a.getString(2131886717, str));
    }
}
