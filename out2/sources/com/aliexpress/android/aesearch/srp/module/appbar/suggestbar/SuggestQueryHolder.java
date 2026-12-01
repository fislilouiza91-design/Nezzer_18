package com.aliexpress.android.aesearch.srp.module.appbar.suggestbar;

import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/suggestbar/SuggestQueryHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SuggestQueryHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SuggestQueryDelegate$onCreateViewHolder$1 a;

    @NotNull
    public final iy.a b;

    public SuggestQueryHolder(@NotNull View view, @NotNull SuggestQueryDelegate$onCreateViewHolder$1 suggestQueryDelegate$onCreateViewHolder$1) {
        super(view);
        this.a = suggestQueryDelegate$onCreateViewHolder$1;
        this.b = new iy.a(view);
    }

    public static final void S(SuggestQueryHolder suggestQueryHolder, String str) {
        suggestQueryHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189734634")) {
            iSurgeon.surgeon$dispatch("189734634", new Object[]{suggestQueryHolder, str});
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("key");
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (queryParameter == null) {
                queryParameter = InitSecurityBridge.BLANK_STRING;
            }
            String queryParameter2 = uri.getQueryParameter("value");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            String strA = ky.c.a(str2);
            if (queryParameter.length() <= 0 || strA.length() <= 0) {
                return;
            }
            suggestQueryHolder.a.invoke(queryParameter, strA);
        } catch (Exception unused) {
        }
    }

    public static final void T(SuggestQueryHolder suggestQueryHolder, String str) {
        suggestQueryHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023714685")) {
            iSurgeon.surgeon$dispatch("2023714685", new Object[]{suggestQueryHolder, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            HashMap map = new HashMap();
            if (object != null) {
                for (Map.Entry entry : object.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    i.e(str2, "k");
                    String string = value != null ? value.toString() : null;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    map.put(str2, string);
                }
            }
            ke.i.E(InitSecurityBridge.BLANK_STRING, "Suggest_Component", InitSecurityBridge.BLANK_STRING, map);
        } catch (Exception unused) {
        }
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
    public final void U(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031690926")) {
            iSurgeon.surgeon$dispatch("1031690926", new Object[]{this, bVar});
            return;
        }
        i.f(bVar, "viewModel");
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(bVar.isShow() ? 0 : 8);
        if (bVar.isShow()) {
            i00.a aVarT0 = bVar.T0();
            String strA = aVarT0 != null ? aVarT0.a() : null;
            iy.a aVar = this.b;
            LinearLayout linearLayout = (LinearLayout) aVar.b(2131364868);
            if (strA == null || strA.length() == 0) {
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(8);
                return;
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(strA, 63) : Html.fromHtml(strA));
            String strB = aVarT0.b();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1996622527")) {
                iSurgeon2.surgeon$dispatch("-1996622527", new Object[]{this, spannableStringBuilder, strB});
            } else {
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                if (uRLSpanArr != null) {
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        spannableStringBuilder.setSpan(new d(this, strB, uRLSpan.getURL()), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                        spannableStringBuilder.removeSpan(uRLSpan);
                    }
                }
            }
            TextView textView = (TextView) aVar.b(2131367975);
            if (textView != null) {
                textView.setText(spannableStringBuilder);
            }
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            if (textView != null) {
                textView.setLinkTextColor(Color.parseColor("#2e9cc3"));
            }
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954152499")) {
            iSurgeon.surgeon$dispatch("954152499", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        super.bind(aVar, i, list);
        b bVar = aVar instanceof b ? (b) aVar : null;
        if (bVar == null) {
            return;
        }
        U(bVar);
    }
}
