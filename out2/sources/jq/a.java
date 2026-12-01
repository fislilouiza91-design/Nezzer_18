package jq;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.controller.AppController;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final c a(@NotNull String str, @NotNull Uri uri, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799763317")) {
            return (c) iSurgeon.surgeon$dispatch("1799763317", new Object[]{str, uri, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(uri, "uri");
        return new AppController(str, uri, i, z);
    }

    public static c b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897239642")) {
            return (c) iSurgeon.surgeon$dispatch("897239642", new Object[]{str, Integer.valueOf(i), true});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return new AppController(str, x.b(str), i, true);
    }
}
