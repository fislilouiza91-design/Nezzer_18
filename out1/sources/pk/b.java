package pk;

import com.alibaba.global.payment.venmo.VenmoHelperActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.braintreepayments.api.AppSwitchNotAvailableException;
import com.braintreepayments.api.UserCanceledException;
import com.braintreepayments.api.VenmoAccountNonce;
import com.braintreepayments.api.z;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VenmoHelperActivity f15351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f15352c;

    public b(boolean z10, VenmoHelperActivity venmoHelperActivity, z zVar) {
        this.f15350a = z10;
        this.f15351b = venmoHelperActivity;
        this.f15352c = zVar;
    }

    public final void a(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321688546")) {
            iSurgeon.surgeon$dispatch("1321688546", new Object[]{this, exc});
            return;
        }
        i.f(exc, "error");
        boolean z10 = exc instanceof UserCanceledException;
        VenmoHelperActivity venmoHelperActivity = this.f15351b;
        if (z10) {
            VenmoHelperActivity.access$postCancel(venmoHelperActivity);
            return;
        }
        if (exc instanceof AppSwitchNotAvailableException) {
            String string = venmoHelperActivity.getString(2131890294);
            i.e(string, "this@VenmoHelperActivity….pmt_venmo_not_installed)");
            venmoHelperActivity.m(string);
        } else {
            venmoHelperActivity.m("tokenizeAccount " + VenmoHelperActivity.f12508d + " error: " + exc.getMessage());
        }
    }

    public final void b(@NotNull VenmoAccountNonce venmoAccountNonce) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728021212")) {
            iSurgeon.surgeon$dispatch("-728021212", new Object[]{this, venmoAccountNonce});
        } else {
            i.f(venmoAccountNonce, "venmoAccountNonce");
            this.f15351b.l(this.f15352c, i0.k(new Pair[]{new Pair("accountDisplayName", venmoAccountNonce.getEmail()), new Pair("paymentNonceToken", venmoAccountNonce.getString()), new Pair("bindPaymentMethod", String.valueOf(this.f15350a))}));
        }
    }
}
