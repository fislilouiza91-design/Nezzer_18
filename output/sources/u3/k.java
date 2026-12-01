package u3;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import java.net.Inet6Address;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inet6Address f70303b;

    public k(Inet6Address inet6Address, int i12) {
        this.f70302a = i12;
        this.f70303b = inet6Address;
    }

    public final String toString() {
        return this.f70303b.getHostAddress() + MMYYInputEditText.Separator + this.f70302a;
    }
}
