package o60;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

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
    public final void a(AIProductDetailActivity aIProductDetailActivity, JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695900128")) {
            iSurgeon.surgeon$dispatch("-1695900128", new Object[]{this, aIProductDetailActivity, jSONObject, str, str2});
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject3 = jSONObject.getJSONObject("recommendInfo");
        if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject(str2)) != null) {
            for (Map.Entry entry : jSONObject2.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (str3 != null && value != null) {
                    bundle.putString(str3, value.toString());
                }
            }
        }
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(aIProductDetailActivity).C(bundle).z(str)));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@NotNull AIProductDetailActivity aIProductDetailActivity, @NotNull JSONObject jSONObject, @Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276412388")) {
            iSurgeon.surgeon$dispatch("1276412388", new Object[]{this, aIProductDetailActivity, jSONObject, str, Boolean.valueOf(z)});
            return;
        }
        i.f(jSONObject, "globalData");
        StringBuilder sbC = ag0.i.c("https://m.aliexpress.com/imagesearch/productDetailSimilar.html?osf=", z ? "app_detail_sold_out" : "app_detail_item_offline", "&image=", jSONObject.getString("defaultImageUrl"), "&tips=");
        sbC.append(str);
        a(aIProductDetailActivity, jSONObject, sbC.toString(), "recommendParam4SoldOut");
    }

    public final void c(@NotNull AIProductDetailActivity aIProductDetailActivity, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380013258")) {
            iSurgeon.surgeon$dispatch("-1380013258", new Object[]{this, aIProductDetailActivity, jSONObject});
        } else {
            i.f(jSONObject, "globalData");
            a(aIProductDetailActivity, jSONObject, android.taobao.windvane.embed.a.c("https://m.aliexpress.com/imagesearch/productDetailSimilar.html?osf=app_detail_buy_limit&image=", jSONObject.getString("defaultImageUrl")), "recommendParam4PurchaseLimitation");
        }
    }
}
