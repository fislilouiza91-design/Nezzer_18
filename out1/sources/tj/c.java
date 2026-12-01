package tj;

import com.alibaba.global.payment.sdk.pojo.AghBodyInputModel;
import com.alibaba.global.payment.sdk.pojo.AghPaymentMethodDetail;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.wallet.PaymentData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final AghBodyInputModel a(@NotNull PaymentData paymentData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1523293742")) {
            return (AghBodyInputModel) iSurgeon.surgeon$dispatch("1523293742", new Object[]{paymentData});
        }
        kotlin.jvm.internal.i.f(paymentData, "<this>");
        try {
            AghBodyInputModel aghBodyInputModel = new AghBodyInputModel();
            JSONObject jSONObject = new JSONObject(paymentData.toJson()).getJSONObject("paymentMethodData");
            if (jSONObject != null) {
                String string = jSONObject.getJSONObject("tokenizationData").getString("token");
                String string2 = jSONObject.getJSONObject("info").getString("cardNetwork");
                AghPaymentMethodDetail aghPaymentMethodDetail = new AghPaymentMethodDetail();
                aghPaymentMethodDetail.paymentMethodDetailType = "card";
                AghPaymentMethodDetail.Card card = new AghPaymentMethodDetail.Card();
                card.brand = string2;
                card.extenalToken = string;
                card.extenalTokenIssuer = "GOOGLE_PAY";
                aghPaymentMethodDetail.card = card;
                aghBodyInputModel.paymentMethodDetail = aghPaymentMethodDetail;
            }
            return aghBodyInputModel;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
