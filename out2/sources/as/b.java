package as;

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
public final class b implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;
    public int c;
    public Map<String, String> d;
    public final InputStream e;
    public final ArrayList f;

    public b(String str, String str2, InputStream inputStream) {
        this.f = new ArrayList();
        this.a = str;
        this.b = str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826701461")) {
            iSurgeon.surgeon$dispatch("-826701461", new Object[]{this, inputStream});
        } else {
            if (inputStream != null && StringBufferInputStream.class.isAssignableFrom(inputStream.getClass())) {
                throw new IllegalArgumentException("StringBufferInputStream is deprecated and must not be passed to a WebResourceResponse");
            }
            this.e = inputStream;
        }
    }

    @Override // as.f
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1780823676") ? (Map) iSurgeon.surgeon$dispatch("1780823676", new Object[]{this}) : this.d;
    }

    @Override // as.f
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1986653675") ? (String) iSurgeon.surgeon$dispatch("-1986653675", new Object[]{this}) : this.b;
    }

    @Override // as.f
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1325570352") ? (String) iSurgeon.surgeon$dispatch("-1325570352", new Object[]{this}) : this.a;
    }

    @Override // as.f
    @Nullable
    public final List<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1917385880") ? (List) iSurgeon.surgeon$dispatch("1917385880", new Object[]{this}) : this.f;
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196983204")) {
            iSurgeon.surgeon$dispatch("-1196983204", new Object[]{this, str});
            return;
        }
        ArrayList arrayList = this.f;
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    public final void f(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161421970")) {
            iSurgeon.surgeon$dispatch("1161421970", new Object[]{this, map});
        } else {
            this.d = map;
        }
    }

    public final void g(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015863018")) {
            iSurgeon.surgeon$dispatch("1015863018", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        this.c = i;
        if (str == null) {
            com.aliexpress.adc.utils.d.i("as.b", "reasonPhrase can't be null.");
            return;
        }
        if (i < 100) {
            com.aliexpress.adc.utils.d.i("as.b", "statusCode can't be less than 100 " + i + ", reasonPhrase: " + str + InitSecurityBridge.BLANK_STRING);
        }
        if (i > 599) {
            com.aliexpress.adc.utils.d.i("as.b", "statusCode can't be greater than 599.");
        }
        if (i > 299 && i < 400) {
            com.aliexpress.adc.utils.d.i("as.b", "statusCode can't be in the [300, 399] range.");
        }
        if (str.trim().isEmpty()) {
            com.aliexpress.adc.utils.d.i("as.b", "reasonPhrase can't be empty.");
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) > 127) {
                com.aliexpress.adc.utils.d.i("as.b", "reasonPhrase can't contain non-ASCII characters.");
            }
        }
    }

    @Override // as.f
    public final InputStream getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "460469687") ? (InputStream) iSurgeon.surgeon$dispatch("460469687", new Object[]{this}) : this.e;
    }

    @Override // as.f
    public final int getStatusCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-960404366") ? ((Integer) iSurgeon.surgeon$dispatch("-960404366", new Object[]{this})).intValue() : this.c;
    }

    public b(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        this(str, str2, inputStream);
        g(i, str3);
        f(map);
    }
}
