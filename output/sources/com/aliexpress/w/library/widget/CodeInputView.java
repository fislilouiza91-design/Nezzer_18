package com.aliexpress.w.library.widget;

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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import hd1.h1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 12\u00020\u0001:\u00012B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\nJ\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\nJ\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+¨\u00063"}, d2 = {"Lcom/aliexpress/w/library/widget/CodeInputView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/l;", "getClipboardText", "()V", "", RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, "", "mask", "", "size", "initCount", "(IZF)V", "showSoftKeyboard", "()Z", "hideSoftKeyboard", "", "str", "setError", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/drawable/Drawable;", ProtocolConst.KEY_INPUT, "empty", "error", "setItemBg", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "clearCode", "backspace", "", "getCode", "()Ljava/lang/String;", "Lkotlin/Function1;", "j", "Lkv1/l;", "getInputAction", "()Lkv1/l;", "setInputAction", "(Lkv1/l;)V", "inputAction", "k", "getBackspaceAction", "setBackspaceAction", "backspaceAction", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodeInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodeInputView.kt\ncom/aliexpress/w/library/widget/CodeInputView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1855#2,2:233\n1855#2,2:235\n*S KotlinDebug\n*F\n+ 1 CodeInputView.kt\ncom/aliexpress/w/library/widget/CodeInputView\n*L\n165#1:233,2\n186#1:235,2\n*E\n"})
public class CodeInputView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EMPTY_TEXT = "";

    @NotNull
    public static final String MASK_TEXT = "*";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f40914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h1 f40915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f40916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f40917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f40918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f40919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayList f40920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Typeface f40921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public kv1.l<? super Integer, kotlin.l> inputAction;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public kv1.l<? super Integer, kotlin.l> backspaceAction;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f40924l;

    public static final class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1108335838")) {
                iSurgeon.surgeon$dispatch("1108335838", new Object[]{this, editable});
            } else {
                CodeInputView.this.c(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1898134053")) {
                iSurgeon.surgeon$dispatch("1898134053", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1034012997")) {
                iSurgeon.surgeon$dispatch("1034012997", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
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
            if (InstrumentAPI.support(iSurgeon, "-1552325094")) {
                iSurgeon.surgeon$dispatch("-1552325094", new Object[]{this, view});
                return;
            }
            CodeInputView codeInputView = CodeInputView.this;
            if (codeInputView.showSoftKeyboard()) {
                codeInputView.getClipboardText();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CodeInputView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(CodeInputView this$0, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466416703")) {
            iSurgeon.surgeon$dispatch("-466416703", new Object[]{this$0, textView});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        if (this$0.f40924l) {
            textView.setText("*");
        } else {
            this$0.f40924l = true;
        }
    }

    public static boolean b(CodeInputView codeInputView, View view, int i12, KeyEvent keyEvent) {
        kv1.l<? super Integer, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488146651")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1488146651", new Object[]{codeInputView, view, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 == 67 && keyEvent.getAction() == 0 && (lVar = codeInputView.backspaceAction) != null) {
            String code = codeInputView.getCode();
            lVar.invoke(Integer.valueOf(code != null ? code.length() : 0));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getClipboardText() {
        h1 h1Var = this.f40915c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691861254")) {
            iSurgeon.surgeon$dispatch("1691861254", new Object[]{this});
            return;
        }
        try {
            Object systemService = getContext().getSystemService("clipboard");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null && com.aliexpress.w.library.page.base.b.f40424a.b(text) && text.length() == this.f40913a) {
                    h1Var.f54736a.setText(text);
                    h1Var.f54736a.setSelection(this.f40913a);
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("textCopy", ""));
                }
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public static /* synthetic */ void initCount$default(CodeInputView codeInputView, int i12, boolean z12, float f12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initCount");
        }
        if ((i13 & 2) != 0) {
            z12 = false;
        }
        if ((i13 & 4) != 0) {
            f12 = 42.0f;
        }
        codeInputView.initCount(i12, z12, f12);
    }

    public final void backspace() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026701448")) {
            iSurgeon.surgeon$dispatch("-1026701448", new Object[]{this});
            return;
        }
        h1 h1Var = this.f40915c;
        int length = h1Var.f54736a.length();
        if (length > 0) {
            Editable text = h1Var.f54736a.getText();
            CharSequence charSequenceSubSequence = text != null ? text.subSequence(0, length - 1) : null;
            h1Var.f54736a.setText(charSequenceSubSequence);
            c(charSequenceSubSequence);
            h1Var.f54736a.setSelection(length - 1);
            h1Var.f54736a.requestFocus();
        }
    }

    public final void c(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763733510")) {
            iSurgeon.surgeon$dispatch("763733510", new Object[]{this, charSequence});
            return;
        }
        if (charSequence == null) {
            return;
        }
        this.f40915c.f54738c.setVisibility(8);
        ArrayList arrayList = this.f40920h;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            TextView textView = (TextView) arrayList.get(i12);
            if (i12 > charSequence.length() - 1) {
                textView.setText("");
                d(textView, true);
            } else {
                if (!kotlin.jvm.internal.i.a(textView.getText(), "*")) {
                    textView.setText(String.valueOf(charSequence.charAt(i12)));
                    if (this.f40914b) {
                        textView.postDelayed(new d(this, textView, 0), 80L);
                    }
                }
                d(textView, false);
            }
        }
        kv1.l<? super Integer, kotlin.l> lVar = this.inputAction;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(charSequence.length()));
        }
    }

    public final void clearCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311637443")) {
            iSurgeon.surgeon$dispatch("-1311637443", new Object[]{this});
            return;
        }
        hideSoftKeyboard();
        this.f40924l = false;
        h1 h1Var = this.f40915c;
        h1Var.f54736a.clearFocus();
        h1Var.f54736a.setText("");
        Iterator it = this.f40920h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.f40917e);
        }
    }

    public final void d(TextView textView, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454911225")) {
            iSurgeon.surgeon$dispatch("1454911225", new Object[]{this, textView, Boolean.valueOf(z12)});
        } else if (z12) {
            textView.setBackground(this.f40917e);
        } else {
            textView.setBackground(this.f40916d);
        }
    }

    @Nullable
    public final kv1.l<Integer, kotlin.l> getBackspaceAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620774088") ? (kv1.l) iSurgeon.surgeon$dispatch("1620774088", new Object[]{this}) : this.backspaceAction;
    }

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689625484")) {
            return (String) iSurgeon.surgeon$dispatch("1689625484", new Object[]{this});
        }
        Editable text = this.f40915c.f54736a.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    @Nullable
    public final kv1.l<Integer, kotlin.l> getInputAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "663424787") ? (kv1.l) iSurgeon.surgeon$dispatch("663424787", new Object[]{this}) : this.inputAction;
    }

    public final void hideSoftKeyboard() {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713219872")) {
            iSurgeon.surgeon$dispatch("-1713219872", new Object[]{this});
            return;
        }
        try {
            IBinder windowToken = this.f40915c.f54736a.getWindowToken();
            Boolean bool = null;
            if (windowToken != null) {
                try {
                    Object systemService = getContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    objM197constructorimpl = Result.m197constructorimpl(inputMethodManager != null ? Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(windowToken, 0)) : null);
                } catch (Throwable th2) {
                    objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m203isFailureimpl(objM197constructorimpl)) {
                    objM197constructorimpl = bool2;
                }
                bool = (Boolean) objM197constructorimpl;
            }
            Result.m197constructorimpl(bool);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
    }

    public final void initCount(int count, boolean mask, float size) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703842665")) {
            iSurgeon.surgeon$dispatch("-1703842665", new Object[]{this, Integer.valueOf(count), Boolean.valueOf(mask), Float.valueOf(size)});
            return;
        }
        if (count < 1) {
            return;
        }
        this.f40913a = count;
        this.f40914b = mask;
        h1 h1Var = this.f40915c;
        h1Var.f54737b.removeAllViews();
        ArrayList arrayList = this.f40920h;
        arrayList.clear();
        AppCompatEditText appCompatEditText = h1Var.f54736a;
        appCompatEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(count)});
        appCompatEditText.setOnKeyListener(new View.OnKeyListener() { // from class: com.aliexpress.w.library.widget.c
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                return CodeInputView.b(this.f41018a, view, i12, keyEvent);
            }
        });
        int iA = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
        for (int i12 = 0; i12 < count; i12++) {
            TextView textView = new TextView(getContext());
            int iA2 = com.aliexpress.service.utils.a.a(getContext(), size);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA2, iA2);
            layoutParams.gravity = 17;
            if (i12 != 0) {
                layoutParams.setMarginStart(iA);
            }
            textView.setBackground(this.f40917e);
            textView.setGravity(17);
            textView.setTextSize(2, 20.0f);
            textView.setTextColor(this.f40919g);
            textView.setTypeface(this.f40921i);
            arrayList.add(textView);
            h1Var.f54737b.addView(textView, layoutParams);
        }
    }

    public final void setBackspaceAction(@Nullable kv1.l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116424422")) {
            iSurgeon.surgeon$dispatch("116424422", new Object[]{this, lVar});
        } else {
            this.backspaceAction = lVar;
        }
    }

    public final void setError(@Nullable CharSequence str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325310095")) {
            iSurgeon.surgeon$dispatch("-1325310095", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        h1 h1Var = this.f40915c;
        if (zIsEmpty) {
            h1Var.f54738c.setVisibility(8);
            return;
        }
        Iterator it = this.f40920h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.f40918f);
        }
        h1Var.f54738c.setVisibility(0);
        h1Var.f54738c.setText(str);
    }

    public final void setInputAction(@Nullable kv1.l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041818107")) {
            iSurgeon.surgeon$dispatch("2041818107", new Object[]{this, lVar});
        } else {
            this.inputAction = lVar;
        }
    }

    public final void setItemBg(@NotNull Drawable input, @NotNull Drawable empty, @NotNull Drawable error) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730374071")) {
            iSurgeon.surgeon$dispatch("-730374071", new Object[]{this, input, empty, error});
            return;
        }
        kotlin.jvm.internal.i.f(input, "input");
        kotlin.jvm.internal.i.f(empty, "empty");
        kotlin.jvm.internal.i.f(error, "error");
        this.f40917e = empty;
        this.f40916d = input;
        this.f40918f = error;
    }

    public final boolean showSoftKeyboard() {
        h1 h1Var = this.f40915c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13579319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-13579319", new Object[]{this})).booleanValue();
        }
        try {
            if (h1Var.f54736a.requestFocus()) {
                Object systemService = getContext().getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null ? inputMethodManager.showSoftInput(h1Var.f54736a, 1) : false) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
            return false;
        }
    }

    public /* synthetic */ CodeInputView(Context context, AttributeSet attributeSet, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CodeInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f40913a = 6;
        h1 h1VarA = h1.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(h1VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.f40915c = h1VarA;
        this.f40916d = context.getResources().getDrawable(2131233085, context.getTheme());
        this.f40917e = context.getResources().getDrawable(2131233083, context.getTheme());
        this.f40918f = context.getResources().getDrawable(2131233082, context.getTheme());
        this.f40919g = androidx.core.content.res.a.b(context.getResources(), 2131100711, context.getTheme());
        this.f40920h = new ArrayList();
        this.f40921i = Typeface.create("sans-serif-medium", 1);
        this.f40924l = true;
        b bVar = new b();
        c cVar = new c();
        h1VarA.f54736a.addTextChangedListener(bVar);
        setOnClickListener(cVar);
    }
}
