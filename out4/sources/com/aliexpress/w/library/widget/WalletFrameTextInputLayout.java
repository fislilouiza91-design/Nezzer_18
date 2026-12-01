package com.aliexpress.w.library.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import hd1.q0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.v;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001;B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010JC\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010\u001aJ\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010&R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010:\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/aliexpress/w/library/widget/WalletFrameTextInputLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "showSoftKeyboard", "()Z", "hideSoftKeyboard", "", "hintHolder", "Lkotlin/l;", "setTopHint", "(Ljava/lang/String;)V", "", "defaultValue", "", "separatorMap", "Lud1/c;", "validator", "setMask", "(Ljava/lang/CharSequence;Ljava/util/Map;Ljava/lang/String;Lud1/c;)V", "clear", "()V", "", "extraSpace", "", "onCreateDrawableState", "(I)[I", "Lcom/aliexpress/w/library/widget/InputState;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "setState", "(Lcom/aliexpress/w/library/widget/InputState;)V", "error", "showError", "(Z)V", "getRealText", "()Ljava/lang/CharSequence;", "getFormString", "()Ljava/lang/String;", "clearFocus", "enable", "setEnable", "Lkotlin/Function1;", "k", "Lkv1/l;", "getErrorAction", "()Lkv1/l;", "setErrorAction", "(Lkv1/l;)V", "errorAction", "l", "Lkotlin/e;", "getUnEnableTextColor", "()I", "unEnableTextColor", "b", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
@SourceDebugExtension({"SMAP\nWalletFrameTextInputLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletFrameTextInputLayout.kt\ncom/aliexpress/w/library/widget/WalletFrameTextInputLayout\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,331:1\n515#2:332\n500#2,6:333\n215#3,2:339\n1002#4,2:341\n1855#4,2:345\n1174#5,2:343\n*S KotlinDebug\n*F\n+ 1 WalletFrameTextInputLayout.kt\ncom/aliexpress/w/library/widget/WalletFrameTextInputLayout\n*L\n151#1:332\n151#1:333,6\n153#1:339,2\n156#1:341,2\n203#1:345,2\n181#1:343,2\n*E\n"})
public final class WalletFrameTextInputLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final q0 a;

    @NotNull
    public final ArrayList b;

    @Nullable
    public InputState c;

    @NotNull
    public final int[] d;

    @NotNull
    public final int[] e;

    @NotNull
    public final int[] f;

    @NotNull
    public CharSequence g;

    @NotNull
    public CharSequence h;

    @NotNull
    public CharSequence i;

    @Nullable
    public ud1.c j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public kv1.l<? super Boolean, kotlin.l> errorAction;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e unEnableTextColor;
    public final int m;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "221529044")) {
                iSurgeon.surgeon$dispatch("221529044", new Object[]{this, editable});
                return;
            }
            if (editable != null) {
                WalletFrameTextInputLayout walletFrameTextInputLayout = WalletFrameTextInputLayout.this;
                if (kotlin.jvm.internal.i.a(walletFrameTextInputLayout.i.toString(), editable.toString())) {
                    return;
                }
                walletFrameTextInputLayout.d();
                if (walletFrameTextInputLayout.j == null) {
                    kv1.l<Boolean, kotlin.l> errorAction = walletFrameTextInputLayout.getErrorAction();
                    if (errorAction != null) {
                        errorAction.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                ud1.c cVar = walletFrameTextInputLayout.j;
                kotlin.jvm.internal.i.c(cVar);
                boolean zB = cVar.b(walletFrameTextInputLayout.g);
                kv1.l<Boolean, kotlin.l> errorAction2 = walletFrameTextInputLayout.getErrorAction();
                if (errorAction2 != null) {
                    errorAction2.invoke(Boolean.valueOf(zB));
                }
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365852945")) {
                iSurgeon.surgeon$dispatch("-1365852945", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-687193841")) {
                iSurgeon.surgeon$dispatch("-687193841", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final char b;

        public b(char c, int i) {
            this.a = i;
            this.b = c;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1307439172") ? ((Integer) iSurgeon.surgeon$dispatch("-1307439172", new Object[]{this})).intValue() : this.a;
        }

        public final char b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1127871449") ? ((Character) iSurgeon.surgeon$dispatch("-1127871449", new Object[]{this})).charValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860890301")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1860890301", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1778783494") ? ((Integer) iSurgeon.surgeon$dispatch("-1778783494", new Object[]{this})).intValue() : (this.a * 31) + this.b;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-741348278")) {
                return (String) iSurgeon.surgeon$dispatch("-741348278", new Object[]{this});
            }
            return "Config(position=" + this.a + ", symbol=" + this.b + ')';
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputState.values().length];
            try {
                iArr[InputState.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputState.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputState.USE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WalletFrameTextInputLayout.kt\ncom/aliexpress/w/library/widget/WalletFrameTextInputLayout\n*L\n1#1,328:1\n157#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-493388521") ? ((Integer) iSurgeon.surgeon$dispatch("-493388521", new Object[]{this, t, t2})).intValue() : fv1.a.a(Integer.valueOf(((b) t).a()), Integer.valueOf(((b) t2).a()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public WalletFrameTextInputLayout(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(WalletFrameTextInputLayout walletFrameTextInputLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124462176")) {
            iSurgeon.surgeon$dispatch("124462176", new Object[]{walletFrameTextInputLayout, view});
            return;
        }
        q0 q0Var = walletFrameTextInputLayout.a;
        q0Var.a.setVisibility(0);
        q0Var.a.requestFocus();
        walletFrameTextInputLayout.showSoftKeyboard();
    }

    public static void b(WalletFrameTextInputLayout walletFrameTextInputLayout, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068168304")) {
            iSurgeon.surgeon$dispatch("1068168304", new Object[]{walletFrameTextInputLayout, view, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            walletFrameTextInputLayout.setState(InputState.Normal);
            return;
        }
        walletFrameTextInputLayout.setState(InputState.USE);
        q0 q0Var = walletFrameTextInputLayout.a;
        q0Var.d.setVisibility(0);
        q0Var.c.setVisibility(8);
        walletFrameTextInputLayout.d();
    }

    private final int getUnEnableTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70640783") ? ((Integer) iSurgeon.surgeon$dispatch("70640783", new Object[]{this})).intValue() : ((Number) this.unEnableTextColor.getValue()).intValue();
    }

    public final CharSequence c(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290493722")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1290493722", new Object[]{this, charSequence});
        }
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return charSequence;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (i < arrayList.size()) {
                b bVar = (b) arrayList.get(i);
                if (i2 == bVar.a()) {
                    i2++;
                    sb.append(bVar.b());
                    i++;
                }
            }
            sb.append(cCharAt);
            i2++;
        }
        return sb;
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79423069")) {
            iSurgeon.surgeon$dispatch("79423069", new Object[]{this});
            return;
        }
        q0 q0Var = this.a;
        q0Var.a.clearFocus();
        q0Var.c.setVisibility(0);
        q0Var.d.setVisibility(8);
        q0Var.b.setVisibility(8);
        this.g = "";
        this.h = "";
        q0Var.a.setText("");
        this.i = "";
        hideSoftKeyboard();
        setState(InputState.Normal);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851612715")) {
            iSurgeon.surgeon$dispatch("-1851612715", new Object[]{this});
            return;
        }
        super.clearFocus();
        this.a.a.clearFocus();
        setState(InputState.Normal);
        hideSoftKeyboard();
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699653537")) {
            iSurgeon.surgeon$dispatch("1699653537", new Object[]{this});
            return;
        }
        q0 q0Var = this.a;
        CharSequence text = q0Var.a.getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        TextView textView = q0Var.b;
        AppCompatEditText appCompatEditText = q0Var.a;
        if (zIsEmpty) {
            this.i = "";
            this.g = "";
            if (!TextUtils.isEmpty(this.h)) {
                textView.setVisibility(0);
                textView.setText(this.h);
            }
        } else {
            kotlin.jvm.internal.i.c(text);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-516232083")) {
                text = (CharSequence) iSurgeon2.surgeon$dispatch("-516232083", new Object[]{this, text});
            } else {
                ArrayList<b> arrayList = this.b;
                if (!arrayList.isEmpty()) {
                    StringBuilder sb = new StringBuilder(text);
                    for (b bVar : arrayList) {
                        if (bVar.a() < sb.length() && sb.charAt(bVar.a()) == bVar.b()) {
                            sb.setCharAt(bVar.a(), ' ');
                        }
                    }
                    String string = sb.toString();
                    kotlin.jvm.internal.i.e(string, "strBuilder.toString()");
                    text = t.p(string, " ", "");
                }
            }
            if (!com.aliexpress.w.library.page.base.b.a.b(text)) {
                appCompatEditText.setText(this.i);
                appCompatEditText.setSelection(this.i.length());
                return;
            }
            ud1.c cVar = this.j;
            if (cVar != null && cVar.a(text)) {
                appCompatEditText.setText(this.i);
                appCompatEditText.setSelection(this.i.length());
                return;
            }
            this.g = text;
            this.i = c(text);
            if (TextUtils.isEmpty(this.h) || this.i.length() >= this.h.length()) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                StringBuilder sb2 = new StringBuilder();
                CharSequence charSequence = this.i;
                sb2.append(charSequence.subSequence(0, charSequence.length()));
                sb2.append(this.h.subSequence(this.i.length(), this.h.length()));
                textView.setText(sb2);
            }
        }
        appCompatEditText.setText(this.i);
        appCompatEditText.setSelection(this.i.length());
    }

    @Nullable
    public final kv1.l<Boolean, kotlin.l> getErrorAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876834500") ? (kv1.l) iSurgeon.surgeon$dispatch("876834500", new Object[]{this}) : this.errorAction;
    }

    @NotNull
    public final String getFormString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1175046783") ? (String) iSurgeon.surgeon$dispatch("-1175046783", new Object[]{this}) : String.valueOf(this.a.a.getText());
    }

    @NotNull
    public final CharSequence getRealText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1521148271") ? (CharSequence) iSurgeon.surgeon$dispatch("-1521148271", new Object[]{this}) : this.g;
    }

    public final boolean hideSoftKeyboard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911802223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1911802223", new Object[]{this})).booleanValue();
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

    @Override // android.view.ViewGroup, android.view.View
    @NotNull
    public int[] onCreateDrawableState(int extraSpace) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395699187")) {
            return (int[]) iSurgeon.surgeon$dispatch("1395699187", new Object[]{this, Integer.valueOf(extraSpace)});
        }
        if (this.c == null) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace);
            kotlin.jvm.internal.i.e(iArrOnCreateDrawableState, "super.onCreateDrawableState(extraSpace)");
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(extraSpace + 1);
        InputState inputState = this.c;
        int i = inputState == null ? -1 : c.a[inputState.ordinal()];
        if (i == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.d);
        } else if (i == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.e);
        } else if (i == 3) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.f);
        }
        kotlin.jvm.internal.i.e(iArrOnCreateDrawableState2, "drawableState");
        return iArrOnCreateDrawableState2;
    }

    public final void setEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202414799")) {
            iSurgeon.surgeon$dispatch("1202414799", new Object[]{this, Boolean.valueOf(enable)});
            return;
        }
        q0 q0Var = this.a;
        if (enable) {
            int i = Build.VERSION.SDK_INT;
            int i2 = this.m;
            if (i >= 23) {
                q0Var.a.setTextAppearance(i2);
            } else {
                q0Var.a.setTextAppearance(getContext(), i2);
            }
        } else {
            q0Var.a.setTextColor(getUnEnableTextColor());
            this.c = null;
        }
        setEnabled(enable);
        q0Var.a.setEnabled(enable);
    }

    public final void setErrorAction(@Nullable kv1.l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67584618")) {
            iSurgeon.surgeon$dispatch("67584618", new Object[]{this, lVar});
        } else {
            this.errorAction = lVar;
        }
    }

    public final void setMask(@Nullable CharSequence defaultValue, @Nullable Map<String, String> separatorMap, @Nullable String hintHolder, @Nullable ud1.c validator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178823608")) {
            iSurgeon.surgeon$dispatch("-178823608", new Object[]{this, defaultValue, separatorMap, hintHolder, validator});
            return;
        }
        if (separatorMap != null) {
            ArrayList arrayList = this.b;
            arrayList.clear();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : separatorMap.entrySet()) {
                if (entry.getValue() != null && !TextUtils.isEmpty(entry.getValue())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int i = Integer.parseInt((String) entry2.getKey());
                Object value = entry2.getValue();
                kotlin.jvm.internal.i.c(value);
                arrayList.add(new b(((String) value).charAt(0), i));
            }
            if (arrayList.size() > 1) {
                v.x(arrayList, new d());
            }
        }
        this.j = validator;
        clear();
        if (!TextUtils.isEmpty(defaultValue)) {
            kotlin.jvm.internal.i.c(defaultValue);
            this.g = defaultValue;
            this.i = c(defaultValue);
            q0 q0Var = this.a;
            q0Var.c.setVisibility(8);
            q0Var.d.setVisibility(0);
            q0Var.b.setVisibility(8);
            AppCompatEditText appCompatEditText = q0Var.a;
            appCompatEditText.setVisibility(0);
            appCompatEditText.setText(this.i);
        }
        if (TextUtils.isEmpty(hintHolder)) {
            return;
        }
        kotlin.jvm.internal.i.c(hintHolder);
        this.h = c(hintHolder);
    }

    public final void setState(@NotNull InputState state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699980553")) {
            iSurgeon.surgeon$dispatch("699980553", new Object[]{this, state});
            return;
        }
        kotlin.jvm.internal.i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        this.c = state;
        refreshDrawableState();
    }

    public final void setTopHint(@Nullable String hintHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452691344")) {
            iSurgeon.surgeon$dispatch("1452691344", new Object[]{this, hintHolder});
            return;
        }
        q0 q0Var = this.a;
        q0Var.d.setText(hintHolder);
        q0Var.c.setText(hintHolder);
    }

    public final void showError(boolean error) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478978987")) {
            iSurgeon.surgeon$dispatch("-1478978987", new Object[]{this, Boolean.valueOf(error)});
            return;
        }
        InputState inputState = error ? InputState.Error : InputState.USE;
        if (this.c != inputState) {
            this.c = inputState;
            refreshDrawableState();
        }
    }

    public final boolean showSoftKeyboard() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212161674")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-212161674", new Object[]{this})).booleanValue();
        }
        q0 q0Var = this.a;
        if (q0Var.a.requestFocus()) {
            Object systemService = getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null ? inputMethodManager.showSoftInput(q0Var.a, 1) : false) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ WalletFrameTextInputLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WalletFrameTextInputLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        q0 q0VarA = q0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(q0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = q0VarA;
        this.b = new ArrayList();
        this.d = new int[]{2130970318};
        this.e = new int[]{2130970314};
        this.f = new int[]{2130970319};
        this.g = "";
        this.h = "";
        this.i = "";
        this.unEnableTextColor = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.widget.WalletFrameTextInputLayout$unEnableTextColor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m46invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1644521579") ? (Integer) iSurgeon.surgeon$dispatch("1644521579", new Object[]{this}) : Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100724, (Resources.Theme) null));
            }
        });
        com.aliexpress.w.library.page.mobile.changephone.b bVar = new com.aliexpress.w.library.page.mobile.changephone.b(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Y3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.m = resourceId;
        String string = typedArrayObtainStyledAttributes.getString(2);
        String str = string != null ? string : "";
        int i = Build.VERSION.SDK_INT;
        TextView textView = q0VarA.b;
        TextView textView2 = q0VarA.c;
        TextView textView3 = q0VarA.d;
        AppCompatEditText appCompatEditText = q0VarA.a;
        if (i >= 23) {
            androidx.core.widget.n.b(textView, resourceId4);
            androidx.core.widget.n.b(textView3, resourceId3);
            androidx.core.widget.n.b(textView2, resourceId2);
            appCompatEditText.setTextAppearance(resourceId);
        } else {
            textView.setTextAppearance(context, resourceId4);
            textView3.setTextAppearance(context, resourceId3);
            textView2.setTextAppearance(context, resourceId2);
            appCompatEditText.setTextAppearance(context, resourceId);
        }
        textView2.setText(str);
        textView3.setText(str);
        typedArrayObtainStyledAttributes.recycle();
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.w.library.widget.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                WalletFrameTextInputLayout.b(this.a, view, z);
            }
        });
        appCompatEditText.addTextChangedListener(new a());
        setOnClickListener(bVar);
    }
}
