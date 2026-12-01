package p61;

import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.SettingsFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsFragment.b.a f65553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f65554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f65555c;

    /* JADX INFO: renamed from: p61.a$a, reason: collision with other inner class name */
    public class C0846a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0846a() {
        }

        public final void a(int i12, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1394612702")) {
                iSurgeon.surgeon$dispatch("-1394612702", new Object[]{this, Integer.valueOf(i12), str, null});
            } else {
                a.this.f65553a.b(i12, str);
            }
        }

        public final void b(AccountActiveInfo accountActiveInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-866607412")) {
                iSurgeon.surgeon$dispatch("-866607412", new Object[]{this, accountActiveInfo, null});
            } else {
                a.this.f65553a.d(accountActiveInfo);
            }
        }
    }

    public a(SettingsFragment.b.a aVar, String str, HashMap map) {
        this.f65553a = aVar;
        this.f65554b = str;
        this.f65555c = map;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250078826")) {
            iSurgeon.surgeon$dispatch("1250078826", new Object[]{this});
        } else {
            this.f65553a.a();
        }
    }

    public final void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573227915")) {
            iSurgeon.surgeon$dispatch("-573227915", new Object[]{this, str, str2});
            return;
        }
        this.f65553a.c(str, str2);
        pl.a.h().a(this.f65554b, str, str2, this.f65555c, new C0846a());
    }
}
