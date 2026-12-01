package lp1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final com.lazada.msg.ui.video.a a;

    @NonNull
    public final String[] b;
    public int c = 0;

    public a(@NonNull com.lazada.msg.ui.video.a aVar, @NonNull String... strArr) {
        this.a = aVar;
        this.b = strArr;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375319784")) {
            return (String) iSurgeon.surgeon$dispatch("-1375319784", new Object[]{this});
        }
        while (true) {
            int i = this.c;
            String[] strArr = this.b;
            if (i >= strArr.length) {
                return null;
            }
            if (!TextUtils.isEmpty(strArr[i])) {
                return strArr[this.c];
            }
            this.c++;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410925163")) {
            iSurgeon.surgeon$dispatch("-1410925163", new Object[]{this});
            return;
        }
        this.c++;
        String strA = a();
        com.lazada.msg.ui.video.a aVar = this.a;
        if (strA != null) {
            aVar.H2(strA);
        } else {
            aVar.hideLoading();
            aVar.K2();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751690776")) {
            iSurgeon.surgeon$dispatch("-1751690776", new Object[]{this});
            return;
        }
        this.c = 0;
        boolean zIsEmpty = TextUtils.isEmpty(a());
        com.lazada.msg.ui.video.a aVar = this.a;
        if (zIsEmpty) {
            aVar.hideLoading();
            aVar.K2();
        } else {
            aVar.showLoading();
            aVar.H2(this.b[this.c]);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290635394")) {
            iSurgeon.surgeon$dispatch("-1290635394", new Object[]{this});
        }
    }
}
