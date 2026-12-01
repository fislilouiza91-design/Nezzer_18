package mn1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static Map<String, MsgCardTemplateData> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393478505")) {
            return (Map) iSurgeon.surgeon$dispatch("-393478505", new Object[0]);
        }
        HashMap map = new HashMap();
        map.put(MsgCardTemplateData.AHE_STORE_INFO_FOLLOW_STORE, new MsgCardTemplateData(MsgCardTemplateData.AHE_STORE_INFO_FOLLOW_STORE, 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_store_operation_follow/0.1.0/ahe.im_ahe_store_operation_follow.100.zip"));
        map.put(MsgCardTemplateData.AHE_STORE_INFO_NEW_ARRIVE_PRODUCTS, new MsgCardTemplateData(MsgCardTemplateData.AHE_STORE_INFO_NEW_ARRIVE_PRODUCTS, 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_store_marketing_info_new_arrive/0.1.0/ahe.im_ahe_store_marketing_info_new_arrive.100.zip"));
        map.put("im_ahe_10003", new MsgCardTemplateData("im_ahe_product_card", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_product_card/0.1.1/ahe.im_ahe_product_card.101.zip"));
        map.put("im_ahe_10004", new MsgCardTemplateData("im_ahe_order_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_order_card/0.1.0/ahe.im_ahe_order_card.100.zip"));
        map.put("im_ahe_10010", new MsgCardTemplateData("im_ahe_order_confirm_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_order_confirm_card/0.1.0/ahe.im_ahe_order_confirm_card.100.zip"));
        map.put("im_ahe_21002", new MsgCardTemplateData("im_ahe_urgepay_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_urgepay_card/0.1.0/ahe.im_ahe_urgepay_card.100.zip"));
        map.put("im_ahe_21003", new MsgCardTemplateData("im_ahe_crm_msg_3_in_1", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_crm_msg_3_in_1/0.1.0/ahe.im_ahe_crm_msg_3_in_1.100.zip"));
        map.put("im_ahe_21005", new MsgCardTemplateData("im_ahe_crm_ai_msg_3_in_1", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_crm_ai_msg_3_in_1/0.1.0/ahe.im_ahe_crm_ai_msg_3_in_1.100.zip"));
        map.put("im_ahe_30001", new MsgCardTemplateData("im_ahe_sample_and_buttons", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_sample_and_buttons/0.1.1/ahe.im_ahe_sample_and_buttons.101.zip"));
        map.put("im_ahe_30002", new MsgCardTemplateData("im_ahe_sample_card_buttons", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_sample_card_buttons/0.1.0/ahe.im_ahe_sample_card_buttons.100.zip"));
        map.put("im_ahe_30004", new MsgCardTemplateData("im_ahe_sample_cars_buttons", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_sample_cars_buttons/0.1.1/ahe.im_ahe_sample_cars_buttons.101.zip"));
        map.put("im_ahe_30011", new MsgCardTemplateData("im_ahe_evaluate_card", 102L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_evaluate_card/0.1.2/ahe.im_ahe_evaluate_card.102.zip"));
        map.put("im_ahe_30016", new MsgCardTemplateData("im_ahe_platform_intervene_start", Constants.TIMEOUT_PING, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_platform_intervene_start/1.0.0/ahe.im_ahe_platform_intervene_start.10000.zip"));
        map.put("im_ahe_30017", new MsgCardTemplateData("im_ahe_platform_intervene_end", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_platform_intervene_end/0.1.0/ahe.im_ahe_platform_intervene_end.100.zip"));
        map.put("im_ahe_30018", new MsgCardTemplateData("im_ahe_platform_card_5_in_1", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_platform_card_5_in_1/0.1.1/ahe.im_ahe_platform_card_5_in_1.101.zip"));
        map.put("im_ahe_30019", new MsgCardTemplateData("im_ahe_platform_intervene_select", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_platform_intervene_select/0.1.0/ahe.im_ahe_platform_intervene_select.100.zip"));
        map.put("im_ahe_30021", new MsgCardTemplateData("im_ahe_ai_size_chart_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_ai_size_chart_card/0.1.0/ahe.im_ahe_ai_size_chart_card.100.zip"));
        map.put("im_ahe_30022", new MsgCardTemplateData("im_ahe_follow_gift", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_follow_gift/0.1.0/ahe.im_ahe_follow_gift.100.zip"));
        map.put("im_ahe_30023", new MsgCardTemplateData("im_ahe_add_vehicle", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_add_vehicle/0.1.1/ahe.im_ahe_add_vehicle.101.zip"));
        map.put("im_ahe_30024", new MsgCardTemplateData("im_ahe_vehicle_selected_reply", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_vehicle_selected_reply/0.1.0/ahe.im_ahe_vehicle_selected_reply.100.zip"));
        map.put("im_ahe_30025", new MsgCardTemplateData("im_ahe_strong_reminder", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_strong_reminder/0.1.0/ahe.im_ahe_strong_reminder.100.zip"));
        map.put("im_ahe_30030", new MsgCardTemplateData("im_ahe_platform_n_in_1", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_platform_n_in_1/0.1.1/ahe.im_ahe_platform_n_in_1.101.zip"));
        map.put("im_ahe_200003", new MsgCardTemplateData("im_ahe_voucher_multi_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_voucher_multi_card/0.1.0/ahe.im_ahe_voucher_multi_card.100.zip"));
        map.put("im_ahe_200007", new MsgCardTemplateData("im_ahe_order_multi_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_order_multi_card/0.1.0/ahe.im_ahe_order_multi_card.100.zip"));
        map.put("im_ahe_40000", new MsgCardTemplateData("im_ahe_knowledge_list_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_knowledge_list_card/0.1.0/ahe.im_ahe_knowledge_list_card.100.zip"));
        map.put("im_ahe_40001", new MsgCardTemplateData("im_ahe_recommend_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_recommend_card/0.1.0/ahe.im_ahe_recommend_card.100.zip"));
        map.put("im_ahe_40002", new MsgCardTemplateData("im_ahe_rich_text_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_rich_text_card/0.1.0/ahe.im_ahe_rich_text_card.100.zip"));
        map.put("im_ahe_40003", new MsgCardTemplateData("im_ahe_pdf_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_pdf_card/0.1.0/ahe.im_ahe_pdf_card.100.zip"));
        map.put("im_ahe_40004", new MsgCardTemplateData("im_ahe_trigger_detail_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_trigger_detail_card/0.1.0/ahe.im_ahe_trigger_detail_card.100.zip"));
        map.put("im_ahe_40005", new MsgCardTemplateData("im_ahe_solution_for_xiaomi", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_solution_for_xiaomi/0.1.0/ahe.im_ahe_solution_for_xiaomi.100.zip"));
        map.put("im_ahe_40006", new MsgCardTemplateData("im_ahe_prediction_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_prediction_card/0.1.0/ahe.im_ahe_prediction_card.100.zip"));
        map.put("im_ahe_40007", new MsgCardTemplateData("im_ahe_radio_selector_card", 101L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_radio_selector_card/0.1.1/ahe.im_ahe_radio_selector_card.101.zip"));
        map.put("im_ahe_40009", new MsgCardTemplateData("im_ahe_evaluate_xm_card", 102L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_evaluate_xm_card/0.1.2/ahe.im_ahe_evaluate_xm_card.102.zip"));
        map.put("im_ahe_40010", new MsgCardTemplateData("im_ahe_agent_enter_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_agent_enter_card/0.1.0/ahe.im_ahe_agent_enter_card.100.zip"));
        map.put("im_ahe_40011", new MsgCardTemplateData("im_ahe_multi_order_confirm_for_xiaomi", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_multi_order_confirm_for_xiaomi/0.1.0/ahe.im_ahe_multi_order_confirm_for_xiaomi.100.zip"));
        map.put("im_ahe_40012", new MsgCardTemplateData("im_ahe_repeat_description_card", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-im_ahe_repeat_description_card/0.1.0/ahe.im_ahe_repeat_description_card.100.zip"));
        map.put("imba_ahe_v2_default", new MsgCardTemplateData("imba_ahe_v2_default", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-imba_ahe_v2_default/0.1.0/ahe.imba_ahe_v2_default.100.zip"));
        map.put("imba_ahe_v2_" + "BUYER_MSG_BOX".toLowerCase() + "_default", new MsgCardTemplateData("imba_ahe_v2_buyer_msg_box_default", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-imba_ahe_v2_buyer_msg_box_default/0.1.0/ahe.imba_ahe_v2_buyer_msg_box_default.100.zip"));
        map.put("imba_ahe_v2_1000004", new MsgCardTemplateData("imba_ahe_v2_big_image", 100L, "https://g.alicdn.com/code/npm/@ali/ahe-card-imba_ahe_v2_big_image/0.1.0/ahe.imba_ahe_v2_big_image.100.zip"));
        return map;
    }
}
