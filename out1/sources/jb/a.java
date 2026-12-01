package jb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.embedview.search.AEAdcSearchbarProxy;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements uq.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@Nullable String str, @Nullable String str2, @NotNull AEAdcSearchbarProxy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484529270")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-484529270", new Object[]{this, str, str2, aVar})).booleanValue();
        }
        return true;
    }

    @NotNull
    public final View b(@Nullable Context context, @NotNull Map<String, ? extends Object> map, @NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508668308")) {
            return (View) iSurgeon.surgeon$dispatch("1508668308", new Object[]{this, context, map, viewGroup});
        }
        i.f(map, "params");
        i.f(viewGroup, "parentView");
        return new View(context);
    }

    @NotNull
    public final Bitmap getSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122370302")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("2122370302", new Object[]{this});
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(null);
        i.e(bitmapDecodeFile, "decodeFile(null)");
        return bitmapDecodeFile;
    }

    public final void onAttachedToWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466967777")) {
            iSurgeon.surgeon$dispatch("-1466967777", new Object[]{this});
        }
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881920001")) {
            iSurgeon.surgeon$dispatch("-1881920001", new Object[]{this});
        }
    }

    public final void onDetachedFromWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751286052")) {
            iSurgeon.surgeon$dispatch("-1751286052", new Object[]{this});
        }
    }

    public final void onParamChanged(@Nullable String[] strArr, @Nullable String[] strArr2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500469386")) {
            iSurgeon.surgeon$dispatch("1500469386", new Object[]{this, strArr, strArr2});
        }
    }

    public final void onVisibilityChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517577516")) {
            iSurgeon.surgeon$dispatch("1517577516", new Object[]{this, Integer.valueOf(i10)});
        }
    }
}
