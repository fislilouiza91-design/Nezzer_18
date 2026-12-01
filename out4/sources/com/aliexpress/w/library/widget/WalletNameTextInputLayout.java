package com.aliexpress.w.library.widget;

import android.content.Context;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.f1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\n2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001b\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0016\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 R$\u0010&\u001a\u00020\b2\u0006\u0010!\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/aliexpress/w/library/widget/WalletNameTextInputLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "topHint", "Lkotlin/l;", "setTopHint", "(Ljava/lang/String;)V", "mainHint", "setMainHint", "", "enable", "setEnable", "(Z)V", "Lkotlin/Function1;", "listener", "setFocusListener", "(Lkv1/l;)V", "Lcom/aliexpress/w/library/widget/validator/f;", "v", "", "errorAction", "setValidator", "(Lcom/aliexpress/w/library/widget/validator/f;Lkv1/l;)V", "hideSoftKeyboard", "()Z", "clearCode", "()V", "<set-?>", "e", "Ljava/lang/String;", "getCurrentStr", "()Ljava/lang/String;", "currentStr", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletNameTextInputLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f1 a;

    @Nullable
    public com.aliexpress.w.library.widget.validator.f b;

    @Nullable
    public kv1.l<? super CharSequence, kotlin.l> c;

    @Nullable
    public kv1.l<? super Boolean, kotlin.l> d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String currentStr;

    @Nullable
    public CharSequence f;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-851579039")) {
                iSurgeon.surgeon$dispatch("-851579039", new Object[]{this, editable});
                return;
            }
            WalletNameTextInputLayout walletNameTextInputLayout = WalletNameTextInputLayout.this;
            com.aliexpress.w.library.widget.validator.f fVar = walletNameTextInputLayout.b;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            CharSequence charSequenceA = fVar != null ? fVar.a(this.b, string) : null;
            walletNameTextInputLayout.currentStr = string;
            walletNameTextInputLayout.f = charSequenceA;
            kv1.l lVar = walletNameTextInputLayout.c;
            if (lVar != null) {
                lVar.invoke(charSequenceA);
            }
            if (charSequenceA == null || charSequenceA.length() <= 0) {
                walletNameTextInputLayout.a.b.setBackground(o.c);
            } else {
                walletNameTextInputLayout.a.b.setBackground(o.a);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1232814466")) {
                iSurgeon.surgeon$dispatch("1232814466", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "406193954")) {
                iSurgeon.surgeon$dispatch("406193954", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public WalletNameTextInputLayout(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(WalletNameTextInputLayout walletNameTextInputLayout, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144691521")) {
            iSurgeon.surgeon$dispatch("-1144691521", new Object[]{walletNameTextInputLayout, view, Boolean.valueOf(z)});
            return;
        }
        kv1.l<? super Boolean, kotlin.l> lVar = walletNameTextInputLayout.d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z));
        }
        CharSequence charSequence = walletNameTextInputLayout.f;
        if (charSequence == null || charSequence.length() <= 0) {
            f1 f1Var = walletNameTextInputLayout.a;
            if (!z) {
                f1Var.b.setBackground(o.b);
                return;
            }
            f1Var.b.setBackground(o.c);
            AppCompatEditText appCompatEditText = f1Var.a;
            Editable text = appCompatEditText.getText();
            appCompatEditText.setSelection(text != null ? text.length() : 0);
            walletNameTextInputLayout.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setFocusListener$default(WalletNameTextInputLayout walletNameTextInputLayout, kv1.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = null;
        }
        walletNameTextInputLayout.setFocusListener(lVar);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580794792")) {
            ((Boolean) iSurgeon.surgeon$dispatch("580794792", new Object[]{this})).getClass();
            return;
        }
        f1 f1Var = this.a;
        if (f1Var.a.requestFocus()) {
            Object systemService = getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(f1Var.a, 1);
            }
        }
    }

    public final void clearCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256399042")) {
            iSurgeon.surgeon$dispatch("-1256399042", new Object[]{this});
            return;
        }
        hideSoftKeyboard();
        f1 f1Var = this.a;
        f1Var.a.clearFocus();
        f1Var.a.setText("");
        f1Var.b.setBackground(o.b);
    }

    @NotNull
    public final String getCurrentStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "533567670") ? (String) iSurgeon.surgeon$dispatch("533567670", new Object[]{this}) : this.currentStr;
    }

    public final boolean hideSoftKeyboard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118845757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1118845757", new Object[]{this})).booleanValue();
        }
        IBinder windowToken = this.a.a.getWindowToken();
        if (windowToken == null) {
            return false;
        }
        try {
            Object systemService = getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            obj = Result.constructor-impl(inputMethodManager != null ? Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(windowToken, 0)) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        Boolean bool2 = (Boolean) obj;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612761471")) {
            iSurgeon.surgeon$dispatch("-612761471", new Object[]{this, Boolean.valueOf(enable)});
            return;
        }
        setEnabled(enable);
        f1 f1Var = this.a;
        f1Var.b.setEnabled(enable);
        AppCompatEditText appCompatEditText = f1Var.a;
        appCompatEditText.setEnabled(enable);
        if (enable) {
            appCompatEditText.requestFocus();
            b();
        } else {
            f1Var.b.setBackground(o.b);
            appCompatEditText.setTextColor(o.d);
            hideSoftKeyboard();
        }
    }

    public final void setFocusListener(@Nullable kv1.l<? super Boolean, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240720050")) {
            iSurgeon.surgeon$dispatch("-240720050", new Object[]{this, listener});
        } else {
            this.d = listener;
        }
    }

    public final void setMainHint(@Nullable String mainHint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969135424")) {
            iSurgeon.surgeon$dispatch("969135424", new Object[]{this, mainHint});
        } else {
            this.a.a.setText(mainHint);
        }
    }

    public final void setTopHint(@NotNull String topHint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57924926")) {
            iSurgeon.surgeon$dispatch("-57924926", new Object[]{this, topHint});
        } else {
            kotlin.jvm.internal.i.f(topHint, "topHint");
            this.a.b.setHint(topHint);
        }
    }

    public final void setValidator(@Nullable com.aliexpress.w.library.widget.validator.f v, @Nullable kv1.l<? super CharSequence, kotlin.l> errorAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934933088")) {
            iSurgeon.surgeon$dispatch("934933088", new Object[]{this, v, errorAction});
        } else {
            this.b = v;
            this.c = errorAction;
        }
    }

    public /* synthetic */ WalletNameTextInputLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WalletNameTextInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        f1 f1VarA = f1.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(f1VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = f1VarA;
        this.currentStr = "";
        TextWatcher aVar = new a(context);
        AppCompatEditText appCompatEditText = f1VarA.a;
        appCompatEditText.addTextChangedListener(aVar);
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.w.library.widget.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                WalletNameTextInputLayout.a(this.a, view, z);
            }
        });
    }
}
