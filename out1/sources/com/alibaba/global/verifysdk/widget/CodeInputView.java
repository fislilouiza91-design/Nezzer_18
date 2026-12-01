package com.alibaba.global.verifysdk.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.res.a;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 72\u00020\u0001:\u00018B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\nJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\u000f\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010*R0\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R0\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101¨\u00069"}, d2 = {"Lcom/alibaba/global/verifysdk/widget/CodeInputView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/l;", "getClipboardText", "()V", CodeInputView.EMPTY_TEXT, "count", CodeInputView.EMPTY_TEXT, "mask", CodeInputView.EMPTY_TEXT, "size", "initCount", "(IZF)V", "showSoftKeyboard", "()Z", "hideSoftKeyboard", CodeInputView.EMPTY_TEXT, "str", "setError", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/drawable/Drawable;", "input", AHERecyclerLayout.LOAD_MORE_EMPTY, "error", "setItemBg", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "clearCode", "enable", "setEnabled", "(Z)V", "backspace", CodeInputView.EMPTY_TEXT, "getCode", "()Ljava/lang/String;", "dpValue", "dp2px", "(Landroid/content/Context;F)I", "Lkotlin/Function1;", "j", "Lkv1/l;", "getInputAction", "()Lkv1/l;", "setInputAction", "(Lkv1/l;)V", "inputAction", "k", "getBackspaceAction", "setBackspaceAction", "backspaceAction", "Companion", "a", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodeInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodeInputView.kt\ncom/alibaba/global/verifysdk/widget/CodeInputView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,246:1\n1855#2,2:247\n1855#2,2:249\n1064#3,2:251\n*S KotlinDebug\n*F\n+ 1 CodeInputView.kt\ncom/alibaba/global/verifysdk/widget/CodeInputView\n*L\n162#1:247,2\n183#1:249,2\n223#1:251,2\n*E\n"})
public class CodeInputView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EMPTY_TEXT = "";

    @NotNull
    public static final String MASK_TEXT = "*";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final tk.c f12655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f12656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f12657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f12658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayList f12660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Typeface f12661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public l<? super Integer, kotlin.l> inputAction;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public l<? super Integer, kotlin.l> backspaceAction;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12664l;

    public static final class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1248666078")) {
                iSurgeon.surgeon$dispatch("1248666078", new Object[]{this, editable});
            } else {
                CodeInputView.this.c(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-649521883")) {
                iSurgeon.surgeon$dispatch("-649521883", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1089283141")) {
                iSurgeon.surgeon$dispatch("1089283141", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public static final class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1250590438")) {
                iSurgeon.surgeon$dispatch("-1250590438", new Object[]{this, view});
            } else {
                CodeInputView.this.showSoftKeyboard();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CodeInputView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(CodeInputView codeInputView, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637848543")) {
            iSurgeon.surgeon$dispatch("637848543", new Object[]{codeInputView, textView});
            return;
        }
        i.f(codeInputView, "this$0");
        if (codeInputView.f12664l) {
            textView.setText("*");
        } else {
            codeInputView.f12664l = true;
        }
    }

    public static boolean b(CodeInputView codeInputView, View view, int i10, KeyEvent keyEvent) {
        l<? super Integer, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012400633")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2012400633", new Object[]{codeInputView, view, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        if (i10 == 67 && keyEvent.getAction() == 0 && (lVar = codeInputView.backspaceAction) != null) {
            String code = codeInputView.getCode();
            lVar.invoke(Integer.valueOf(code != null ? code.length() : 0));
        }
        return false;
    }

    private final void getClipboardText() {
        tk.c cVar = this.f12655c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441132026")) {
            iSurgeon.surgeon$dispatch("-441132026", new Object[]{this});
            return;
        }
        try {
            Object systemService = getContext().getSystemService("clipboard");
            i.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null) {
                    for (int i10 = 0; i10 < text.length(); i10++) {
                        if (Character.isDigit(text.charAt(i10))) {
                        }
                    }
                    if (text.length() == this.f12653a) {
                        cVar.f16209a.setText(text);
                        cVar.f16209a.setSelection(this.f12653a);
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("textCopy", EMPTY_TEXT));
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public static /* synthetic */ void initCount$default(CodeInputView codeInputView, int i10, boolean z10, float f10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initCount");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            f10 = 42.0f;
        }
        codeInputView.initCount(i10, z10, f10);
    }

    public final void backspace() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156693384")) {
            iSurgeon.surgeon$dispatch("-156693384", new Object[]{this});
            return;
        }
        tk.c cVar = this.f12655c;
        int length = cVar.f16209a.length();
        if (length > 0) {
            Editable text = cVar.f16209a.getText();
            CharSequence charSequenceSubSequence = text != null ? text.subSequence(0, length - 1) : null;
            cVar.f16209a.setText(charSequenceSubSequence);
            c(charSequenceSubSequence);
            cVar.f16209a.setSelection(length - 1);
            cVar.f16209a.requestFocus();
        }
    }

    public final void c(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053606150")) {
            iSurgeon.surgeon$dispatch("1053606150", new Object[]{this, charSequence});
            return;
        }
        if (charSequence == null) {
            return;
        }
        this.f12655c.f16211c.setVisibility(8);
        ArrayList arrayList = this.f12660h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            TextView textView = (TextView) arrayList.get(i10);
            if (i10 > charSequence.length() - 1) {
                textView.setText(EMPTY_TEXT);
                d(textView, true);
            } else {
                if (!i.a(textView.getText(), "*")) {
                    textView.setText(String.valueOf(charSequence.charAt(i10)));
                    if (this.f12654b) {
                        textView.postDelayed(new com.aliexpress.android.aeaicart.usecase.g(this, textView, 3), 80L);
                    }
                }
                d(textView, false);
            }
        }
        l<? super Integer, kotlin.l> lVar = this.inputAction;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(charSequence.length()));
        }
    }

    public final void clearCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441629379")) {
            iSurgeon.surgeon$dispatch("-441629379", new Object[]{this});
            return;
        }
        hideSoftKeyboard();
        this.f12664l = false;
        tk.c cVar = this.f12655c;
        cVar.f16209a.clearFocus();
        cVar.f16209a.setText(EMPTY_TEXT);
        Iterator it = this.f12660h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.f12657e);
        }
    }

    public final void d(TextView textView, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257633287")) {
            iSurgeon.surgeon$dispatch("-1257633287", new Object[]{this, textView, Boolean.valueOf(z10)});
        } else if (z10) {
            textView.setBackground(this.f12657e);
        } else {
            textView.setBackground(this.f12656d);
        }
    }

    public int dp2px(@NotNull Context context, float dpValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477437548")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-477437548", new Object[]{this, context, Float.valueOf(dpValue)})).intValue();
        }
        i.f(context, "context");
        try {
            return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) (dpValue + 0.5f);
        }
    }

    @Nullable
    public final l<Integer, kotlin.l> getBackspaceAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995615800") ? (l) iSurgeon.surgeon$dispatch("-1995615800", new Object[]{this}) : this.backspaceAction;
    }

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263733620")) {
            return (String) iSurgeon.surgeon$dispatch("-263733620", new Object[]{this});
        }
        Editable text = this.f12655c.f16209a.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    @Nullable
    public final l<Integer, kotlin.l> getInputAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "99079187") ? (l) iSurgeon.surgeon$dispatch("99079187", new Object[]{this}) : this.inputAction;
    }

    public final void hideSoftKeyboard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448754144")) {
            iSurgeon.surgeon$dispatch("448754144", new Object[]{this});
            return;
        }
        try {
            IBinder windowToken = this.f12655c.f16209a.getWindowToken();
            Boolean bool = null;
            if (windowToken != null) {
                try {
                    Object systemService = getContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    obj = Result.constructor-impl(inputMethodManager != null ? Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(windowToken, 0)) : null);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(g.a(th2));
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.isFailure-impl(obj)) {
                    obj = bool2;
                }
                bool = (Boolean) obj;
            }
            Result.constructor-impl(bool);
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
        }
    }

    public final void initCount(int count, boolean mask, float size) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873727895")) {
            iSurgeon.surgeon$dispatch("873727895", new Object[]{this, Integer.valueOf(count), Boolean.valueOf(mask), Float.valueOf(size)});
            return;
        }
        if (count < 1) {
            return;
        }
        this.f12653a = count;
        this.f12654b = mask;
        tk.c cVar = this.f12655c;
        cVar.f16210b.removeAllViews();
        ArrayList arrayList = this.f12660h;
        arrayList.clear();
        AppCompatEditText appCompatEditText = cVar.f16209a;
        appCompatEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(count)});
        appCompatEditText.setOnKeyListener(new View.OnKeyListener() { // from class: vk.a
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return CodeInputView.b(this.f16705a, view, i10, keyEvent);
            }
        });
        Context context = getContext();
        i.e(context, "context");
        int iDp2px = dp2px(context, 8.0f);
        for (int i10 = 0; i10 < count; i10++) {
            TextView textView = new TextView(getContext());
            Context context2 = getContext();
            i.e(context2, "context");
            int iDp2px2 = dp2px(context2, size);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px2, iDp2px2);
            layoutParams.gravity = 17;
            if (i10 != 0) {
                layoutParams.setMarginStart(iDp2px);
            }
            textView.setBackground(this.f12657e);
            textView.setGravity(17);
            textView.setTextSize(2, 20.0f);
            textView.setTextColor(this.f12659g);
            textView.setTypeface(this.f12661i);
            arrayList.add(textView);
            cVar.f16210b.addView(textView, layoutParams);
        }
    }

    public final void setBackspaceAction(@Nullable l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322512410")) {
            iSurgeon.surgeon$dispatch("-322512410", new Object[]{this, lVar});
        } else {
            this.backspaceAction = lVar;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452170656")) {
            iSurgeon.surgeon$dispatch("-452170656", new Object[]{this, Boolean.valueOf(enable)});
            return;
        }
        super.setEnabled(enable);
        tk.c cVar = this.f12655c;
        cVar.f16209a.setEnabled(enable);
        cVar.f16209a.setFocusable(enable);
    }

    public final void setError(@Nullable CharSequence str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035437455")) {
            iSurgeon.surgeon$dispatch("-1035437455", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        tk.c cVar = this.f12655c;
        if (zIsEmpty) {
            cVar.f16211c.setVisibility(8);
            return;
        }
        Iterator it = this.f12660h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.f12658f);
        }
        cVar.f16211c.setVisibility(0);
        cVar.f16211c.setText(str);
    }

    public final void setInputAction(@Nullable l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726973691")) {
            iSurgeon.surgeon$dispatch("1726973691", new Object[]{this, lVar});
        } else {
            this.inputAction = lVar;
        }
    }

    public final void setItemBg(@NotNull Drawable input, @NotNull Drawable empty, @NotNull Drawable error) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543742647")) {
            iSurgeon.surgeon$dispatch("-543742647", new Object[]{this, input, empty, error});
            return;
        }
        i.f(input, "input");
        i.f(empty, AHERecyclerLayout.LOAD_MORE_EMPTY);
        i.f(error, "error");
        this.f12657e = empty;
        this.f12656d = input;
        this.f12658f = error;
    }

    public final boolean showSoftKeyboard() {
        tk.c cVar = this.f12655c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146572599")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2146572599", new Object[]{this})).booleanValue();
        }
        try {
            if (cVar.f16209a.requestFocus()) {
                Object systemService = getContext().getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null ? inputMethodManager.showSoftInput(cVar.f16209a, 1) : false) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return false;
        }
    }

    public /* synthetic */ CodeInputView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CodeInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f12653a = 6;
        tk.c cVarA = tk.c.a(LayoutInflater.from(context), this);
        i.e(cVarA, "inflate(LayoutInflater.from(context), this, true)");
        this.f12655c = cVarA;
        this.f12656d = context.getResources().getDrawable(2131232787, context.getTheme());
        this.f12657e = context.getResources().getDrawable(2131232786, context.getTheme());
        this.f12658f = context.getResources().getDrawable(2131232785, context.getTheme());
        this.f12659g = a.b(context.getResources(), 2131100397, context.getTheme());
        this.f12660h = new ArrayList();
        this.f12661i = Typeface.create("sans-serif-medium", 1);
        this.f12664l = true;
        b bVar = new b();
        c cVar = new c();
        cVarA.f16209a.addTextChangedListener(bVar);
        setOnClickListener(cVar);
    }
}
