package ic0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchResult;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lic0/a;", "Lva0/a;", "Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchResult;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 4, 0})
public final class a extends va0.a<AreaSearchResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;
    public final String c;

    public a() {
        super(fc0.a.b);
        this.a = "country";
        this.b = "query";
        this.c = "targetLanguage";
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680337576")) {
            iSurgeon.surgeon$dispatch("-1680337576", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("bizType", str);
        }
    }

    @NotNull
    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81329484")) {
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest(this.a, str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716206652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1716206652", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796041214")) {
        } else {
            i.g(str, "query");
            putRequest(this.b, str);
        }
    }

    @NotNull
    public final void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1644551883")) {
        } else {
            i.g(str, "targetLanguage");
            putRequest(this.c, str);
        }
    }
}
