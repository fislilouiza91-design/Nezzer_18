package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.MessageFormat;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final String a(@Nullable String str, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809334775")) {
            return (String) iSurgeon.surgeon$dispatch("809334775", new Object[]{str, objArr});
        }
        try {
            String str2 = MessageFormat.format(str, Arrays.copyOf(objArr, objArr.length));
            kotlin.jvm.internal.i.e(str2, "{\n            MessageFor…rn, *arguments)\n        }");
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
