package p61;

import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.SettingsFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SettingsFragment.b.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ HashMap c;

    /* JADX INFO: renamed from: p61.a$a, reason: collision with other inner class name */
    public class C0108a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0108a() {
        }

        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1394612702")) {
                iSurgeon.surgeon$dispatch("-1394612702", new Object[]{this, Integer.valueOf(i), str, null});
            } else {
                a.this.a.b(i, str);
            }
        }

        public final void b(AccountActiveInfo accountActiveInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-866607412")) {
                iSurgeon.surgeon$dispatch("-866607412", new Object[]{this, accountActiveInfo, null});
            } else {
                a.this.a.d(accountActiveInfo);
            }
        }
    }

    public a(SettingsFragment.b.a aVar, String str, HashMap map) {
        this.a = aVar;
        this.b = str;
        this.c = map;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250078826")) {
            iSurgeon.surgeon$dispatch("1250078826", new Object[]{this});
        } else {
            this.a.a();
        }
    }

    public final void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573227915")) {
            iSurgeon.surgeon$dispatch("-573227915", new Object[]{this, str, str2});
            return;
        }
        this.a.c(str, str2);
        pl.a.h().a(this.b, str, str2, this.c, new C0108a());
    }
}
