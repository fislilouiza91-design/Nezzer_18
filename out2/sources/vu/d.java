package vu;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.localprice.api.Template;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public d(@NotNull Context context) {
        this.a = context;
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
    public final void a(@NotNull View view, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull Template template) {
        int intValue;
        Object obj;
        vh0.a aVarA;
        vh0.a aVarD;
        vh0.a color;
        vh0.a aVarG;
        vh0.a aVarB;
        vh0.a aVarF;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988850309")) {
            return;
        }
        i.f(view, "view");
        i.f(template, AHEWrapperView.TEMPLATE);
        AppCompatTextView appCompatTextView = (TagView) view;
        appCompatTextView.setVisibility(8);
        if (jSONObject == null) {
            return;
        }
        String string = jSONObject.getString("currency");
        String string2 = jSONObject.getString("formattedAmount");
        String string3 = jSONObject.getString("code");
        String string4 = jSONObject.getString("formatPriceInfo");
        JSONObject jSONObject3 = jSONObject.getJSONObject("cssStyle");
        String string5 = jSONObject2 != null ? jSONObject2.getString(string) : null;
        if (string5 == null) {
            string5 = InitSecurityBridge.BLANK_STRING;
        }
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        vh0.d dVar = new vh0.d("shopCart", string5, string4);
        boolean zG = dVar.g();
        String str = CssStyle.DEFAULT_TEXT_COLOR;
        if (zG) {
            if (jSONObject3 != null) {
                try {
                    intValue = jSONObject3.getIntValue("fontSize");
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            } else {
                intValue = 16;
            }
            String string6 = jSONObject3 != null ? jSONObject3.getString("color") : null;
            if (string6 == null) {
                string6 = CssStyle.DEFAULT_TEXT_COLOR;
            }
            boolean booleanValue = jSONObject3 != null ? jSONObject3.getBooleanValue("bold") : false;
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(string6)));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Integer numValueOf = Integer.valueOf(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            if (Result.isFailure-impl(obj)) {
                obj = numValueOf;
            }
            int iIntValue = ((Number) obj).intValue();
            vh0.a aVarE = dVar.e();
            if (aVarE != null && (aVarA = aVarE.a(template)) != null && (aVarD = aVarA.d(com.aliexpress.service.utils.a.a(this.a, intValue))) != null && (color = aVarD.setColor(iIntValue)) != null && (aVarG = color.g(iIntValue)) != null && (aVarB = aVarG.b(booleanValue)) != null && (aVarF = aVarB.f(booleanValue)) != null) {
                aVarF.e(appCompatTextView, false);
            }
            if (jSONObject3 != null ? jSONObject3.getBooleanValue("strikethrough") : false) {
                appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            } else {
                appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() & (-17));
            }
            Result.constructor-impl(l.a);
        } else {
            if (string3 != null && string3.length() != 0) {
                z = false;
            }
            if (!z) {
                string2 = ah1.e.a(' ', string3, string2);
            } else if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            appCompatTextView.setText(string2);
            if (jSONObject3 != null) {
                String string7 = jSONObject3.getString("color");
                if (string7 != null) {
                    str = string7;
                }
                appCompatTextView.setTextColorByStr(str);
                int intValue2 = jSONObject3.getIntValue("fontSize");
                if (intValue2 > 0) {
                    appCompatTextView.setTextSize(2, intValue2);
                }
            }
        }
        appCompatTextView.setVisibility(0);
    }

    @NotNull
    public final View b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "819900021") ? (View) iSurgeon.surgeon$dispatch("819900021", new Object[]{this}) : new TagView(this.a);
    }
}
