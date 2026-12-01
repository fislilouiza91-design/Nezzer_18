package com.aliexpress.module.share.service;

import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShareConstants {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String DEFAULT_SNS = "DEFAULT";
    public static final String NOT_SUPPORTED = "-2";
    public static final String PARAMS_INVALID = "-1";
    public static final String SAHRE_BENEFITS_CONFIG = "ae_android_share_benifitView";
    public static final String SHARE_ACTIVITY_COPY_CLICK = "Share_Activity_Copy_Click";
    public static final String SHARE_ACTIVITY_PLAY_CLICK = "Share_Activity_Play_Click";
    public static final String SHARE_BENEFITS_DX_NAME = "name";
    public static final String SHARE_BENEFITS_DX_URL = "url";
    public static final String SHARE_BENEFITS_DX_USE_DXVIEW = "useDxView";
    public static final String SHARE_BENEFITS_DX_VERSION = "version";
    public static final String SHARE_BIZTYPE = "bizType";
    public static final String SHARE_CONCELED = "-4";
    public static final String SHARE_CONTENT = "content";
    public static final String SHARE_DESC = "desc";
    public static final String SHARE_IMAGE_CONTENT_LIST = "imageContentList";
    public static final String SHARE_IMAGE_LIST = "imageList";
    public static final String SHARE_PLATFORM = "platform";
    public static final String SHARE_SCENE = "scene";
    public static final String SHARE_TITLE = "title";
    public static final String SHARE_URL = "url";
    public static final String SNAPCHAT_CLIENT_ID = "1c3ef334-aa69-4f37-9dcb-bb52a1e23189";
    public static HashMap<String, String> SNS_NAMES = null;
    public static final String START_EXCEPTION = "-3";
    private static boolean isAECodeDialogCanShow;

    static {
        HashMap<String, String> map = new HashMap<>();
        SNS_NAMES = map;
        isAECodeDialogCanShow = true;
        map.put(UnitInfoFactory.PACKAGEID_FACEBOOK, "sns_FaceBook");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_FACEBOOK_UNIFY, "sns_FaceBook");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_TWITTER, "sns_Twitter");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_RU_OK, "sns_OK");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_WHATSAPP, "sns_WhatsApp");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_TELEGAM, "sns_Telegram");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_INSTAGRAM, "sns_Instagram");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_SNAPCHAT, "sns_Snapchat");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_MESSENGER, "sns_Messenger");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_KAKAOTALK, "sns_KakaoTalk");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_GMAIL, "sns_Gmail");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_VIBER, "sns_Viber");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_LINE, "sns_Line");
        SNS_NAMES.put(UnitInfoFactory.COPY_TO_CLICKBOARD, "sns_Copy");
        SNS_NAMES.put(UnitInfoFactory.COPY_AECode, "sns_AECode");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_SMS, "sns_SMS");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_QR_CODE, "sns_QRCode");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_MORE, "sns_More");
        SNS_NAMES.put(UnitInfoFactory.PACKAGEID_IMAGE_SEARCH, "sns_ImageSearch");
        SNS_NAMES.put("DEFAULT", "sns_Other");
    }

    public static boolean getIsAECodeDialogCanShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "39829961") ? ((Boolean) iSurgeon.surgeon$dispatch("39829961", new Object[0])).booleanValue() : isAECodeDialogCanShow;
    }

    public static String getSnsNameByPkgId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493531896")) {
            return (String) iSurgeon.surgeon$dispatch("-493531896", new Object[]{str});
        }
        return SNS_NAMES.containsKey(str) ? SNS_NAMES.get(str) : str;
    }

    public static void setIsAECodeDialogCanShow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822064093")) {
            iSurgeon.surgeon$dispatch("-1822064093", new Object[]{Boolean.valueOf(z12)});
            return;
        }
        boolean z13 = isAECodeDialogCanShow;
        if (z13 == z12) {
            return;
        }
        if (!z12) {
            isAECodeDialogCanShow = !z13;
        } else {
            isAECodeDialogCanShow = !z13;
            ((IShareService) c.getServiceInstance(IShareService.class)).checkAeCode();
        }
    }
}
