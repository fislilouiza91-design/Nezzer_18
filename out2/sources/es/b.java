package es;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.InputStream;
import java.io.StringBufferInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements as.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;
    public final int c;
    public final Map<String, String> d;
    public final InputStream e;
    public final ArrayList f = new ArrayList();

    public b(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        this.a = str;
        this.b = str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492381946")) {
            iSurgeon.surgeon$dispatch("-1492381946", new Object[]{this, inputStream});
        } else {
            if (inputStream != null && StringBufferInputStream.class.isAssignableFrom(inputStream.getClass())) {
                throw new IllegalArgumentException("StringBufferInputStream is deprecated and must not be passed to a WebResourceResponse");
            }
            this.e = inputStream;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1649868143")) {
            iSurgeon2.surgeon$dispatch("1649868143", new Object[]{this, Integer.valueOf(i), str3});
        } else {
            this.c = i;
            if (str3 == null) {
                com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't be null.");
            } else {
                if (i < 100) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be less than 100 " + i + ", reasonPhrase: " + str3 + InitSecurityBridge.BLANK_STRING);
                }
                if (i > 599) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be greater than 599.");
                }
                if (i > 299 && i < 400) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be in the [300, 399] range.");
                }
                if (str3.trim().isEmpty()) {
                    com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't be empty.");
                }
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    if (str3.charAt(i2) > 127) {
                        com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't contain non-ASCII characters.");
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-852383785")) {
            iSurgeon3.surgeon$dispatch("-852383785", new Object[]{this, map});
        } else {
            this.d = map;
        }
    }

    @Override // as.f
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "607483543") ? (Map) iSurgeon.surgeon$dispatch("607483543", new Object[]{this}) : this.d;
    }

    @Override // as.f
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642633136") ? (String) iSurgeon.surgeon$dispatch("1642633136", new Object[]{this}) : this.b;
    }

    @Override // as.f
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1991250837") ? (String) iSurgeon.surgeon$dispatch("-1991250837", new Object[]{this}) : this.a;
    }

    @Override // as.f
    @Nullable
    public final List<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-96419875") ? (List) iSurgeon.surgeon$dispatch("-96419875", new Object[]{this}) : this.f;
    }

    @Override // as.f
    public final InputStream getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547374780") ? (InputStream) iSurgeon.surgeon$dispatch("1547374780", new Object[]{this}) : this.e;
    }

    @Override // as.f
    public final int getStatusCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402321975") ? ((Integer) iSurgeon.surgeon$dispatch("1402321975", new Object[]{this})).intValue() : this.c;
    }
}
