package com.aliexpress.w.library.widget.validator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.RegexItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\ncom/aliexpress/w/library/widget/validator/Utils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,30:1\n1#2:31\n1#2:42\n1603#3,9:32\n1855#3:41\n1856#3:43\n1612#3:44\n37#4,2:45\n*S KotlinDebug\n*F\n+ 1 Utils.kt\ncom/aliexpress/w/library/widget/validator/Utils\n*L\n29#1:42\n29#1:32,9\n29#1:41\n29#1:43\n29#1:44\n29#1:45,2\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final f a(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737740229")) {
            return (f) iSurgeon.surgeon$dispatch("1737740229", new Object[]{arrayList});
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RegexItem regexItem = (RegexItem) it.next();
            String regex = regexItem.getRegex();
            d dVarA = regex != null ? g.a(regex, regexItem.getMsg()) : null;
            if (dVarA != null) {
                arrayList2.add(dVarA);
            }
        }
        return new c((f[]) arrayList2.toArray(new d[0]));
    }
}
