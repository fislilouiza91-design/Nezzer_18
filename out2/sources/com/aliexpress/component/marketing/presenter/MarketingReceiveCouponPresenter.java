package com.aliexpress.component.marketing.presenter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cb0.b;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import com.aliexpress.service.utils.x;
import hc.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class MarketingReceiveCouponPresenter extends h {
    public final a a;

    public enum SellerCouponErrorCodeEnum {
        COUPON_ID_IS_NOT_VALID("1001", "COUPON_ID_IS_NOT_VALID", "coupon_id_is_not_valid@sellerCouponErrorMSG"),
        COUPON_DO_NOT_EXIST("1002", "COUPON_DO_NOT_EXIST", "coupon_do_not_exist@sellerCouponErrorMSG"),
        USE_COUPON_IS_OVERDUE("1003", "USE_COUPON_IS_OVERDUE", "use_coupon_is_overdue@sellerCouponErrorMSG"),
        COUPON_STATUS_ERROR("1004", "COUPON_STATUS_ERROR", "coupon_status_error@sellerCouponErrorMSG"),
        COUPON_PROMOTION_STATUS_ERROR("1005", "COUPON_PROMOTION_STATUS_ERROR", "coupon_promotion_status_error@sellerCouponErrorMSG"),
        COUPON_PROMOTION_FINISH("1006", "COUPON_PROMOTION_FINISH", "coupon_promotion_finish@sellerCouponErrorMSG"),
        COUPON_PROMOTION_NOT_BEGIN("1007", "COUPON_PROMOTION_NOT_BEGIN", "coupon_promotion_not_begin@sellerCouponErrorMSG"),
        BUYER_COUPON_UPPER_LIMIT("1008", "BUYER_COUPON_UPPER_LIMIT", "buyer_coupon_upper_limit@sellerCouponErrorMSG"),
        ORDER_TO_LOWER("1009", "ORDER_TO_LOWER", "order_to_lower@sellerCouponErrorMSG"),
        COUPON_PROMOTION_NOT_EXIST("1010", "COUPON_PROMOTION_NOT_EXIST", "coupon_promotion_not_exist@sellerCouponErrorMSG"),
        COUPON_TYPE_NOT_MEET("1011", "COUPON_TYPE_NOT_MEET", "coupon_type_not_meet@sellerCouponErrorMSG"),
        ACQUIRE_SELLER_COUPON_LOCK_ERROR("1012", "ACQUIRE_SELLER_COUPON_LOCK_ERROR", "acquire_seller_coupon_lock_error@sellerCouponErrorMSG"),
        TOTAL_RELEASE_NUM_TO_LIMIT("1013", "TOTAL_RELEASE_NUM_TO_LIMIT", "total_release_num_to_limit@sellerCouponErrorMSG"),
        COUPON_PARAM_ERROR("9000", "COUPON_PARAM_ERROR", "coupon_param_error@sellerCouponErrorMSG"),
        SYSTEM_ERROR("9001", "SYSTEM_ERROR", "system_error@sellerCouponErrorMSG"),
        MTEE_ERROR("00", "MTEE_ERROR", "mtee_error@sellerCouponErrorMSG"),
        SUCCESS("0", "SUCCESS", "success@sellerCouponErrorMSG");

        private String code;
        private String copyKey;
        private String desc;

        SellerCouponErrorCodeEnum(String str, String str2, String str3) {
            this.code = str;
            this.desc = str2;
            this.copyKey = str3;
        }

        public static SellerCouponErrorCodeEnum getSellerCouponErrorCodeEnume(String str) {
            if (x.c(str)) {
                return null;
            }
            for (SellerCouponErrorCodeEnum sellerCouponErrorCodeEnum : values()) {
                if (str.equalsIgnoreCase(sellerCouponErrorCodeEnum.code)) {
                    return sellerCouponErrorCodeEnum;
                }
            }
            return null;
        }

        public String getCode() {
            return this.code;
        }

        public String getCopyKey() {
            return this.copyKey;
        }

        public String getDesc() {
            return this.desc;
        }
    }

    public interface a {
        void E();

        void a();

        void handleResult(BusinessResult businessResult);
    }

    public MarketingReceiveCouponPresenter(@NonNull a aVar) {
        super((b) null);
        this.a = aVar;
    }

    public final void a(@NonNull String str, @Nullable HashMap map, @NonNull String str2, int i) {
        this.a.a();
        String strValueOf = String.valueOf(i);
        rc0.h hVar = new rc0.h(qc0.a.j);
        hVar.putRequest("sellerAdminId", str);
        hVar.putRequest("promotionId", str2);
        hVar.putRequest("sellerCouponActivityType", strValueOf);
        f fVar = new f(6202);
        fVar.l(((h) this).taskManager).k(hVar).g(this);
        if (map.size() > 0) {
            Pack pack = new Pack();
            for (Map.Entry entry : map.entrySet()) {
                pack.put((String) entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        a aVar = this.a;
        aVar.E();
        aVar.handleResult(businessResult);
    }
}
