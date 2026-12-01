package ic0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.PostcodeAutoCompleteResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lic0/b;", "Lva0/a;", "Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteResult;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 4, 0})
public final class b extends va0.a<PostcodeAutoCompleteResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(fc0.a.c);
    }

    @NotNull
    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660413516")) {
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("country", str);
        }
    }

    @NotNull
    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732717841")) {
        } else {
            putRequest("postCode", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788897052")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("788897052", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12563765")) {
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("targetLanguage", str);
        }
    }

    @NotNull
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984947313")) {
        } else {
            if (TextUtils.isEmpty("postCodeSearch")) {
                return;
            }
            putRequest("targetScene", "postCodeSearch");
        }
    }
}
