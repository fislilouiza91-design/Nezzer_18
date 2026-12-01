package um0;

import com.aliexpress.module.coinsdk.service.account.CoinEntryViewType;
import com.aliexpress.module.cointask.account.model.CoinAccountModel;
import com.aliexpress.module.cointask.account.model.LoginState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f70807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f70808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Long f70809c;

        public a(boolean z12, boolean z13, Long l12) {
            this.f70807a = z12;
            this.f70808b = z13;
            this.f70809c = l12;
        }
    }

    public static a a(CoinEntryViewType coinEntryViewType, CoinAccountModel coinAccountModel) {
        boolean z12 = false;
        if (coinEntryViewType == CoinEntryViewType.ICON_ONLY || coinAccountModel.loginState != LoginState.LOGGED_IN) {
            return new a(false, false, null);
        }
        Long l12 = coinAccountModel.coinNum;
        boolean z13 = l12 != null && l12.longValue() == 0;
        String str = coinAccountModel.amountText;
        boolean z14 = (str == null || str.length() <= 0 || z13) ? false : true;
        if (coinEntryViewType == CoinEntryViewType.ICON_BALANCE) {
            return new a(z14, false, null);
        }
        if (z14 && coinAccountModel.coinBalance != null) {
            z12 = true;
        }
        return new a(z14, z12, coinAccountModel.coinBalance);
    }
}
