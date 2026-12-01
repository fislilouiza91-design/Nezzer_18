package zl;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final g a;
    public final Handler b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1452159657")) {
                iSurgeon.surgeon$dispatch("1452159657", new Object[]{this});
            } else {
                h.c(h.this);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public b(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-355294806")) {
                iSurgeon.surgeon$dispatch("-355294806", new Object[]{this});
            } else {
                h.d(h.this, this.a, this.b);
            }
        }
    }

    public h(@Nullable g gVar) {
        this.a = gVar;
    }

    public static void c(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324563733")) {
            iSurgeon.surgeon$dispatch("324563733", new Object[]{hVar});
        } else {
            ql.e.b().c().a("user_refresh_token_suc", null);
        }
    }

    public static void d(h hVar, int i, String str) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061168202")) {
            iSurgeon.surgeon$dispatch("-1061168202", new Object[]{hVar, Integer.valueOf(i), str});
            return;
        }
        em.b bVarC = ql.e.b().c();
        if (bVarC != null) {
            HashMap map = new HashMap();
            map.put("errCode", g.a.a(i));
            if (!TextUtils.isEmpty(str)) {
                map.put("errMsg", str);
            }
            bVarC.a("user_refresh_token_error", map);
        }
    }

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792615019")) {
            iSurgeon.surgeon$dispatch("-1792615019", new Object[]{this, refreshTokenInfo});
            return;
        }
        g gVar = this.a;
        if (gVar != null) {
            gVar.a(refreshTokenInfo);
        }
        this.b.post(new a());
    }

    @Override // zl.g
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84365380")) {
            iSurgeon.surgeon$dispatch("84365380", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        g gVar = this.a;
        if (gVar != null) {
            gVar.b(i, str);
        }
        this.b.post(new b(i, str));
    }
}
