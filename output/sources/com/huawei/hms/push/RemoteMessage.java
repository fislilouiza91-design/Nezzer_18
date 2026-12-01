package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f47467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f47468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long[] f47469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap<String, Object> f47470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HashMap<String, Object> f47471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HashMap<String, Object> f47472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HashMap<String, Object> f47473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HashMap<String, Object> f47474j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bundle f47475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Notification f47476b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f47477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, String> f47478b;

        public Builder(String str) {
            Bundle bundle = new Bundle();
            this.f47477a = bundle;
            this.f47478b = new HashMap();
            bundle.putString("to", str);
        }

        public Builder addData(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("add data failed, key is null.");
            }
            this.f47478b.put(str, str2);
            return this;
        }

        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.f47478b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                try {
                    String string = jSONObject.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(RemoteMessageConst.COLLAPSE_KEY, this.f47477a.getString(RemoteMessageConst.COLLAPSE_KEY));
                    jSONObject2.put(RemoteMessageConst.TTL, this.f47477a.getInt(RemoteMessageConst.TTL));
                    jSONObject2.put(RemoteMessageConst.SEND_MODE, this.f47477a.getInt(RemoteMessageConst.SEND_MODE));
                    jSONObject2.put(RemoteMessageConst.RECEIPT_MODE, this.f47477a.getInt(RemoteMessageConst.RECEIPT_MODE));
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.length() != 0) {
                        jSONObject3.put("data", string);
                    }
                    jSONObject3.put(RemoteMessageConst.MSGID, this.f47477a.getString(RemoteMessageConst.MSGID));
                    jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject3);
                    bundle.putByteArray(RemoteMessageConst.MSGBODY, jSONObject2.toString().getBytes(k.f47515a));
                    bundle.putString("to", this.f47477a.getString("to"));
                    bundle.putString("message_type", this.f47477a.getString("message_type"));
                    return new RemoteMessage(bundle);
                } catch (JSONException unused) {
                    HMSLog.w("RemoteMessage", "JSONException: parse message body failed.");
                    throw new PushException(PushException.EXCEPTION_SEND_FAILED);
                }
            } catch (JSONException unused2) {
                HMSLog.w("RemoteMessage", "JSONException: parse data to json failed.");
                throw new PushException(PushException.EXCEPTION_SEND_FAILED);
            }
        }

        public Builder clearData() {
            this.f47478b.clear();
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f47477a.putString(RemoteMessageConst.COLLAPSE_KEY, str);
            return this;
        }

        public Builder setData(Map<String, String> map) {
            this.f47478b.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f47478b.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder setMessageId(String str) {
            this.f47477a.putString(RemoteMessageConst.MSGID, str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.f47477a.putString("message_type", str);
            return this;
        }

        public Builder setReceiptMode(int i12) {
            if (i12 != 1 && i12 != 0) {
                throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
            }
            this.f47477a.putInt(RemoteMessageConst.RECEIPT_MODE, i12);
            return this;
        }

        public Builder setSendMode(int i12) {
            if (i12 != 0 && i12 != 1) {
                throw new IllegalArgumentException("send mode can only be 0 or 1.");
            }
            this.f47477a.putInt(RemoteMessageConst.SEND_MODE, i12);
            return this;
        }

        public Builder setTtl(int i12) {
            if (i12 < 1 || i12 > 1296000) {
                throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
            }
            this.f47477a.putInt(RemoteMessageConst.TTL, i12);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification implements Serializable {
        private final long[] A;
        private final String B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f47479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f47480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f47481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f47482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f47483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f47484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f47485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f47486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f47487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f47488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f47489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f47490l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f47491m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f47492n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f47493o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final String f47494p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f47495q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f47496r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f47497s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int[] f47498t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f47499u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f47500v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f47501w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f47502x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f47503y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final String f47504z;

        public /* synthetic */ Notification(Bundle bundle, a aVar) {
            this(bundle);
        }

        private Integer a(String str) {
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                HMSLog.w("RemoteMessage", "NumberFormatException: get " + str + " failed.");
                return null;
            }
        }

        public Integer getBadgeNumber() {
            return a(this.f47501w);
        }

        public String getBody() {
            return this.f47482d;
        }

        public String[] getBodyLocalizationArgs() {
            String[] strArr = this.f47484f;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getBodyLocalizationKey() {
            return this.f47483e;
        }

        public String getChannelId() {
            return this.f47491m;
        }

        public String getClickAction() {
            return this.f47489k;
        }

        public String getColor() {
            return this.f47488j;
        }

        public String getIcon() {
            return this.f47485g;
        }

        public Uri getImageUrl() {
            String str = this.f47494p;
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }

        public Integer getImportance() {
            return a(this.f47503y);
        }

        public String getIntentUri() {
            return this.f47490l;
        }

        public int[] getLightSettings() {
            int[] iArr = this.f47498t;
            return iArr == null ? new int[0] : (int[]) iArr.clone();
        }

        public Uri getLink() {
            return this.f47492n;
        }

        public int getNotifyId() {
            return this.f47493o;
        }

        public String getSound() {
            return this.f47486h;
        }

        public String getTag() {
            return this.f47487i;
        }

        public String getTicker() {
            return this.f47504z;
        }

        public String getTitle() {
            return this.f47479a;
        }

        public String[] getTitleLocalizationArgs() {
            String[] strArr = this.f47481c;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getTitleLocalizationKey() {
            return this.f47480b;
        }

        public long[] getVibrateConfig() {
            long[] jArr = this.A;
            return jArr == null ? new long[0] : (long[]) jArr.clone();
        }

        public Integer getVisibility() {
            return a(this.B);
        }

        public Long getWhen() {
            if (TextUtils.isEmpty(this.f47499u)) {
                return null;
            }
            try {
                return Long.valueOf(DateUtil.parseUtcToMillisecond(this.f47499u));
            } catch (StringIndexOutOfBoundsException unused) {
                HMSLog.w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
                return null;
            } catch (ParseException unused2) {
                HMSLog.w("RemoteMessage", "ParseException: parse when failed.");
                return null;
            }
        }

        public boolean isAutoCancel() {
            return this.f47502x == 1;
        }

        public boolean isDefaultLight() {
            return this.f47495q == 1;
        }

        public boolean isDefaultSound() {
            return this.f47496r == 1;
        }

        public boolean isDefaultVibrate() {
            return this.f47497s == 1;
        }

        public boolean isLocalOnly() {
            return this.f47500v == 1;
        }

        private Notification(Bundle bundle) {
            this.f47479a = bundle.getString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f47482d = bundle.getString("content");
            this.f47480b = bundle.getString(RemoteMessageConst.Notification.TITLE_LOC_KEY);
            this.f47483e = bundle.getString(RemoteMessageConst.Notification.BODY_LOC_KEY);
            this.f47481c = bundle.getStringArray(RemoteMessageConst.Notification.TITLE_LOC_ARGS);
            this.f47484f = bundle.getStringArray(RemoteMessageConst.Notification.BODY_LOC_ARGS);
            this.f47485g = bundle.getString("icon");
            this.f47488j = bundle.getString("color");
            this.f47486h = bundle.getString(RemoteMessageConst.Notification.SOUND);
            this.f47487i = bundle.getString("tag");
            this.f47491m = bundle.getString(RemoteMessageConst.Notification.CHANNEL_ID);
            this.f47489k = bundle.getString(RemoteMessageConst.Notification.CLICK_ACTION);
            this.f47490l = bundle.getString(RemoteMessageConst.Notification.INTENT_URI);
            this.f47493o = bundle.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            String string = bundle.getString("url");
            this.f47492n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            this.f47494p = bundle.getString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f47495q = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS);
            this.f47496r = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_SOUND);
            this.f47497s = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS);
            this.f47498t = bundle.getIntArray(RemoteMessageConst.Notification.LIGHT_SETTINGS);
            this.f47499u = bundle.getString(RemoteMessageConst.Notification.WHEN);
            this.f47500v = bundle.getInt(RemoteMessageConst.Notification.LOCAL_ONLY);
            this.f47501w = bundle.getString(RemoteMessageConst.Notification.BADGE_SET_NUM, null);
            this.f47502x = bundle.getInt(RemoteMessageConst.Notification.AUTO_CANCEL);
            this.f47503y = bundle.getString("priority", null);
            this.f47504z = bundle.getString(RemoteMessageConst.Notification.TICKER);
            this.A = bundle.getLongArray(RemoteMessageConst.Notification.VIBRATE_TIMINGS);
            this.B = bundle.getString(RemoteMessageConst.Notification.VISIBILITY, null);
        }
    }

    public class a implements Parcelable.Creator<RemoteMessage> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage createFromParcel(Parcel parcel) {
            return new RemoteMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage[] newArray(int i12) {
            return new RemoteMessage[i12];
        }
    }

    static {
        String[] strArr = new String[0];
        f47467c = strArr;
        int[] iArr = new int[0];
        f47468d = iArr;
        long[] jArr = new long[0];
        f47469e = jArr;
        HashMap<String, Object> map = new HashMap<>(8);
        f47470f = map;
        map.put("from", "");
        map.put(RemoteMessageConst.COLLAPSE_KEY, "");
        map.put("sendTime", "");
        map.put(RemoteMessageConst.TTL, Integer.valueOf(RemoteMessageConst.DEFAULT_TTL));
        map.put(RemoteMessageConst.URGENCY, 2);
        map.put(RemoteMessageConst.ORI_URGENCY, 2);
        map.put(RemoteMessageConst.SEND_MODE, 0);
        map.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        f47471g = map2;
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.BODY_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_ICON, "");
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.BODY_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.TICKER, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        map2.put("content", "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        f47472h = map3;
        map3.put("icon", "");
        map3.put("color", "");
        map3.put(RemoteMessageConst.Notification.SOUND, "");
        map3.put(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS, 1);
        map3.put(RemoteMessageConst.Notification.LIGHT_SETTINGS, iArr);
        map3.put(RemoteMessageConst.Notification.DEFAULT_SOUND, 1);
        map3.put(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        map3.put(RemoteMessageConst.Notification.VIBRATE_TIMINGS, jArr);
        HashMap<String, Object> map4 = new HashMap<>(8);
        f47473i = map4;
        map4.put("tag", "");
        map4.put(RemoteMessageConst.Notification.WHEN, "");
        map4.put(RemoteMessageConst.Notification.LOCAL_ONLY, 1);
        map4.put(RemoteMessageConst.Notification.BADGE_SET_NUM, "");
        map4.put("priority", "");
        map4.put(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        map4.put(RemoteMessageConst.Notification.VISIBILITY, "");
        map4.put(RemoteMessageConst.Notification.CHANNEL_ID, "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        f47474j = map5;
        map5.put(RemoteMessageConst.Notification.CLICK_ACTION, "");
        map5.put(RemoteMessageConst.Notification.INTENT_URI, "");
        map5.put("url", "");
        CREATOR = new a();
    }

    public RemoteMessage(Bundle bundle) {
        this.f47475a = a(bundle);
    }

    private Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject jSONObjectB = b(bundle);
        JSONObject jSONObjectA = a(jSONObjectB);
        String string = JsonUtil.getString(jSONObjectA, "data", null);
        bundle2.putString(RemoteMessageConst.ANALYTIC_INFO, JsonUtil.getString(jSONObjectA, RemoteMessageConst.ANALYTIC_INFO, null));
        bundle2.putString(RemoteMessageConst.DEVICE_TOKEN, bundle.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject jSONObjectD = d(jSONObjectA);
        JSONObject jSONObjectB2 = b(jSONObjectD);
        JSONObject jSONObjectC = c(jSONObjectD);
        if (bundle.getInt("inputType") == 1 && c.a(jSONObjectA, jSONObjectD, string)) {
            bundle2.putString("data", com.huawei.hms.push.a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
            return bundle2;
        }
        String string2 = bundle.getString("to");
        String string3 = bundle.getString("message_type");
        String string4 = JsonUtil.getString(jSONObjectA, RemoteMessageConst.MSGID, null);
        bundle2.putString("to", string2);
        bundle2.putString("data", string);
        bundle2.putString(RemoteMessageConst.MSGID, string4);
        bundle2.putString("message_type", string3);
        JsonUtil.transferJsonObjectToBundle(jSONObjectB, bundle2, f47470f);
        bundle2.putBundle("notification", a(jSONObjectB, jSONObjectA, jSONObjectD, jSONObjectB2, jSONObjectC));
        return bundle2;
    }

    private static JSONObject b(Bundle bundle) {
        try {
            return new JSONObject(com.huawei.hms.push.a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
        } catch (JSONException unused) {
            HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    private static JSONObject c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("param");
        }
        return null;
    }

    private static JSONObject d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getAnalyticInfo() {
        return this.f47475a.getString(RemoteMessageConst.ANALYTIC_INFO);
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap map = new HashMap();
        String string = this.f47475a.getString(RemoteMessageConst.ANALYTIC_INFO);
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
            }
        }
        return map;
    }

    public String getCollapseKey() {
        return this.f47475a.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.f47475a.getString("data");
    }

    public Map<String, String> getDataOfMap() {
        HashMap map = new HashMap();
        String string = this.f47475a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    public String getFrom() {
        return this.f47475a.getString("from");
    }

    public String getMessageId() {
        return this.f47475a.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.f47475a.getString("message_type");
    }

    public Notification getNotification() {
        Bundle bundle = this.f47475a.getBundle("notification");
        a aVar = null;
        if (this.f47476b == null && bundle != null) {
            this.f47476b = new Notification(bundle, aVar);
        }
        if (this.f47476b == null) {
            this.f47476b = new Notification(new Bundle(), aVar);
        }
        return this.f47476b;
    }

    public int getOriginalUrgency() {
        int i12 = this.f47475a.getInt(RemoteMessageConst.ORI_URGENCY);
        if (i12 == 1 || i12 == 2) {
            return i12;
        }
        return 0;
    }

    public int getReceiptMode() {
        return this.f47475a.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.f47475a.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
        try {
            String string = this.f47475a.getString("sendTime");
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    public String getTo() {
        return this.f47475a.getString("to");
    }

    public String getToken() {
        return this.f47475a.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.f47475a.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int i12 = this.f47475a.getInt(RemoteMessageConst.URGENCY);
        if (i12 == 1 || i12 == 2) {
            return i12;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeBundle(this.f47475a);
        parcel.writeSerializable(this.f47476b);
    }

    public RemoteMessage(Parcel parcel) {
        this.f47475a = parcel.readBundle();
        this.f47476b = (Notification) parcel.readSerializable();
    }

    private static JSONObject b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
        }
        return null;
    }

    private Bundle a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, f47471g);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, f47472h);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, f47473i);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, f47474j);
        bundle.putInt(RemoteMessageConst.Notification.NOTIFY_ID, JsonUtil.getInt(jSONObject2, RemoteMessageConst.Notification.NOTIFY_ID, 0));
        return bundle;
    }

    private static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
