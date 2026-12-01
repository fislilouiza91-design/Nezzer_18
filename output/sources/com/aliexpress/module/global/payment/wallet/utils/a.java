package com.aliexpress.module.global.payment.wallet.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nStringUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringUtil.kt\ncom/aliexpress/module/global/payment/wallet/utils/StringUtilKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1174#2,2:85\n288#3,2:87\n1855#3,2:89\n*S KotlinDebug\n*F\n+ 1 StringUtil.kt\ncom/aliexpress/module/global/payment/wallet/utils/StringUtilKt\n*L\n14#1:85,2\n72#1:87,2\n77#1:89,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:11:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[LOOP:0: B:25:0x004b->B:29:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[SYNTHETIC] */
    public static final boolean a(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        boolean z12;
        boolean z13;
        int length;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718182918")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("718182918", new Object[]{charSequence, charSequence2})).booleanValue();
        }
        if (charSequence != charSequence2) {
            if (charSequence == null) {
                i.c(charSequence2);
                if (charSequence2.length() != 0) {
                    if (charSequence == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (charSequence2 == null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12 != z13) {
                        return true;
                    }
                    if (charSequence == null) {
                        return false;
                    }
                    length = charSequence.length();
                    i.c(charSequence2);
                    if (length != charSequence2.length()) {
                        return true;
                    }
                    for (i12 = 0; i12 < length; i12++) {
                        if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                            return true;
                        }
                    }
                }
            } else {
                if (charSequence == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (charSequence2 == null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z12 != z13) {
                    return true;
                }
                if (charSequence == null) {
                    return false;
                }
                length = charSequence.length();
                i.c(charSequence2);
                if (length != charSequence2.length()) {
                    return true;
                }
                while (i12 < length) {
                    if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
