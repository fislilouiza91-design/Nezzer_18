package es;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.InputStream;
import java.io.StringBufferInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements as.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, String> f52402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InputStream f52403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f52404f = new ArrayList();

    public b(String str, String str2, int i12, String str3, Map<String, String> map, InputStream inputStream) {
        this.f52399a = str;
        this.f52400b = str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492381946")) {
            iSurgeon.surgeon$dispatch("-1492381946", new Object[]{this, inputStream});
        } else {
            if (inputStream != null && StringBufferInputStream.class.isAssignableFrom(inputStream.getClass())) {
                throw new IllegalArgumentException("StringBufferInputStream is deprecated and must not be passed to a WebResourceResponse");
            }
            this.f52403e = inputStream;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1649868143")) {
            iSurgeon2.surgeon$dispatch("1649868143", new Object[]{this, Integer.valueOf(i12), str3});
        } else {
            this.f52401c = i12;
            if (str3 == null) {
                com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't be null.");
            } else {
                if (i12 < 100) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be less than 100 " + i12 + ", reasonPhrase: " + str3 + "");
                }
                if (i12 > 599) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be greater than 599.");
                }
                if (i12 > 299 && i12 < 400) {
                    com.aliexpress.adc.utils.d.i("es.b", "statusCode can't be in the [300, 399] range.");
                }
                if (str3.trim().isEmpty()) {
                    com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't be empty.");
                }
                for (int i13 = 0; i13 < str3.length(); i13++) {
                    if (str3.charAt(i13) > 127) {
                        com.aliexpress.adc.utils.d.i("es.b", "reasonPhrase can't contain non-ASCII characters.");
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-852383785")) {
            iSurgeon3.surgeon$dispatch("-852383785", new Object[]{this, map});
        } else {
            this.f52402d = map;
        }
    }

    @Override // as.f
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "607483543") ? (Map) iSurgeon.surgeon$dispatch("607483543", new Object[]{this}) : this.f52402d;
    }

    @Override // as.f
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642633136") ? (String) iSurgeon.surgeon$dispatch("1642633136", new Object[]{this}) : this.f52400b;
    }

    @Override // as.f
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1991250837") ? (String) iSurgeon.surgeon$dispatch("-1991250837", new Object[]{this}) : this.f52399a;
    }

    @Override // as.f
    @Nullable
    public final List<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-96419875") ? (List) iSurgeon.surgeon$dispatch("-96419875", new Object[]{this}) : this.f52404f;
    }

    @Override // as.f
    public final InputStream getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547374780") ? (InputStream) iSurgeon.surgeon$dispatch("1547374780", new Object[]{this}) : this.f52403e;
    }

    @Override // as.f
    public final int getStatusCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402321975") ? ((Integer) iSurgeon.surgeon$dispatch("1402321975", new Object[]{this})).intValue() : this.f52401c;
    }
}
