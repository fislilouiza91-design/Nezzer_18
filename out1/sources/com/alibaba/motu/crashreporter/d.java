package com.alibaba.motu.crashreporter;

import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.aliexpress.turtle.Tshell;
import com.aliexpress.turtle.base.pojo.ThreadExceptionStrategy;
import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements UncaughtExceptionIgnore {
    public final String getName() {
        return "DynamicNonSystemThreadIgnore";
    }

    public final boolean uncaughtExceptionIgnore(Thread thread, Throwable th2) {
        ThreadExceptionStrategy threadExceptionStrategy;
        try {
            if (u.b()) {
                return false;
            }
            String name = thread.getName();
            if (!x.c(name) && (threadExceptionStrategy = Tshell.getInstance().getThreadExceptionStrategy()) != null) {
                if (threadExceptionStrategy.isEnabled()) {
                    if (threadExceptionStrategy.ignoreAll) {
                        return true;
                    }
                    List list = threadExceptionStrategy.ignoreNameList;
                    if (list != null && list.contains(name)) {
                        return true;
                    }
                    List list2 = threadExceptionStrategy.ignoreRegexList;
                    if (list2 != null) {
                        for (int i10 = 0; i10 < list2.size(); i10++) {
                            try {
                                if (Pattern.compile((String) list2.get(i10)).matcher(name).find()) {
                                    return true;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (thread.isDaemon()) {
                    }
                }
            }
            return true;
        } catch (Throwable unused2) {
        }
        return false;
    }
}
