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
import hd1.s0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\n2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/aliexpress/w/library/widget/WalletEmailTextInputLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "topHint", "Lkotlin/l;", "setTopHint", "(Ljava/lang/String;)V", "mainHint", "setMainHint", "", "enable", "setEnable", "(Z)V", "Lkotlin/Function1;", "listener", "setFocusListener", "(Lkv1/l;)V", "Lud1/c;", "v", "errorAction", "setValidator", "(Lud1/c;Lkv1/l;)V", "hideSoftKeyboard", "()Z", "<set-?>", "e", "Ljava/lang/String;", "getCurrentStr", "()Ljava/lang/String;", "currentStr", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletEmailTextInputLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final s0 a;

    @Nullable
    public ud1.c b;

    @Nullable
    public kv1.l<? super Boolean, kotlin.l> c;

    @Nullable
    public kv1.l<? super Boolean, kotlin.l> d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String currentStr;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1021469308")) {
                iSurgeon.surgeon$dispatch("-1021469308", new Object[]{this, editable});
                return;
            }
            WalletEmailTextInputLayout walletEmailTextInputLayout = WalletEmailTextInputLayout.this;
            ud1.c cVar = walletEmailTextInputLayout.b;
            if (cVar == null) {
                return;
            }
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            if (cVar.a(string)) {
                walletEmailTextInputLayout.a.a.setText(walletEmailTextInputLayout.getCurrentStr());
            } else {
                walletEmailTextInputLayout.currentStr = string;
            }
            kv1.l lVar = walletEmailTextInputLayout.c;
            if (lVar != null) {
                lVar.invoke(Boolean.valueOf(cVar.b(string)));
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1307701567")) {
                iSurgeon.surgeon$dispatch("1307701567", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-565437089")) {
                iSurgeon.surgeon$dispatch("-565437089", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public WalletEmailTextInputLayout(@NotNull Context context) {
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
    public static void a(WalletEmailTextInputLayout walletEmailTextInputLayout, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004912753")) {
            iSurgeon.surgeon$dispatch("2004912753", new Object[]{walletEmailTextInputLayout, view, Boolean.valueOf(z)});
            return;
        }
        kv1.l<? super Boolean, kotlin.l> lVar = walletEmailTextInputLayout.d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z));
        }
        s0 s0Var = walletEmailTextInputLayout.a;
        if (!z) {
            s0Var.b.setBackground(k.a);
            s0Var.a.setTextColor(k.c);
            return;
        }
        s0Var.b.setBackground(k.b);
        int i = k.d;
        AppCompatEditText appCompatEditText = s0Var.a;
        appCompatEditText.setTextColor(i);
        Editable text = appCompatEditText.getText();
        appCompatEditText.setSelection(text != null ? text.length() : 0);
        walletEmailTextInputLayout.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setFocusListener$default(WalletEmailTextInputLayout walletEmailTextInputLayout, kv1.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = null;
        }
        walletEmailTextInputLayout.setFocusListener(lVar);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217322459")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1217322459", new Object[]{this})).getClass();
            return;
        }
        s0 s0Var = this.a;
        if (s0Var.a.requestFocus()) {
            Object systemService = getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(s0Var.a, 1);
            }
        }
    }

    @NotNull
    public final String getCurrentStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785896333") ? (String) iSurgeon.surgeon$dispatch("-1785896333", new Object[]{this}) : this.currentStr;
    }

    public final boolean hideSoftKeyboard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378004288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1378004288", new Object[]{this})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "550521534")) {
            iSurgeon.surgeon$dispatch("550521534", new Object[]{this, Boolean.valueOf(enable)});
            return;
        }
        setEnabled(enable);
        s0 s0Var = this.a;
        s0Var.b.setEnabled(enable);
        AppCompatEditText appCompatEditText = s0Var.a;
        appCompatEditText.setEnabled(enable);
        if (enable) {
            appCompatEditText.requestFocus();
            b();
        } else {
            s0Var.b.setBackground(k.a);
            appCompatEditText.setTextColor(k.c);
            hideSoftKeyboard();
        }
    }

    public final void setFocusListener(@Nullable kv1.l<? super Boolean, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288660021")) {
            iSurgeon.surgeon$dispatch("-1288660021", new Object[]{this, listener});
        } else {
            this.d = listener;
        }
    }

    public final void setMainHint(@Nullable String mainHint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768253981")) {
            iSurgeon.surgeon$dispatch("-768253981", new Object[]{this, mainHint});
        } else {
            this.a.a.setText(mainHint);
        }
    }

    public final void setTopHint(@NotNull String topHint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440219583")) {
            iSurgeon.surgeon$dispatch("440219583", new Object[]{this, topHint});
        } else {
            kotlin.jvm.internal.i.f(topHint, "topHint");
            this.a.b.setHint(topHint);
        }
    }

    public final void setValidator(@Nullable ud1.c v, @Nullable kv1.l<? super Boolean, kotlin.l> errorAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887959710")) {
            iSurgeon.surgeon$dispatch("887959710", new Object[]{this, v, errorAction});
        } else {
            this.b = v;
            this.c = errorAction;
        }
    }

    public /* synthetic */ WalletEmailTextInputLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WalletEmailTextInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        s0 s0VarA = s0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(s0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = s0VarA;
        this.currentStr = "";
        TextWatcher aVar = new a();
        AppCompatEditText appCompatEditText = s0VarA.a;
        appCompatEditText.addTextChangedListener(aVar);
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.w.library.widget.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                WalletEmailTextInputLayout.a(this.a, view, z);
            }
        });
    }
}
