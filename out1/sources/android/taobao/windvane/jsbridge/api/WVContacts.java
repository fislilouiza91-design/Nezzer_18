package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.ContactsContract;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import android.view.View;
import c1.n;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVContacts extends WVApiPlugin {
    private static final String KEY_NAME = "name";
    private static final String KEY_PHONE = "phone";
    private static final String[] PHONES_PROJECTION = {"display_name", "data1"};
    private static final String TAG = "WVContacts";
    private WVCallBackContext mCallback = null;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f498a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f498a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f498a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f500b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                WVContacts.this.choose(bVar.f499a, bVar.f500b);
            }
        }

        public b(String str, WVCallBackContext wVCallBackContext) {
            this.f499a = str;
            this.f500b = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a1.b.b().a(new a());
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f503a;

        public c(WVCallBackContext wVCallBackContext) {
            this.f503a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f503a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f505b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                d dVar = d.this;
                WVContacts.this.find(dVar.f504a, dVar.f505b);
            }
        }

        public d(String str, WVCallBackContext wVCallBackContext) {
            this.f504a = str;
            this.f505b = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a1.b.b().a(new a());
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f508a;

        public e(WVCallBackContext wVCallBackContext) {
            this.f508a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f508a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f509a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.this;
                WVContacts.this.authStatus(fVar.f509a);
            }
        }

        public f(WVCallBackContext wVCallBackContext) {
            this.f509a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a1.b.b().a(new a());
        }
    }

    public class g extends AsyncTask<Void, Integer, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f512a;

        public g(WVCallBackContext wVCallBackContext) {
            this.f512a = wVCallBackContext;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            Cursor cursorQuery;
            WVResult wVResult = new WVResult();
            try {
                cursorQuery = ((WVApiPlugin) WVContacts.this).mContext.getContentResolver().query(Uri.parse("content://com.android.contacts/contacts"), new String[]{"_id"}, null, null, null);
            } catch (Exception unused) {
                cursorQuery = null;
            }
            if (cursorQuery == null) {
                wVResult.addData("isAuthed", SplashScreen.track.spmD);
            } else {
                wVResult.addData("isAuthed", "1");
            }
            this.f512a.success(wVResult);
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f515b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authStatus(WVCallBackContext wVCallBackContext) {
        new g(wVCallBackContext).execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void choose(String str, WVCallBackContext wVCallBackContext) {
        this.mCallback = wVCallBackContext;
        Intent intent = new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
        try {
            if (getContext() instanceof Application) {
                for (View view = this.mWebView.getView(); view != null && view.getParent() != null; view = (View) view.getParent()) {
                    Context context = ((View) view.getParent()).getContext();
                    if (context instanceof Activity) {
                        this.mContext = context;
                        break;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (getContext() instanceof Activity) {
            try {
                ((Activity) getContext()).startActivityForResult(intent, 4003);
            } catch (Exception e11) {
                e11.getMessage();
                n.g();
                wVCallBackContext.error();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void find(String str, WVCallBackContext wVCallBackContext) throws Throwable {
        String strOptString;
        String strOptString2;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("filter");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("name");
                try {
                    strOptString2 = jSONObjectOptJSONObject.optString(KEY_PHONE);
                } catch (JSONException unused) {
                    n.g();
                    strOptString2 = null;
                }
            } else {
                strOptString2 = null;
                strOptString = null;
            }
        } catch (JSONException unused2) {
            strOptString = null;
        }
        List<h> phoneContacts = getPhoneContacts(null, strOptString, strOptString2);
        if (phoneContacts == null) {
            n.h();
            wVCallBackContext.error(new WVResult());
            return;
        }
        WVResult wVResult = new WVResult();
        JSONArray jSONArray = new JSONArray();
        try {
            for (h hVar : phoneContacts) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", hVar.f514a);
                jSONObject.put(KEY_PHONE, hVar.f515b);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e10) {
            e10.getMessage();
            n.g();
        }
        wVResult.addData("contacts", jSONArray);
        wVCallBackContext.success(wVResult);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[Catch: Exception -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a6, blocks: (B:28:0x00a2, B:53:0x00f6), top: B:66:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[Catch: all -> 0x00cc, Exception -> 0x00d1, TryCatch #8 {Exception -> 0x00d1, all -> 0x00cc, blocks: (B:32:0x00ac, B:33:0x00af, B:35:0x00b5, B:37:0x00c5, B:44:0x00d7), top: B:71:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    private List<h> getPhoneContacts(String str, String str2, String str3) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        String str4;
        String[] strArr;
        String str5;
        String[] strArr2;
        String str6;
        String[] strArr3;
        Cursor cursorQuery;
        String string;
        String string2;
        if (n.e()) {
            n.a();
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                        str5 = "display_name like ? AND data1 like ?";
                        strArr2 = new String[]{"%" + str2 + "%", "%" + str3 + "%"};
                    } else if (TextUtils.isEmpty(str2)) {
                        str4 = "data1 like ?";
                        strArr = new String[]{"%" + str3 + "%"};
                    } else {
                        str5 = "display_name like ?";
                        strArr2 = new String[]{"%" + str2 + "%"};
                    }
                    str6 = str5;
                    strArr3 = strArr2;
                    cursorQuery = this.mContext.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, PHONES_PROJECTION, str6, strArr3, null);
                    if (cursorQuery == null) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            return null;
                        }
                        return null;
                    }
                    try {
                        cursorQuery.getCount();
                        while (cursorQuery.moveToNext()) {
                            string = cursorQuery.getString(0);
                            string2 = cursorQuery.getString(1);
                            if (TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
                                h hVar = new h();
                                hVar.f514a = string;
                                hVar.f515b = string2;
                                arrayList.add(hVar);
                            }
                        }
                        try {
                            cursorQuery.close();
                            return arrayList;
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return arrayList;
                        }
                    } catch (Exception e11) {
                        cursor = cursorQuery;
                        exc = e11;
                        try {
                            exc.getMessage();
                            n.g();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th2;
                            }
                            try {
                                cursor2.close();
                                throw th2;
                            } catch (Exception e12) {
                                e12.printStackTrace();
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        cursor2 = cursorQuery;
                        th2 = th4;
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                }
                str4 = "_id= ?";
                strArr = new String[]{str};
                strArr3 = strArr;
                str6 = str4;
                cursorQuery = this.mContext.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, PHONES_PROJECTION, str6, strArr3, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return null;
                    }
                    return null;
                }
                cursorQuery.getCount();
                while (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(0);
                    string2 = cursorQuery.getString(1);
                    if (TextUtils.isEmpty(string)) {
                    }
                    h hVar2 = new h();
                    hVar2.f514a = string;
                    hVar2.f515b = string2;
                    arrayList.add(hVar2);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        } catch (Exception e14) {
            exc = e14;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        boolean zOptBoolean;
        try {
            if ("choose".equals(str)) {
                x0.b.a aVarA = x0.b.a(this.mContext, new String[]{"android.permission.READ_CONTACTS"});
                aVarA.f16844c = new b(str2, wVCallBackContext);
                aVarA.f16845d = new a(wVCallBackContext);
                aVarA.a();
            } else {
                if (!"find".equals(str)) {
                    if (!"authStatus".equals(str)) {
                        return false;
                    }
                    try {
                        zOptBoolean = new JSONObject(str2).optBoolean("autoAskAuth", true);
                    } catch (JSONException unused) {
                        n.g();
                        zOptBoolean = true;
                    }
                    if (zOptBoolean) {
                        x0.b.a aVarA2 = x0.b.a(this.mContext, new String[]{"android.permission.READ_CONTACTS"});
                        aVarA2.f16844c = new f(wVCallBackContext);
                        aVarA2.f16845d = new e(wVCallBackContext);
                        aVarA2.a();
                    } else {
                        authStatus(wVCallBackContext);
                    }
                    z0.d.c().d(3014);
                    return true;
                }
                x0.b.a aVarA3 = x0.b.a(this.mContext, new String[]{"android.permission.READ_CONTACTS"});
                aVarA3.f16844c = new d(str2, wVCallBackContext);
                aVarA3.f16845d = new c(wVCallBackContext);
                aVarA3.a();
            }
        } catch (Exception unused2) {
        }
        z0.d.c().d(3014);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onActivityResult(int i10, int i11, Intent intent) throws Throwable {
        Uri data;
        if (i10 != 4003 || this.mCallback == null) {
            return;
        }
        if (i11 == -1) {
            if (intent == null || (data = intent.getData()) == null) {
                n.h();
                return;
            }
            String lastPathSegment = data.getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment)) {
                List<h> phoneContacts = getPhoneContacts(lastPathSegment, null, null);
                if (phoneContacts == null || phoneContacts.isEmpty()) {
                    n.h();
                    this.mCallback.error(new WVResult());
                    return;
                }
                h hVar = phoneContacts.get(0);
                if (!TextUtils.isEmpty(hVar.f515b)) {
                    WVResult wVResult = new WVResult();
                    wVResult.addData("name", hVar.f514a);
                    wVResult.addData(KEY_PHONE, hVar.f515b);
                    this.mCallback.success(wVResult);
                    return;
                }
            }
        }
        if (n.e()) {
            n.a();
        }
        this.mCallback.error(new WVResult());
    }
}
