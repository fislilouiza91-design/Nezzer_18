package com.aliexpress.app.util;

import com.ahe.android.hybridengine.monitor.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @NotNull
    public static final a a = new a();

    @SourceDebugExtension({"SMAP\nAHEGetIdentifierUtReportUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEGetIdentifierUtReportUtil.kt\ncom/aliexpress/app/util/AHEGetIdentifierUtReportUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n774#2:152\n865#2,2:153\n774#2:155\n865#2,2:156\n*S KotlinDebug\n*F\n+ 1 AHEGetIdentifierUtReportUtil.kt\ncom/aliexpress/app/util/AHEGetIdentifierUtReportUtil$Companion\n*L\n36#1:152\n36#1:153,2\n47#1:155\n47#1:156,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a() {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1161846331")) {
                iSurgeon.surgeon$dispatch("-1161846331", new Object[0]);
                return;
            }
            try {
                j jVarA = j.a();
                Set setKeySet = jVarA.b().keySet();
                ArrayList arrayList = new ArrayList();
                Iterator it = setKeySet.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    aVar = b.a;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = it.next();
                    String str = (String) next;
                    i.c(str);
                    if (!aVar.c(str)) {
                        arrayList.add(next);
                    }
                }
                String strN = y.N(arrayList, "|", (String) null, (String) null, (l) null, 62);
                if (strN.length() > 0) {
                    HashMap map = new HashMap();
                    map.put("resType", "image");
                    map.put("resValue", strN);
                    ke.i.F("AEAheGetIdentifier", "res_value", map);
                }
                Set setKeySet2 = jVarA.c().keySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : setKeySet2) {
                    String str2 = (String) obj;
                    i.c(str2);
                    if (!aVar.d(str2)) {
                        arrayList2.add(obj);
                    }
                }
                String strN2 = y.N(arrayList2, "|", (String) null, (String) null, (l) null, 62);
                if (strN2.length() > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("resType", "string");
                    map2.put("resValue", strN2);
                    ke.i.F("AEAheGetIdentifier", "res_value", map2);
                }
            } catch (Throwable unused) {
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "606821804")) {
                iSurgeon.surgeon$dispatch("606821804", new Object[]{this});
                return;
            }
            try {
                if (StartupAB.G().o0()) {
                    ((com.alibaba.arch.e) hh0.a.d.a()).a.execute(new com.aliexpress.app.util.a(0));
                }
            } catch (Throwable unused) {
            }
        }

        public final boolean c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "955061691")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("955061691", new Object[]{this, str})).booleanValue();
            }
            if (t.t(str, "yw_1222", false) || t.t(str, "hwid", false) || t.t(str, "national_", false) || t.t(str, "tiktok_", false) || t.t(str, "dinamicx_", false) || t.t(str, "dark_dinamicx_", false) || t.t(str, "w_card_", false) || t.t(str, "dx_", false) || t.t(str, "ahe_", false) || t.t(str, "kr_star_", false) || o.A(new String[]{"hn", "ga", "dz", "dm", "fr", "sd", "ss", "ph", "rw", "sr", "se", "eh", "gw", "jp", "sct", "gb", "gu", "sg", "pk", "ru", "gt", "do", "kw", "il", "ks", "dk", "gp", "pn", "py", "sb", "sc", "st", "gf", "gq", "dj", "ke", "asc", "kr", "im", "kp", "hk", "io", "kg", "gd", "sv", "pm", "sa", "re", "rs", "pl", "ge", "gr", "in", "nz", "ma", "mv", "lr", "by", "bn", "au", "ug", "tc", "tt", "ye", "ck", "at", "bo", "ls", "nl", "mw", "mu", "bz", "ci", "bm", "tw", "us", "vi", "tv", "aw", "ch", "no", "mt", "mc", "dodiv", "lt", "mp", "lc", "mg", "cl", "bh", "as", "ad", "tr", "ua", "yu", "unknow", "yt", "td", "ae", "cz", "ar", "bi", "cm", "mf", "lb", "mq", "lu", "ms", "md", "co", "ag", "mne", "cx", "vn", "tf", "zm", "tg", "ala", "tp", "cy", "af", "cn", "aq", "bj", "la", "om", "lv", "ni", "mr", "maf", "mh", "cc", "bg", "wf", "uy", "tj", "vu", "za", "gba", "zw", "srb", "tk", "vc", "cu", "bf", "nr", "ne", "ng", "np", "mk", "bd", "bs", "cw", "uz", "va", "eaz", "th", "ws", "cv", "br", "ai", "ca", "be", "ly", "nf", "nu", "mn", "jey", "my", "am", "cr", "sgs", "ba", "az", "tz", "ve", "tm", "bw", "al", "tls", "nc", "mx", "lk", "mo", "li", "mm", "mz", "na", "an", "cf", "bb", "to", "uk", "vg", "zr", "tn", "cg", "bt", "ao", "ml", "it", "jo", "gh", "sz", "pa", "sm", "ggy", "blm", "sl", "pw", "gi", "fm", "de", "kh", "ec", "fo", "et", "sy", "sn", "so", "pt", "sx", "jm", "ki", "hr", "km", "ir", "kz", "ie", "gn", "fj", "gy", "sk", "ro", "pg", "pf", "eg", "fk", "id", "is", "iq", "hu", "kn", "ky", "fi", "er", "gm", "ee", "ps", "sh", "pe", "qa", "si", "pr", "gl", "es", "ht"}).contains(str)) {
                return true;
            }
            return o.A(new String[]{"bg_fffce3_with_corners_weex", "feed_back_impress_tag_bg", "alipay_msp_indicatior_loading", "template_clean_icon", "bg_label_view_left_dx", "bg_label_view_right_dx", "bg_shadow_card", "btn_remand_add_v2", "btn_remand_on_v2", "collection_detail_list_comment", "image_1", "image_2", "image_3", "image_4", "image_5", "image_6", "image_7", "detail_icon_add", "dx_coupon_code_secret", "dx_feed_coupon_getit", "dx_feed_coupon_new_left", "dx_feed_coupon_new_middle", "dx_feed_coupon_new_right", "dx_ic_back", "dx_ic_more", "dx_ic_play_b", "dx_ic_share", "dx_ic_shopping_cart", "dx_ic_store_coupon", "dx_label_left_blue", "dx_label_right_blue", "gujia_bigcard", "gujia_smallcard", "ic_Arrow", "ic_detail_question_v2_md", "ic_dx_comment", "ic_dx_like_black", "ic_dx_like_gray", "ic_dx_like_red", "ic_dx_more", "ic_dx_right_arrow", "ic_dx_translate", "ic_get_coupon_right", "ic_live_like_1", "ic_live_store", "ic_more_md", "ic_pop_close", "icMessage_dark_new", "icMessage_new", "like_btn_bg", "offline_product_detail_warn_imgimage", "orderbenefit_bg_coupon", "orderbenefit_bg_coupon_countdown", "orderbenefit_bg_coupon_countdown_rtl", "orderbenefit_bg_coupon_rtl", "orderbenefit_close", "payment_system_mastercard", "payment_system_undefined", "payment_system_visa", "detail_icon_help", "ru_detail_icon_help", "ru_ic_arrow", "ugc_feed_ic_card_collage", "ugc_feed_ic_card_video", "ugc_feed_ic_cb_video", "ugc_feed_ic_cd_coupon", "ugc_feed_ic_tag_store", "ugc_feed_ic_tag_user", "ugc_feed_ic_view_count", "ugc_icDelete", "ugc_video_ic_comment", "ugc_video_ic_like", "ugc_view_count_gray", "wxt_icon_back_white", "ic_shipping_method_checked", "ic_shipping_method_uncheck", "detail_collect_card_ic_checked", "detail_collect_card_ic_check", "new_ic_checkbox_disabled", "img_productbg_small", "new_ic_us_checkbox_unchecked", "new_ic_us_checkbox_checked", "img_productbg", "glmsg_icon_item_placeholder", "new_ic_checkbox_unchecked", "new_ic_checkbox_checked", "glmsg_icon_textlink_placeholder", "ru_ic_more", "new_ic_checkbox_checked_unable", "po_compilance_cb_checked", "po_compilance_cb_uncheck", "new_ic_us_checkbox_disable", "im_icon_voucher_placeholder", "store_placeholder_40", "avatar_placehold", "UGC_feed_cell_bg", "address_round_corner"}).contains(str);
        }

        public final boolean d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1858807384")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1858807384", new Object[]{this, str})).booleanValue();
            }
            if (t.t(str, "google_api_key", false) || t.t(str, "firebase_database_url", false) || t.t(str, "gcm_defaultSenderId", false) || t.t(str, "project_id", false) || t.t(str, "google_storage_bucket", false) || t.t(str, "ga_trackingId", false) || t.t(str, "hwid", false) || t.t(str, "push_cat_", false) || t.t(str, "com_twitter_sdk", false) || t.t(str, "feature_title", false) || t.t(str, "utanalytics_", false) || t.t(str, "UTANALYTICS_", false) || t.t(str, "hms_", false) || t.t(str, "icon_ic", false) || t.t(str, "zdoc_capture_", false) || t.t(str, "main_message_", false) || t.t(str, "zdoc_tips_", false) || t.t(str, "zdoc_msg_no_card_", false) || t.t(str, "zdoc_msg_wrong_card_", false) || t.t(str, "detail_top_", false) || t.t(str, "msp_", false) || t.t(str, "uik_icon_", false) || t.t(str, "AE_UGC_Feed_TypeTag", false) || t.t(str, "accessibility_", false) || t.t(str, "AE_UGC_Feed_", false) || t.t(str, "dx_", false) || t.t(str, "ahe_", false) || t.t(str, "QandA", false) || t.t(str, "customers", false) || t.t(str, "tiktok_", false)) {
                return true;
            }
            return o.A(new String[]{"facebook_app_id", "facebook_app_id_login", "facebook_client_token", "google_app_id", "google_plus_client_id", "google_client_id", "default_web_client_id", "google_crash_reporting_api_key", "publish_type", "globalhouyi_adapter_version", "crash_tip", "package_type", "ttid", "base_version", "build_id", "poplayer_adapter_version", "icCameraFlip", "icCameraSurface", "icCameraLine", "icWallet", "icSearch", "icImgSearchAB", "icImgSearch", "AE_UGC_Feed_1111_officialrecommend", "AE_UGC_Feed_1111_viewall", "AE_UGC_Btn_GetCoupon", "AE_UGC_Feed_apptype25_repost", "AE_UGC_Feed_Follow", "AE_UGC_Feed_inspiration_buyershow", "AE_UGC_Feed_Recommend", "AE_UGC_Feed_VisitProfile", "AE_UGC_Feed_VisitStore", "AE_UGC_MyStore_Arrivals", "AE_UGC_MyStore_Promtion", "AE_UGC_MyStore_Promotion_Desc", "AE_UGC_StoreClub_BANNERPLAYACTION", "AE_UGC_StoreClub_BUBBLECHALLENGE", "AE_UGC_StoreClub_FLIPNWIN", "AE_UGC_StoreClub_FOLLOWRewards", "AE_UGC_StoreClub_FOLLOWSTORE", "AE_UGC_StoreClub_PlayGameWin", "AEUGC_SNFans_Day", "AEUGC_SNFans_Days", "AEShopNewsnatitle", "AEUGC_SNFans_Discount_Summary", "AEUGC_SNFans_EndIn", "change_ship_to", "detail_bundle_savedupto_price", "detail_bundle_title", "detail_item_latest_feedback", "detail_item_latest_feedback_fr", "detail_item_question_and_answer", "dx_checkout_coupon_available", "dx_checkout_seller_coupon", "dx_estimated_delivery", "dx_hide", "dx_more", "dx_shopcart_empty", "live_staut_living", "live_staut_playback", "live_staut_trailer", "looking_for", "mailingAddressCopy1", "number_items", "payment_agreement_declare_ru", "productDetailCopy26", "qa_asknow", "qa_edit_ask_hint", "select_pickup_point_view_all_on_map", "shopcart_buy_all", "shop_cart_bar_title", "shopcart_store_saved_label", "shopcart_store_get_coupon_label", "time_d", "tv_shipping_dx_delivery", "tv_shipping_dx_ship_to", "tv_view_all", "UGC_Collection_Code", "UGC_Collection_Collect", "UGC_Collection_Collected", "UGC_Collection_Created_By", "UGC_Library_Items", "ugc_button_show_original", "ugc_button_translate", "ugc_detail_comments", "ugc_comment_empty_tips", "ugc_product_list_invalid_label", "ugc_title_post_detail_web_view", "fd_warmup_reminder_set_text", "fd_warmup_remind_me_text", "UGC_Collection_Getcode", "payment_order_info", "title_order_confirmation", "Top_feed", "Underreview_feed", "mytrace_title", "AEModuleShopNewsFloorTag", "ae_feedback_transfer_reminder", "app_signin_register", "fcm_fallback_notification_channel_label", "po_shipping_address_add_address", "po_shipping_method_title", "Feedback.review.title", "pdp_find_similar_text", "common_title_more", "string_lot", "share", "ugc_detail_likes", "title_edit_profile_avatar", "ok", "rcmd_looking_for_similar_product", "UGC_Collection_ViewMore", "live_phone_code_copy_success"}).contains(str);
        }
    }
}
