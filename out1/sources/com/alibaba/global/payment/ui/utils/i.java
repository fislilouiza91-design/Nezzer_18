package com.alibaba.global.payment.ui.utils;

import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPhoneNumberRegexUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneNumberRegexUtils.kt\ncom/alibaba/global/payment/ui/utils/PhoneNumberRegexUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1549#2:39\n1620#2,3:40\n*S KotlinDebug\n*F\n+ 1 PhoneNumberRegexUtils.kt\ncom/alibaba/global/payment/ui/utils/PhoneNumberRegexUtils\n*L\n12#1:39\n12#1:40,3\n*E\n"})
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@NotNull String str, @NotNull List<? extends TextInputFieldData.RegexItemData> list) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194425573")) {
            return (String) iSurgeon.surgeon$dispatch("194425573", new Object[]{str, list});
        }
        for (TextInputFieldData.RegexItemData regexItemData : list) {
            if (regexItemData != null && (str2 = regexItemData.regex) != null) {
                try {
                    if (!Pattern.compile(str2).matcher(str).matches()) {
                        return regexItemData.msg;
                    }
                    continue;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        return null;
    }
}
