package com.aliexpress.adc.monitor;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcSpmTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcSpmTracker.kt\ncom/aliexpress/adc/monitor/AdcSpmTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,42:1\n731#2,9:43\n37#3,2:52\n*S KotlinDebug\n*F\n+ 1 AdcSpmTracker.kt\ncom/aliexpress/adc/monitor/AdcSpmTracker\n*L\n25#1:43,9\n26#1:52,2\n*E\n"})
public final class c extends ke.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String c;

    @NotNull
    public String d;

    public final void g(@Nullable String str) {
        List listF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1712537592")) {
            iSurgeon.surgeon$dispatch("-1712537592", new Object[]{this, str});
            return;
        }
        super.g(str);
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            List listSplit = new Regex("\\.").split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listF0 = EmptyList.INSTANCE;
                        break;
                    } else if (((String) listIterator.previous()).length() != 0) {
                        listF0 = y.f0(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listF0 = EmptyList.INSTANCE;
                break;
            }
            String[] strArr = (String[]) listF0.toArray(new String[0]);
            if (strArr.length >= 4) {
                this.c = TextUtils.isEmpty(strArr[0]) ? "a1z65" : strArr[0];
                this.d = TextUtils.isEmpty(strArr[1]) ? "0" : strArr[1];
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-744107190") ? (String) iSurgeon.surgeon$dispatch("-744107190", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532756277") ? (String) iSurgeon.surgeon$dispatch("-532756277", new Object[]{this}) : this.d;
    }
}
