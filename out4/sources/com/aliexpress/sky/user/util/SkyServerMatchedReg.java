package com.aliexpress.sky.user.util;

import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/sky/user/util/SkyServerMatchedReg;", "Ljava/io/Serializable;", "<init>", "()V", "Companion", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyServerMatchedReg implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.sky.user.util.SkyServerMatchedReg$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a(@Nullable String str, @Nullable List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2072763858")) {
                return (String) iSurgeon.surgeon$dispatch("-2072763858", new Object[]{this, str, list, null});
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    RegisterCheckRules.ShowRules showRules = (RegisterCheckRules.ShowRules) it.next();
                    try {
                        Matcher matcher = Pattern.compile(showRules.getReg(), 0).matcher(str);
                        String regOpts = showRules.getRegOpts();
                        kotlin.jvm.internal.i.e(regOpts, "reg.regOpts");
                        str = kotlin.text.w.u(regOpts, "g", false) ? matcher.replaceAll(showRules.getResult()) : matcher.replaceFirst(showRules.getResult());
                    } catch (Exception e) {
                        e.printStackTrace();
                        dm.j.a("SkyServerMatchedReg_handleRules", e);
                    }
                }
            }
            return str;
        }
    }
}
