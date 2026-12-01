package j20;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import kotlin.jvm.internal.i;
import m20.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final k20.b a;
    public DefaultRule b;
    public final Handler c;

    public a(@NotNull Handler handler, @NotNull k20.b bVar) {
        i.g(handler, "mHandler");
        i.g(bVar, "mStorage");
        this.c = handler;
        this.a = bVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329238004")) {
            iSurgeon.surgeon$dispatch("-329238004", new Object[]{this});
        } else {
            this.c.postDelayed(this, 60000);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultRule defaultRule;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636671101")) {
            iSurgeon.surgeon$dispatch("-1636671101", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1194696435")) {
            defaultRule = (DefaultRule) iSurgeon2.surgeon$dispatch("1194696435", new Object[]{this});
        } else {
            if (this.b == null) {
                this.b = this.a.a();
            }
            defaultRule = this.b;
        }
        Handler handler = this.c;
        if (defaultRule != null) {
            int iC = e.a.c(60, defaultRule.getDataPickRate());
            if (iC <= 0) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2015612621")) {
                    iSurgeon3.surgeon$dispatch("-2015612621", new Object[]{this});
                    return;
                } else {
                    handler.removeCallbacks(this);
                    return;
                }
            }
            b.a.a(defaultRule);
            i = iC;
        }
        handler.postDelayed(this, Math.max(i, 60) * SecExceptionCode.SEC_ERROR_ATLAS_ENC);
    }
}
