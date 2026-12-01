package com.alibaba.global.payment.sdk.util;

import com.alibaba.global.payment.sdk.pojo.CardBrandItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCardUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardUtils.kt\ncom/alibaba/global/payment/sdk/util/CardUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n288#2,2:19\n*S KotlinDebug\n*F\n+ 1 CardUtils.kt\ncom/alibaba/global/payment/sdk/util/CardUtils\n*L\n8#1:19,2\n*E\n"})
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@NotNull String str, @Nullable List<? extends CardBrandItem> list) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829829127")) {
            return (String) iSurgeon.surgeon$dispatch("-1829829127", new Object[]{str, list});
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((CardBrandItem) next).name, str));
            CardBrandItem cardBrandItem = (CardBrandItem) next;
            if (cardBrandItem != null) {
                return cardBrandItem.icon;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936415114")) {
            return (String) iSurgeon.surgeon$dispatch("1936415114", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, "cardNumber");
        if (str.length() <= 10) {
            return str;
        }
        String strSubstring = str.substring(0, 4);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring2 = str.substring(4, 6);
        kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring3 = str.substring(str.length() - 4, str.length());
        kotlin.jvm.internal.i.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        return String.format("%s %s****** %s", Arrays.copyOf(new Object[]{strSubstring, strSubstring2, strSubstring3}, 3));
    }
}
