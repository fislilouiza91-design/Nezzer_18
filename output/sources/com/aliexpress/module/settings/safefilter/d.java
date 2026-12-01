package com.aliexpress.module.settings.safefilter;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f35232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<InputFormatRule> f35233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<InputFormatRule> f35234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f35235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35236e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35237f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35238g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35239h = false;

    public interface a {
        void a(String str);
    }

    public d(EditText editText, List<InputFormatRule> list, List<InputFormatRule> list2, a aVar) {
        this.f35232a = editText;
        this.f35233b = list;
        this.f35234c = list2;
        this.f35235d = aVar;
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
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016844358")) {
            iSurgeon.surgeon$dispatch("-1016844358", new Object[]{this, editable});
            return;
        }
        if (this.f35239h) {
            return;
        }
        String string = editable == null ? "" : editable.toString();
        boolean z12 = this.f35237f > 0 && this.f35238g == 0;
        String strA = com.aliexpress.module.settings.safefilter.a.a(string, this.f35233b);
        String strA2 = com.aliexpress.module.settings.safefilter.a.a(strA, this.f35234c);
        if (!TextUtils.equals(string, strA2) && ((!z12 || !TextUtils.equals(strA2, this.f35236e)) && editable != null)) {
            this.f35239h = true;
            editable.replace(0, editable.length(), strA2);
            this.f35239h = false;
            if (!TextUtils.isEmpty(strA2)) {
                this.f35232a.setSelection(Math.min(strA2.length(), editable.length()));
            }
        }
        this.f35235d.a(strA);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152850633")) {
            iSurgeon.surgeon$dispatch("152850633", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            this.f35236e = TextUtils.isEmpty(charSequence) ? "" : charSequence.toString();
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422063639")) {
            iSurgeon.surgeon$dispatch("-422063639", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            this.f35237f = i13;
            this.f35238g = i14;
        }
    }
}
