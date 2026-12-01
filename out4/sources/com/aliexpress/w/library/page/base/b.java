package com.aliexpress.w.library.page.base;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("Visa", "w_card_visa"), new Pair("Jcb", "w_card_jcb"), new Pair("Mastercard", "w_card_mastercard"), new Pair("Discover", "w_card_discover"), new Pair("Diners", "w_card_diners"), new Pair("Mastro", "w_card_maestro"), new Pair("Elo", "w_card_eio"), new Pair("HiperCard", "w_card_hipercard"), new Pair("Mir", "w_card_mir"), new Pair("Troy", "w_card_troy"), new Pair("Amex", "w_card_american_express"), new Pair("UnionPay", "w_card_union_pay")});

    static {
        Variation variation;
        if (GdmNetConfig.e().l()) {
            return;
        }
        VariationSet variationSetB = vf0.c.d().b("wallet_client", "wallet_anc");
        i.a((variationSetB == null || (variation = variationSetB.getVariation("ancEnable")) == null) ? null : variation.getValueAsString(ConnectionServiceManager.TYPE_NONE), "1");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1297774792") ? (Map) iSurgeon.surgeon$dispatch("1297774792", new Object[]{this}) : b;
    }

    public final boolean b(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634662399")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-634662399", new Object[]{this, charSequence})).booleanValue();
        }
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.c(charSequence);
        return patternCompile.matcher(charSequence).matches();
    }
}
