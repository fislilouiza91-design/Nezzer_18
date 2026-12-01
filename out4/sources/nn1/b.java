package nn1;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.braintreepayments.api.c3;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.message.ahe.BizType;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.o;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAHEMessageDataCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEMessageDataCompat.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/utils/AHEMessageDataCompat\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,251:1\n43#1,66:252\n109#1,109:319\n1#2:318\n1#2:428\n37#3,2:429\n*S KotlinDebug\n*F\n+ 1 AHEMessageDataCompat.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/utils/AHEMessageDataCompat\n*L\n32#1:252,66\n32#1:319,109\n32#1:318\n243#1:429,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static final void a(JSONObject jSONObject, String str, String str2) {
        b bVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221861685")) {
            iSurgeon.surgeon$dispatch("221861685", new Object[]{bVar, jSONObject, str, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1891828289")) {
            iSurgeon2.surgeon$dispatch("-1891828289", new Object[]{bVar, jSONObject, str, str2, str});
            return;
        }
        Object object = jSONObject.get(str);
        if (object instanceof String) {
            try {
                object = JSON.parseObject((String) object);
            } catch (Exception e) {
                e.printStackTrace();
                object = null;
            }
        } else if (!(object instanceof JSONObject)) {
            object = null;
        }
        if (object == null) {
            return;
        }
        if (str2.length() != 0) {
            JSONObject jSONObject2 = (JSONObject) object;
            if (jSONObject2.containsKey(str2)) {
                if (jSONObject2.containsKey(str2)) {
                    jSONObject.put(str, jSONObject2.getString(str2));
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject3 = (JSONObject) object;
        if (jSONObject3.isEmpty()) {
            return;
        }
        Set setKeySet = jSONObject3.keySet();
        i.e(setKeySet, "leftLabel.keys");
        String str3 = (String) o.n(setKeySet.toArray(new String[0]));
        if (str3 != null) {
            jSONObject.put(str, jSONObject3.getString(str3));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0382  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    @JvmStatic
    @Nullable
    public static final JSONObject b(@NotNull MessageVO<?> messageVO, @NotNull Context context, @NotNull String str, @NotNull BizType bizType) {
        String code;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451872238")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1451872238", new Object[]{messageVO, context, str, bizType});
        }
        i.f(context, "context");
        i.f(str, "cardType");
        i.f(bizType, "bizType");
        JSONObject object = JSON.parseObject(messageVO.templateData);
        JSONObject object2 = JSON.parseObject(messageVO.templateInfo);
        int i = Integer.parseInt(str);
        if (object == null || object.isEmpty()) {
            return object;
        }
        try {
            code = ConfigManager.getInstance().getMultiLanguageProvider().getCurrentLanguage().getCode();
        } catch (Exception unused) {
            MessageLog.e("AHEMessageDataCompat", "languageCode provider is not working");
            code = "en";
        }
        String str2 = code;
        JSONObject jSONObject2 = new JSONObject();
        if (object2 == null || object2.isEmpty()) {
            jSONObject = object;
        } else {
            try {
                for (String str3 : object2.keySet()) {
                    if (object.containsKey(str3)) {
                        String string = object2.getString(str3);
                        if (!TextUtils.isEmpty(string)) {
                            i.e(string, "valueRaw");
                            if (t.t(string, "${", false) && t.l(string, "}", false)) {
                                string = string.substring(2, string.length() - 1);
                                i.e(string, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                        }
                        jSONObject2.put(str3, object.get(string));
                    }
                }
                jSONObject = jSONObject2;
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject = object;
            }
        }
        if (jSONObject.containsKey("iconUrl")) {
            String string2 = jSONObject.getString("iconUrl");
            if (c3.d(string2)) {
                jSONObject.remove("iconUrl");
            } else {
                i.e(string2, "iconUrl");
                if (!t.t(string2, "http", false)) {
                    jSONObject.remove("iconUrl");
                }
            }
        }
        Object obj = messageVO.tag;
        if (obj instanceof MessageDO) {
            i.d(obj, "null cannot be cast to non-null type com.taobao.message.common.inter.service.model.pdo.MessageDO<*>");
            MessageDO messageDO = (MessageDO) obj;
            Map<String, Object> map = messageDO.bodyExt;
            if (map != null && map.containsKey("fromAppKey")) {
                jSONObject.put("fromAppKey", String.valueOf(messageDO.bodyExt.get("fromAppKey")));
            }
            jSONObject.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageDO.messageCode.getId());
            jSONObject.put("tempId", Integer.valueOf(messageDO.messageDataType));
            jSONObject.put("receiverId", messageDO.receiverId);
            jSONObject.put(RemoteMessageConst.SEND_TIME, "" + messageDO.sendTime);
            jSONObject.put("readStatus", "" + messageDO.readStatus);
            jSONObject.put("senderId", messageVO.senderId);
            jSONObject.put("cardType", messageVO.type);
            jSONObject.put("currentTime", "" + System.currentTimeMillis());
            Map<String, Object> map2 = messageDO.bodyExt;
            if (map2 != null && !map2.isEmpty()) {
                try {
                    jSONObject.put("bodyExt", JSON.parseObject(JSON.toJSONString(messageDO.bodyExt)));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            Map<String, String> map3 = messageDO.localData;
            if (map3 != null && !map3.isEmpty()) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putAll(map3);
                    jSONObject.put("__localData__", jSONObject3);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        switch (i) {
            case CardType.SINGLE_GOOD /* 10003 */:
                return jSONObject;
            case 10004:
                if (jSONObject.containsKey("orderId")) {
                    jSONObject.put("orderIdOrigin", jSONObject.getString("orderId"));
                    jSONObject.put("orderId", context.getString(2131888089) + jSONObject.getString("orderId"));
                }
                if (jSONObject.containsKey("iconUrl")) {
                    String string3 = jSONObject.getString("iconUrl");
                    if (c3.d(string3)) {
                        jSONObject.remove("iconUrl");
                    } else {
                        i.e(string3, "iconUrl");
                        if (!t.t(string3, "http", false)) {
                            jSONObject.remove("iconUrl");
                        }
                    }
                }
                return jSONObject;
            case 10010:
                jSONObject.put("totalStr", context.getString(2131888092));
                jSONObject.put("nameStr", context.getString(2131888083));
                jSONObject.put("phoneNumberStr", context.getString(2131888088));
                jSONObject.put("buttonStr", context.getString(2131888087));
                jSONObject.put("addressStr", context.getString(2131888082));
                jSONObject.put("content", context.getString(2131888091));
                if (object.containsKey("orderCount")) {
                    jSONObject.put("itemStr", context.getString(2131888041, object.getString("orderCount")));
                }
                return jSONObject;
            case CardType.MULTI_GOODS /* 21001 */:
            case CardType.NEW_MULTI_GOODS /* 30007 */:
                i.e(str2, "languageCode");
                a(jSONObject, "title", str2);
                if (object.containsKey("productListJsonStr")) {
                    JSONArray array = JSON.parseArray(object.getString("productListJsonStr"));
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = array.iterator();
                    i.e(it, "array.iterator()");
                    while (it.hasNext()) {
                        Object next = it.next();
                        i.d(next, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        JSONObject jSONObject4 = (JSONObject) next;
                        if (jSONObject4.containsKey("prodUrlForAPP")) {
                            String string4 = jSONObject4.getString("prodUrlForAPP");
                            i.e(string4, "obj.getString(\"prodUrlForAPP\")");
                            if (t.t(string4, "http", false)) {
                                jSONObject4.put("prodUrlForAPP", jSONObject4.getString("prodUrlForAPP"));
                            } else {
                                jSONObject4.put("prodUrlForAPP", "https://" + jSONObject4.getString("prodUrlForAPP"));
                            }
                        }
                        jSONArray.add(jSONObject4);
                    }
                    jSONObject.put("list", jSONArray);
                }
                return jSONObject;
            case CardType.URGE_PAY /* 21002 */:
                i.e(str2, "languageCode");
                a(jSONObject, "title", str2);
                a(jSONObject, "buttonLeftLabel", str2);
                a(jSONObject, "buttonRightLabel", str2);
                a(jSONObject, "itemStr", str2);
                a(jSONObject, "priceLabel", str2);
                return jSONObject;
            case CardType.LOTTERY_WINNNING /* 200005 */:
                i.e(str2, "languageCode");
                a(jSONObject, "title", str2);
                a(jSONObject, "minOrderDesc", str2);
                return jSONObject;
            case CardType.LOTTERY_NOT_WINNNING /* 200006 */:
                i.e(str2, "languageCode");
                a(jSONObject, "title", str2);
                a(jSONObject, "urlTxt", str2);
                return jSONObject;
            case CardType.TWO_TITLES_MULTI_GOODS /* 200010 */:
                try {
                    JSONArray jSONArray2 = object.getJSONArray("productListJsonStr");
                    object.remove("productListJsonStr");
                    if (jSONArray2 != null && !jSONArray2.isEmpty()) {
                        JSONArray jSONArray3 = new JSONArray();
                        JSONArray jSONArray4 = new JSONArray();
                        jSONArray3.add(jSONArray2.getJSONObject(0));
                        for (int i2 = 1; i2 < jSONArray2.size(); i2++) {
                            jSONArray4.add(jSONArray2.getJSONObject(i2));
                        }
                        jSONObject.put("list1", jSONArray3);
                        jSONObject.put("list2", jSONArray4);
                    }
                    break;
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                return jSONObject;
            default:
                if (bizType == BizType.OFFICIAL_ACCOUNT && !TextUtils.isEmpty(messageVO.officialMessageStrTime)) {
                    jSONObject.put(RemoteMessageConst.SEND_TIME, messageVO.officialMessageStrTime);
                }
                return jSONObject;
        }
    }
}
