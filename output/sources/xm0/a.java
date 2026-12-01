package xm0;

import com.aliexpress.module.cointask.account.model.CoinAccountModel;
import com.aliexpress.module.cointask.account.model.DataStatus;
import com.aliexpress.module.cointask.account.model.LoginState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoinAccountModel f73231a;

    public final synchronized void a(long j12) {
        LoginState loginState = LoginState.LOGGED_OUT;
        DataStatus dataStatus = DataStatus.IDLE;
        Boolean bool = Boolean.FALSE;
        CoinAccountModel coinAccountModel = this.f73231a;
        c(new CoinAccountModel(loginState, dataStatus, null, null, bool, null, coinAccountModel.title, coinAccountModel.subTitle, coinAccountModel.iconUrl, coinAccountModel.actionUrl, null, 0L, j12, null), j12);
    }

    public final synchronized CoinAccountModel b() {
        return this.f73231a;
    }

    public final synchronized CoinAccountModel c(CoinAccountModel coinAccountModel, long j12) {
        CoinAccountModel coinAccountModelWithMeta;
        try {
            coinAccountModelWithMeta = coinAccountModel.withMeta(this.f73231a.businessEquals(coinAccountModel) ? this.f73231a.version : this.f73231a.version + 1, j12);
            this.f73231a = coinAccountModelWithMeta;
        } catch (Throwable th2) {
            throw th2;
        }
        return coinAccountModelWithMeta;
    }

    public final synchronized void d(Long l12, long j12) {
        CoinAccountModel coinAccountModel = this.f73231a;
        c(new CoinAccountModel(coinAccountModel.loginState, coinAccountModel.status, coinAccountModel.claimableCount, coinAccountModel.coinBalance, coinAccountModel.coinNum, coinAccountModel.showRedDot, coinAccountModel.amountText, coinAccountModel.title, coinAccountModel.subTitle, coinAccountModel.iconUrl, coinAccountModel.actionUrl, l12, 0L, j12, coinAccountModel.errorCode), j12);
    }
}
