package com.aliexpress.w.library.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u00020\u0001:\u0001'B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/aliexpress/w/library/widget/WalletSMSCodeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/text/Editable;", "s", "Lkotlin/l;", "setSMSCode", "(Landroid/text/Editable;)V", "getClipboardText", "()V", "", "count", "initCount", "(I)V", "", "hideSoftKeyboard", "()Z", "", "str", "setError", "(Ljava/lang/CharSequence;)V", "clearSmsCode", "", "getCode", "()Ljava/lang/String;", "Lkotlin/Function1;", "j", "Lkv1/l;", "getErrorAction", "()Lkv1/l;", "setErrorAction", "(Lkv1/l;)V", "errorAction", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletSMSCodeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletSMSCodeView.kt\ncom/aliexpress/w/library/widget/WalletSMSCodeView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1855#2,2:205\n1855#2,2:207\n*S KotlinDebug\n*F\n+ 1 WalletSMSCodeView.kt\ncom/aliexpress/w/library/widget/WalletSMSCodeView\n*L\n155#1:205,2\n170#1:207,2\n*E\n"})
public final class WalletSMSCodeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String EMPTY_TEXT = "";
    public int a;
    public final int b;

    @NotNull
    public final h1 c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public final int g;

    @NotNull
    public final ArrayList h;
    public final Typeface i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public kv1.l<? super Boolean, kotlin.l> errorAction;

    public static final class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1181748178")) {
                iSurgeon.surgeon$dispatch("-1181748178", new Object[]{this, editable});
            } else {
                WalletSMSCodeView.this.setSMSCode(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1906128085")) {
                iSurgeon.surgeon$dispatch("1906128085", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1239114763")) {
                iSurgeon.surgeon$dispatch("-1239114763", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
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
            if (InstrumentAPI.support(iSurgeon, "1948550346")) {
                iSurgeon.surgeon$dispatch("1948550346", new Object[]{this, view});
                return;
            }
            WalletSMSCodeView walletSMSCodeView = WalletSMSCodeView.this;
            if (WalletSMSCodeView.access$showSoftKeyboard(walletSMSCodeView)) {
                walletSMSCodeView.getClipboardText();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public WalletSMSCodeView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final boolean access$showSoftKeyboard(WalletSMSCodeView walletSMSCodeView) {
        walletSMSCodeView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550566521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("550566521", new Object[]{walletSMSCodeView})).booleanValue();
        }
        h1 h1Var = walletSMSCodeView.c;
        if (h1Var.a.requestFocus()) {
            Object systemService = walletSMSCodeView.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null ? inputMethodManager.showSoftInput(h1Var.a, 1) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getClipboardText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038960202")) {
            iSurgeon.surgeon$dispatch("-2038960202", new Object[]{this});
            return;
        }
        Object systemService = getContext().getSystemService("clipboard");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text != null && com.aliexpress.w.library.page.base.b.a.b(text) && text.length() == this.a) {
            h1 h1Var = this.c;
            h1Var.a.setText(text);
            h1Var.a.setSelection(this.a);
            clipboardManager.setPrimaryClip(ClipData.newPlainText("textCopy", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSMSCode(Editable s) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468584956")) {
            iSurgeon.surgeon$dispatch("468584956", new Object[]{this, s});
            return;
        }
        if (s == null) {
            return;
        }
        this.c.c.setVisibility(8);
        int length = s.length();
        ArrayList arrayList = this.h;
        boolean z = length == arrayList.size();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TextView textView = (TextView) arrayList.get(i);
            if (i > s.length() - 1) {
                textView.setText("");
            } else {
                textView.setText(String.valueOf(s.charAt(i)));
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-645124009")) {
                iSurgeon2.surgeon$dispatch("-645124009", new Object[]{this, textView, Boolean.valueOf(z)});
            } else if (z) {
                textView.setBackground(this.e);
            } else {
                textView.setBackground(this.d);
            }
        }
        kv1.l<? super Boolean, kotlin.l> lVar = this.errorAction;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z));
        }
    }

    public final void clearSmsCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173904502")) {
            iSurgeon.surgeon$dispatch("-1173904502", new Object[]{this});
            return;
        }
        hideSoftKeyboard();
        h1 h1Var = this.c;
        h1Var.a.clearFocus();
        h1Var.a.setText("");
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.e);
        }
    }

    @NotNull
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "559161916") ? (String) iSurgeon.surgeon$dispatch("559161916", new Object[]{this}) : String.valueOf(this.c.a.getText());
    }

    @Nullable
    public final kv1.l<Boolean, kotlin.l> getErrorAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920367967") ? (kv1.l) iSurgeon.surgeon$dispatch("-1920367967", new Object[]{this}) : this.errorAction;
    }

    public final boolean hideSoftKeyboard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149074028")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1149074028", new Object[]{this})).booleanValue();
        }
        IBinder windowToken = this.c.a.getWindowToken();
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

    public final void initCount(int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012162917")) {
            iSurgeon.surgeon$dispatch("-1012162917", new Object[]{this, Integer.valueOf(count)});
            return;
        }
        if (count < 1) {
            return;
        }
        this.a = count;
        h1 h1Var = this.c;
        h1Var.b.removeAllViews();
        ArrayList arrayList = this.h;
        arrayList.clear();
        h1Var.a.setFilters(new InputFilter[]{new InputFilter.LengthFilter(count)});
        int iD = (wa0.c.d() - (com.aliexpress.service.utils.a.a(getContext(), 24.0f) * 2)) - 30;
        int iA = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
        int i = this.b;
        int i2 = (iD - ((i - 1) * iA)) / i;
        for (int i3 = 0; i3 < count; i3++) {
            TextView textView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams = count == i ? new LinearLayout.LayoutParams(i2, -1) : new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(getContext(), 48.0f), -1);
            layoutParams.gravity = 17;
            if (i3 != 0) {
                layoutParams.setMarginStart(iA);
            }
            textView.setBackground(this.e);
            textView.setGravity(17);
            textView.setTextSize(2, 22.0f);
            textView.setTextColor(this.g);
            textView.setTypeface(this.i);
            arrayList.add(textView);
            h1Var.b.addView(textView, layoutParams);
        }
    }

    public final void setError(@Nullable CharSequence str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924256223")) {
            iSurgeon.surgeon$dispatch("-1924256223", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        h1 h1Var = this.c;
        if (zIsEmpty) {
            h1Var.c.setVisibility(8);
            return;
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setBackground(this.f);
        }
        h1Var.c.setVisibility(0);
        h1Var.c.setText(str);
    }

    public final void setErrorAction(@Nullable kv1.l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746345939")) {
            iSurgeon.surgeon$dispatch("-746345939", new Object[]{this, lVar});
        } else {
            this.errorAction = lVar;
        }
    }

    public /* synthetic */ WalletSMSCodeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WalletSMSCodeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 6;
        this.b = 6;
        h1 h1VarA = h1.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(h1VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.c = h1VarA;
        this.d = context.getResources().getDrawable(2131233085, null);
        this.e = context.getResources().getDrawable(2131233083, null);
        this.f = context.getResources().getDrawable(2131233082, null);
        this.g = androidx.core.content.res.a.b(context.getResources(), 2131100711, (Resources.Theme) null);
        this.h = new ArrayList();
        this.i = Typeface.create("sans-serif-medium", 1);
        b bVar = new b();
        c cVar = new c();
        h1VarA.a.addTextChangedListener(bVar);
        setOnClickListener(cVar);
    }
}
