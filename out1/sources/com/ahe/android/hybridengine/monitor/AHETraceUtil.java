package com.ahe.android.hybridengine.monitor;

import android.os.Trace;
import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHETraceUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Integer> f5259a = null;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHETraceSupportType {
    }

    static {
        new ArrayList<Integer>() { // from class: com.ahe.android.hybridengine.monitor.AHETraceUtil.1
            {
                add(1);
                add(2);
                add(3);
            }
        };
    }

    public static void a(int i10, @NonNull String... strArr) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132001267")) {
            iSurgeon.surgeon$dispatch("1132001267", new Object[]{Integer.valueOf(i10), strArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-58153440") ? ((Boolean) iSurgeon2.surgeon$dispatch("-58153440", new Object[]{Integer.valueOf(i10)})).booleanValue() : false) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1410772185")) {
                string = (String) iSurgeon3.surgeon$dispatch("1410772185", new Object[]{strArr});
            } else if (strArr.length == 0) {
                string = CodeInputView.EMPTY_TEXT;
            } else if (strArr.length == 1) {
                string = strArr[0];
            } else {
                StringBuilder sb2 = new StringBuilder();
                for (String str : strArr) {
                    sb2.append(str);
                }
                string = sb2.toString();
            }
            Trace.beginSection(string);
        }
    }

    public static void b(@NonNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137774472")) {
            iSurgeon.surgeon$dispatch("1137774472", new Object[]{strArr});
        } else {
            a(1, strArr);
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234506903")) {
            iSurgeon.surgeon$dispatch("-234506903", new Object[0]);
        } else {
            d(1);
        }
    }

    public static void d(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320250042")) {
            iSurgeon.surgeon$dispatch("1320250042", new Object[]{Integer.valueOf(i10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-58153440") ? ((Boolean) iSurgeon2.surgeon$dispatch("-58153440", new Object[]{Integer.valueOf(i10)})).booleanValue() : false) {
            Trace.endSection();
        }
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583417289")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1583417289", new Object[0])).booleanValue();
        }
        return false;
    }
}
