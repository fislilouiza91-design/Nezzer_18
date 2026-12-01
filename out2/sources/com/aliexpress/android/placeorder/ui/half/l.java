package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.usecase.half.PromoApplyIntent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(EditText editText, SemiSummaryData.PromoCodeDTO promoCodeDTO, SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1 semiSummaryLineBuilderKt$rebuildFoldChildren$1$1, View view) {
        Editable text;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762011299")) {
            iSurgeon.surgeon$dispatch("1762011299", new Object[]{editText, promoCodeDTO, semiSummaryLineBuilderKt$rebuildFoldChildren$1$1, view});
            return;
        }
        kotlin.jvm.internal.i.f(promoCodeDTO, "$promoCode");
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        if (com.aliexpress.android.placeorder.usecase.half.a.a(promoCodeDTO.couponCode, string) == PromoApplyIntent.SKIP) {
            return;
        }
        f(editText);
        String string2 = string != null ? w.X(string).toString() : null;
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        semiSummaryLineBuilderKt$rebuildFoldChildren$1$1.invoke(string2);
    }

    public static void b(EditText editText, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003072009")) {
            iSurgeon.surgeon$dispatch("2003072009", new Object[]{editText, view, Boolean.valueOf(z)});
        } else {
            editText.setSelected(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b A[PHI: r5
      0x007b: PHI (r5v8 java.lang.String) = (r5v4 java.lang.String), (r5v9 java.lang.String) binds: [B:38:0x0089, B:29:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    public static final void c(@NotNull LinearLayout linearLayout, @NotNull final SemiSummaryData.PromoCodeDTO promoCodeDTO, @Nullable String str, @NotNull final SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1 semiSummaryLineBuilderKt$rebuildFoldChildren$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167383980")) {
            iSurgeon.surgeon$dispatch("-167383980", new Object[]{linearLayout, promoCodeDTO, str, semiSummaryLineBuilderKt$rebuildFoldChildren$1$1});
            return;
        }
        kotlin.jvm.internal.i.f(linearLayout, "container");
        kotlin.jvm.internal.i.f(promoCodeDTO, "promoCode");
        View viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(2131559531, (ViewGroup) linearLayout, false);
        TextView textView = (TextView) viewInflate.findViewById(2131366319);
        if (textView != null) {
            String str2 = promoCodeDTO.tip;
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(str2);
        }
        final EditText editText = (EditText) viewInflate.findViewById(2131366317);
        String str3 = promoCodeDTO.inputPlaceholder;
        if (str3 != null) {
            if (w.E(str3)) {
                str3 = null;
            }
            if (str3 != null && editText != null) {
                editText.setHint(str3);
            }
        }
        String str4 = promoCodeDTO.couponCode;
        if (str4 == null) {
            str4 = promoCodeDTO.currentInputTxt;
            if (str4 != null || w.E(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str = str4;
            } else if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
        } else {
            if (w.E(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str4 = promoCodeDTO.currentInputTxt;
                if (str4 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    str = str4;
                } else if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
            } else {
                str = str4;
            }
        }
        if (editText != null) {
            editText.setText(str);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(2131366315);
        String str5 = promoCodeDTO.applyText;
        if (str5 != null) {
            String str6 = w.E(str5) ? null : str5;
            if (str6 != null && textView2 != null) {
                textView2.setText(str6);
            }
        }
        if (textView2 != null) {
            String str7 = promoCodeDTO.couponCode;
            textView2.setEnabled(!(str7 == null || w.E(str7)));
        }
        if (textView2 != null) {
            textView2.setSelected(!w.E(str));
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.half.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l.a(editText, promoCodeDTO, semiSummaryLineBuilderKt$rebuildFoldChildren$1$1, view);
                }
            });
        }
        if (editText != null) {
            editText.addTextChangedListener(new k(viewInflate, textView2));
        }
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.android.placeorder.ui.half.j
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    l.b(editText, view, z);
                }
            });
        }
        g(viewInflate, promoCodeDTO.resultTip);
        linearLayout.addView(viewInflate);
    }

    @NotNull
    public static final RemoteImageView d(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989903683")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-1989903683", new Object[]{context, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        RemoteImageView remoteImageView = new RemoteImageView(context);
        remoteImageView.setLayoutParams(new LinearLayout.LayoutParams(i(16, context), i(16, context)));
        remoteImageView.load(str);
        return remoteImageView;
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
    @NotNull
    public static final LinearLayout e(@NotNull Context context, @NotNull SemiSummaryData.LineBlock lineBlock) {
        Object obj;
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471456313")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("-471456313", new Object[]{context, lineBlock});
        }
        kotlin.jvm.internal.i.f(lineBlock, "block");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        com.aliexpress.android.placeorder.usecase.half.f fVar = com.aliexpress.android.placeorder.usecase.half.f.a;
        com.aliexpress.android.placeorder.usecase.half.k kVarI = fVar.i(lineBlock.style);
        String strB = fVar.b(lineBlock);
        TextView textView = new TextView(context);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (kVarI.e()) {
            try {
                charSequence = strB;
                obj = Result.constructor-impl(com.aliexpress.htmlspannable.a.a(textView, strB));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Object obj2 = strB;
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            charSequence = (CharSequence) obj2;
        }
        charSequence = strB;
        textView.setText(charSequence);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-118783594")) {
            iSurgeon2.surgeon$dispatch("-118783594", new Object[]{textView, kVarI});
        } else {
            try {
                textView.setTextColor(Color.parseColor(kVarI.b()));
                textView.setTypeface(Typeface.create(textView.getTypeface(), kVarI.a() ? 1 : 0));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            if (kVarI.d()) {
                textView.setPaintFlags(textView.getPaintFlags() | 16);
            }
            textView.setTextSize(1, kVarI.c());
        }
        String str = lineBlock.icon;
        if (str == null || w.E(str)) {
            linearLayout.addView(textView);
        } else if (com.aliexpress.android.placeorder.usecase.half.f.a.e(lineBlock.titlePrevious)) {
            linearLayout.addView(textView);
            linearLayout.addView(d(context, str), j(context));
        } else {
            linearLayout.addView(d(context, str));
            linearLayout.addView(textView, j(context));
        }
        return linearLayout;
    }

    public static final void f(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606207776")) {
            iSurgeon.surgeon$dispatch("-606207776", new Object[]{view});
            return;
        }
        if (view == null) {
            return;
        }
        try {
            view.clearFocus();
            Context context = view.getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            Result.constructor-impl(inputMethodManager != null ? Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2)) : null);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void g(@Nullable View view, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475086716")) {
            iSurgeon.surgeon$dispatch("1475086716", new Object[]{view, str});
            return;
        }
        if (str == null || w.E(str)) {
            str = null;
        }
        TextView textView = (TextView) view.findViewById(2131366318);
        if (textView != null) {
            textView.setText(str == null ? InitSecurityBridge.BLANK_STRING : str);
            textView.setVisibility(str == null ? 8 : 0);
        }
        EditText editText = (EditText) view.findViewById(2131366317);
        if (editText == null) {
            return;
        }
        editText.setActivated(str != null);
    }

    public static final int h(float f, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220214851") ? ((Integer) iSurgeon.surgeon$dispatch("-220214851", new Object[]{context, Float.valueOf(f)})).intValue() : (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int i(int i, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220211968") ? ((Integer) iSurgeon.surgeon$dispatch("-220211968", new Object[]{context, Integer.valueOf(i)})).intValue() : h(i, context);
    }

    @NotNull
    public static final LinearLayout.LayoutParams j(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446422165")) {
            return (LinearLayout.LayoutParams) iSurgeon.surgeon$dispatch("-1446422165", new Object[]{context});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(i(4, context));
        return layoutParams;
    }
}
