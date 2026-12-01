package zp;

import android.text.TextUtils;
import as.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHtmlResponseItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HtmlResponseItem.kt\ncom/aliexpress/adc/bridge/systemwebview/net/bean/HtmlResponseItem\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n215#2,2:80\n1#3:82\n*S KotlinDebug\n*F\n+ 1 HtmlResponseItem.kt\ncom/aliexpress/adc/bridge/systemwebview/net/bean/HtmlResponseItem\n*L\n26#1:80,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @Nullable
    public LinkedHashMap c;

    @Nullable
    public yp.a d;

    @NotNull
    public String b = "text/html";

    @NotNull
    public String e = "UTF-8";

    public b(int i) {
        this.a = i;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030354223")) {
            iSurgeon.surgeon$dispatch("-2030354223", new Object[]{this});
            return;
        }
        yp.a aVar = this.d;
        if (aVar != null) {
            aVar.f();
        }
    }

    @NotNull
    public final f b() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95454922")) {
            return (f) iSurgeon.surgeon$dispatch("95454922", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1881220008")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1881220008", new Object[]{this})).booleanValue();
        } else if (this.d != null && this.a == 200) {
            zBooleanValue = true;
        }
        return new as.b(this.b, this.e, this.a, zBooleanValue ? "ok" : "fail", this.c, this.d);
    }

    public final String c(String str) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331022134")) {
            return (String) iSurgeon.surgeon$dispatch("1331022134", new Object[]{this, str});
        }
        Iterator it = w.M(str, new String[]{";"}, 0, 6).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t.t(w.X((String) next).toString(), "charset=", true));
        String str2 = (String) next;
        if (str2 != null) {
            return w.X(w.Q(str2, "=")).toString();
        }
        return null;
    }

    public final void d(@Nullable Map<String, List<String>> map) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127184974")) {
            iSurgeon.surgeon$dispatch("2127184974", new Object[]{this, map});
            return;
        }
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                String str2 = (String) y.I(entry.getValue());
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "445182476")) {
                    iSurgeon2.surgeon$dispatch("445182476", new Object[]{this, key, str2});
                } else {
                    LinkedHashMap linkedHashMap = this.c;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        this.c = linkedHashMap;
                    }
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(str2)) {
                        if (linkedHashMap.containsKey(key)) {
                            synchronized (linkedHashMap) {
                                str2 = ((String) linkedHashMap.get(key)) + "; " + str2;
                                l lVar = l.a;
                            }
                        }
                        linkedHashMap.put(key, str2);
                    }
                }
                if (t.m(entry.getKey(), "content-type", true)) {
                    try {
                        String str3 = (String) y.I(entry.getValue());
                        String string = null;
                        if (str3 != null) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "780502321")) {
                                string = (String) iSurgeon3.surgeon$dispatch("780502321", new Object[]{this, str3});
                            } else if (str3.length() != 0 && (str = (String) y.I(w.M(str3, new String[]{";"}, 0, 6))) != null) {
                                string = w.X(str).toString();
                            }
                            if (string == null) {
                                string = this.b;
                            }
                            this.b = string;
                            String strC = c(str3);
                            if (strC == null) {
                                strC = this.e;
                            }
                            this.e = strC;
                            string = l.a;
                        }
                        Result.constructor-impl(string);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                }
            }
        }
    }

    public final void e(@Nullable yp.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451431987")) {
            iSurgeon.surgeon$dispatch("-1451431987", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978110289")) {
            iSurgeon.surgeon$dispatch("-978110289", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
        }
    }

    public final void g(int i, @NotNull byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191249281")) {
            iSurgeon.surgeon$dispatch("-191249281", new Object[]{this, bArr, Integer.valueOf(i)});
            return;
        }
        yp.a aVar = this.d;
        if (aVar != null) {
            aVar.h(i, bArr);
        }
    }
}
