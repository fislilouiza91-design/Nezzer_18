package com.facebook.result;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.n;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.d0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.facebook.p;
import com.facebook.s;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.d;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yg1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog;", "Landroidx/fragment/app/n;", "<init>", "()V", "a", "b", "RequestState", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class DeviceAuthDialog extends n {
    public View a;
    public TextView b;
    public TextView c;

    @Nullable
    public DeviceAuthMethodHandler d;

    @NotNull
    public final AtomicBoolean e = new AtomicBoolean();

    @Nullable
    public volatile s f;

    @Nullable
    public volatile ScheduledFuture<?> g;

    @Nullable
    public volatile RequestState h;
    public boolean i;
    public boolean j;

    @Nullable
    public LoginClient.Request k;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcelable;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RequestState implements Parcelable {

        @JvmField
        @NotNull
        public static final Parcelable.Creator<RequestState> CREATOR = new a();

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String c;
        public long d;
        public long e;

        public static final class a implements Parcelable.Creator<RequestState> {
            @Override // android.os.Parcelable.Creator
            public final RequestState createFromParcel(Parcel parcel) {
                i.f(parcel, "parcel");
                RequestState requestState = new RequestState();
                requestState.a = parcel.readString();
                requestState.b = parcel.readString();
                requestState.c = parcel.readString();
                requestState.d = parcel.readLong();
                requestState.e = parcel.readLong();
                return requestState;
            }

            @Override // android.os.Parcelable.Creator
            public final RequestState[] newArray(int i) {
                return new RequestState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel parcel, int i) {
            i.f(parcel, "dest");
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeLong(this.d);
            parcel.writeLong(this.e);
        }
    }

    public static final class a {
        public static final b a(JSONObject jSONObject) throws JSONException {
            String strOptString;
            JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString2 = jSONObjectOptJSONObject.optString(AttributionReporter.SYSTEM_PERMISSION);
                    i.e(strOptString2, AttributionReporter.SYSTEM_PERMISSION);
                    if (strOptString2.length() != 0 && !strOptString2.equals("installed") && (strOptString = jSONObjectOptJSONObject.optString(CommonConstant.KEY_STATUS)) != null) {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != -1309235419) {
                            if (iHashCode != 280295099) {
                                if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                    arrayList2.add(strOptString2);
                                }
                            } else if (strOptString.equals("granted")) {
                                arrayList.add(strOptString2);
                            }
                        } else if (strOptString.equals("expired")) {
                            arrayList3.add(strOptString2);
                        }
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            b bVar = new b();
            bVar.a = arrayList;
            bVar.b = arrayList2;
            bVar.c = arrayList3;
            return bVar;
        }
    }

    public static final class b {

        @NotNull
        public ArrayList a;

        @NotNull
        public ArrayList b;

        @NotNull
        public ArrayList c;
    }

    public static final class c extends Dialog {
        public c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, 2131953023);
        }

        @Override // android.app.Dialog
        public final void onBackPressed() {
            DeviceAuthDialog.this.getClass();
            super.onBackPressed();
        }
    }

    public final void E2(String str, b bVar, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.onSuccess(str2, p.b(), str, bVar.a, bVar.b, bVar.c, AccessTokenSource.DEVICE_AUTH, date, null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    @NotNull
    public final View F2(boolean z) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        i.e(layoutInflater, "requireActivity().layoutInflater");
        View viewInflate = layoutInflater.inflate(z ? 2131558975 : 2131558973, (ViewGroup) null);
        i.e(viewInflate, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(2131365555);
        i.e(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362898);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131362598);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
        }
        ((Button) viewFindViewById3).setOnClickListener(new com.aliexpress.module.cart.biz.components.combine_order.widget.b(this, 1));
        View viewFindViewById4 = viewInflate.findViewById(2131362836);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) viewFindViewById4;
        this.c = textView;
        textView.setText(Html.fromHtml(getString(2131887271)));
        return viewInflate;
    }

    public final void G2() {
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.h;
            if (requestState != null) {
                yg1.a aVar = yg1.a.a;
                yg1.a.a(requestState.b);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.onCancel();
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void H2(@NotNull FacebookException facebookException) {
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.h;
            if (requestState != null) {
                yg1.a aVar = yg1.a.a;
                yg1.a.a(requestState.b);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.onError(facebookException);
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void I2(final String str, long j, Long l) {
        Date date;
        Bundle bundleA = androidx.recyclerview.widget.c.a(ProtocolConst.KEY_FIELDS, "id,permissions,name");
        if (j != 0) {
            date = new Date((j * 1000) + new Date().getTime());
        } else {
            date = null;
        }
        final Date date2 = l.longValue() != 0 ? new Date(l.longValue() * 1000) : null;
        AccessToken accessToken = new AccessToken(str, p.b(), ConnectionServiceManager.TYPE_NONE, null, null, null, null, date, null, date2, null, 1024, null);
        final Date date3 = date;
        String str2 = GraphRequest.j;
        GraphRequest graphRequestG = GraphRequest.c.g(accessToken, "me", new GraphRequest.b() { // from class: com.facebook.login.e
            @Override // com.facebook.GraphRequest.b
            public final void a(GraphResponse graphResponse) {
                JSONException jSONException;
                final DeviceAuthDialog deviceAuthDialog = this.a;
                final String str3 = str;
                final Date date4 = date3;
                final Date date5 = date2;
                i.f(deviceAuthDialog, "this$0");
                if (deviceAuthDialog.e.get()) {
                    return;
                }
                FacebookRequestError facebookRequestError = graphResponse.c;
                if (facebookRequestError != null) {
                    FacebookException exception = facebookRequestError.getException();
                    if (exception == null) {
                        exception = new FacebookException();
                    }
                    deviceAuthDialog.H2(exception);
                    return;
                }
                try {
                    JSONObject jSONObject = graphResponse.b;
                    if (jSONObject == null) {
                        try {
                            jSONObject = new JSONObject();
                        } catch (JSONException e) {
                            jSONException = e;
                            deviceAuthDialog.H2(new FacebookException(jSONException));
                            return;
                        }
                    }
                    final String string = jSONObject.getString(ProtocolConst.KEY_ID);
                    i.e(string, "jsonObject.getString(\"id\")");
                    final DeviceAuthDialog.b bVarA = DeviceAuthDialog.a.a(jSONObject);
                    String string2 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
                    i.e(string2, "jsonObject.getString(\"name\")");
                    DeviceAuthDialog.RequestState requestState = deviceAuthDialog.h;
                    if (requestState != null) {
                        a aVar = a.a;
                        a.a(requestState.b);
                    }
                    FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                    o oVarB = FetchedAppSettingsManager.b(p.b());
                    if (!i.a(oVarB == null ? null : Boolean.valueOf(oVarB.e.contains(SmartLoginOption.RequireConfirm)), Boolean.TRUE) || deviceAuthDialog.j) {
                        deviceAuthDialog.E2(string, bVarA, str3, date4, date5);
                        return;
                    }
                    deviceAuthDialog.j = true;
                    String string3 = deviceAuthDialog.getResources().getString(2131887292);
                    i.e(string3, "resources.getString(R.string.com_facebook_smart_login_confirmation_title)");
                    String string4 = deviceAuthDialog.getResources().getString(2131887291);
                    i.e(string4, "resources.getString(R.string.com_facebook_smart_login_confirmation_continue_as)");
                    String string5 = deviceAuthDialog.getResources().getString(2131887290);
                    i.e(string5, "resources.getString(R.string.com_facebook_smart_login_confirmation_cancel)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                    AlertDialog.Builder builder = new AlertDialog.Builder(deviceAuthDialog.getContext());
                    builder.setMessage(string3).setCancelable(true).setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: com.facebook.login.f
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            DeviceAuthDialog deviceAuthDialog2 = deviceAuthDialog;
                            i.f(deviceAuthDialog2, "this$0");
                            String str5 = string;
                            i.f(str5, "$userId");
                            DeviceAuthDialog.b bVar = bVarA;
                            i.f(bVar, "$permissions");
                            String str6 = str3;
                            i.f(str6, "$accessToken");
                            deviceAuthDialog2.E2(str5, bVar, str6, date4, date5);
                        }
                    }).setPositiveButton((CharSequence) string5, (DialogInterface.OnClickListener) new com.aliexpress.module.view.settings.a(deviceAuthDialog, 1));
                    builder.create().show();
                } catch (JSONException e2) {
                    jSONException = e2;
                }
            }
        });
        graphRequestG.k(HttpMethod.GET);
        graphRequestG.d = bundleA;
        graphRequestG.d();
    }

    public final void J2() {
        RequestState requestState = this.h;
        if (requestState != null) {
            requestState.e = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        RequestState requestState2 = this.h;
        bundle.putString("code", requestState2 == null ? null : requestState2.c);
        StringBuilder sb = new StringBuilder();
        int i = q0.a;
        sb.append(p.b());
        sb.append('|');
        sb.append(p.c());
        bundle.putString(AccessToken.ACCESS_TOKEN_KEY, sb.toString());
        String str = GraphRequest.j;
        this.f = new GraphRequest(null, "device/login_status", bundle, HttpMethod.POST, new GraphRequest.b() { // from class: com.facebook.login.c
            @Override // com.facebook.GraphRequest.b
            public final void a(GraphResponse graphResponse) {
                DeviceAuthDialog deviceAuthDialog = this.a;
                i.f(deviceAuthDialog, "this$0");
                if (deviceAuthDialog.e.get()) {
                    return;
                }
                FacebookRequestError facebookRequestError = graphResponse.c;
                if (facebookRequestError == null) {
                    try {
                        JSONObject jSONObject = graphResponse.b;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        String string = jSONObject.getString(AccessToken.ACCESS_TOKEN_KEY);
                        i.e(string, "resultObject.getString(\"access_token\")");
                        deviceAuthDialog.I2(string, jSONObject.getLong(AccessToken.EXPIRES_IN_KEY), Long.valueOf(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME)));
                        return;
                    } catch (JSONException e) {
                        deviceAuthDialog.H2(new FacebookException(e));
                        return;
                    }
                }
                int subErrorCode = facebookRequestError.getSubErrorCode();
                if (subErrorCode == 1349174 || subErrorCode == 1349172) {
                    deviceAuthDialog.K2();
                    return;
                }
                if (subErrorCode != 1349152) {
                    if (subErrorCode == 1349173) {
                        deviceAuthDialog.G2();
                        return;
                    }
                    FacebookRequestError facebookRequestError2 = graphResponse.c;
                    FacebookException exception = facebookRequestError2 == null ? null : facebookRequestError2.getException();
                    if (exception == null) {
                        exception = new FacebookException();
                    }
                    deviceAuthDialog.H2(exception);
                    return;
                }
                DeviceAuthDialog.RequestState requestState3 = deviceAuthDialog.h;
                if (requestState3 != null) {
                    a aVar = a.a;
                    a.a(requestState3.b);
                }
                LoginClient.Request request = deviceAuthDialog.k;
                if (request != null) {
                    deviceAuthDialog.M2(request);
                } else {
                    deviceAuthDialog.G2();
                }
            }
        }, 32).d();
    }

    public final void K2() {
        RequestState requestState = this.h;
        Long lValueOf = requestState == null ? null : Long.valueOf(requestState.d);
        if (lValueOf != null) {
            this.g = DeviceAuthMethodHandler.INSTANCE.a().schedule((Runnable) new a5.c(this, 4), lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    public final void L2(RequestState requestState) {
        Bitmap bitmapCreateBitmap;
        boolean zD;
        this.h = requestState;
        TextView textView = this.b;
        if (textView == null) {
            i.o("confirmationCode");
            throw null;
        }
        textView.setText(requestState.b);
        yg1.a aVar = yg1.a.a;
        String str = requestState.a;
        if (dh1.a.b(yg1.a.class)) {
            bitmapCreateBitmap = null;
        } else {
            try {
                EnumMap enumMap = new EnumMap(EncodeHintType.class);
                enumMap.put(EncodeHintType.MARGIN, 2);
                try {
                    hl1.b bVarA = new d().a(str, BarcodeFormat.QR_CODE, 200, 200, enumMap);
                    int i = bVarA.b;
                    int i2 = bVarA.a;
                    int[] iArr = new int[i * i2];
                    if (i > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            int i5 = i3 * i2;
                            if (i2 > 0) {
                                int i6 = 0;
                                while (true) {
                                    int i7 = i6 + 1;
                                    iArr[i5 + i6] = bVarA.b(i6, i3) ? -16777216 : -1;
                                    if (i7 >= i2) {
                                        break;
                                    } else {
                                        i6 = i7;
                                    }
                                }
                            }
                            if (i4 >= i) {
                                break;
                            } else {
                                i3 = i4;
                            }
                        }
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    try {
                        bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i);
                    } catch (WriterException unused) {
                    }
                } catch (WriterException unused2) {
                    bitmapCreateBitmap = null;
                }
            } catch (Throwable th) {
                dh1.a.a(yg1.a.class, th);
            }
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCreateBitmap);
        TextView textView2 = this.c;
        if (textView2 == null) {
            i.o("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.b;
        if (textView3 == null) {
            i.o("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.a;
        if (view == null) {
            i.o("progressBar");
            throw null;
        }
        view.setVisibility(8);
        if (!this.j) {
            yg1.a aVar2 = yg1.a.a;
            String str2 = requestState.b;
            if (dh1.a.b(yg1.a.class)) {
                zD = false;
            } else {
                try {
                    if (yg1.a.c()) {
                        zD = yg1.a.a.d(str2);
                    } else {
                        zD = false;
                    }
                } catch (Throwable th2) {
                    dh1.a.a(yg1.a.class, th2);
                }
            }
            if (zD) {
                l lVar = new l(getContext(), (String) null);
                p pVar = p.a;
                if (d0.c()) {
                    lVar.f(null, "fb_smart_login_service");
                }
            }
        }
        if (requestState.e != 0 && (new Date().getTime() - requestState.e) - (requestState.d * 1000) < 0) {
            K2();
        } else {
            J2();
        }
    }

    public final void M2(@NotNull LoginClient.Request request) {
        i.f(request, ProtocolConst.KEY_REQUEST);
        this.k = request;
        Bundle bundle = new Bundle();
        bundle.putString(com.huawei.hms.support.api.entity.common.CommonConstant.ReqAccessTokenParam.SCOPE_LABEL, TextUtils.join(Constants.Symbol.COMMA, request.getPermissions()));
        p0 p0Var = p0.a;
        p0.H(bundle, com.huawei.hms.support.api.entity.common.CommonConstant.ReqAccessTokenParam.REDIRECT_URI, request.getDeviceRedirectUriString());
        p0.H(bundle, "target_user_id", request.getDeviceAuthTargetUserId());
        StringBuilder sb = new StringBuilder();
        int i = q0.a;
        sb.append(p.b());
        sb.append('|');
        sb.append(p.c());
        bundle.putString(AccessToken.ACCESS_TOKEN_KEY, sb.toString());
        yg1.a aVar = yg1.a.a;
        String str = null;
        if (!dh1.a.b(yg1.a.class)) {
            try {
                HashMap map = new HashMap();
                String str2 = Build.DEVICE;
                i.e(str2, "DEVICE");
                map.put("device", str2);
                String str3 = Build.MODEL;
                i.e(str3, "MODEL");
                map.put(com.taobao.accs.common.Constants.KEY_MODEL, str3);
                String string = new JSONObject(map).toString();
                i.e(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
                str = string;
            } catch (Throwable th) {
                dh1.a.a(yg1.a.class, th);
            }
        }
        bundle.putString("device_info", str);
        String str4 = GraphRequest.j;
        new GraphRequest(null, "device/login", bundle, HttpMethod.POST, new GraphRequest.b() { // from class: com.facebook.login.d
            @Override // com.facebook.GraphRequest.b
            public final void a(GraphResponse graphResponse) {
                DeviceAuthDialog deviceAuthDialog = this.a;
                i.f(deviceAuthDialog, "this$0");
                if (deviceAuthDialog.i) {
                    return;
                }
                FacebookRequestError facebookRequestError = graphResponse.c;
                if (facebookRequestError != null) {
                    FacebookException exception = facebookRequestError.getException();
                    if (exception == null) {
                        exception = new FacebookException();
                    }
                    deviceAuthDialog.H2(exception);
                    return;
                }
                JSONObject jSONObject = graphResponse.b;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                DeviceAuthDialog.RequestState requestState = new DeviceAuthDialog.RequestState();
                try {
                    String string2 = jSONObject.getString("user_code");
                    requestState.b = string2;
                    requestState.a = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string2}, 1));
                    requestState.c = jSONObject.getString("code");
                    requestState.d = jSONObject.getLong("interval");
                    deviceAuthDialog.L2(requestState);
                } catch (JSONException e) {
                    deviceAuthDialog.H2(new FacebookException(e));
                }
            }
        }, 32).d();
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        c cVar = new c(requireActivity());
        cVar.setContentView(F2(yg1.a.c() && !this.j));
        return cVar;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        RequestState requestState;
        i.f(layoutInflater, "inflater");
        View viewOnCreateView = super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        i iVar = (i) ((FacebookActivity) requireActivity()).getCurrentFragment();
        this.d = (DeviceAuthMethodHandler) (iVar == null ? null : iVar.E2().getCurrentHandler());
        if (bundle == null || (requestState = (RequestState) bundle.getParcelable("request_state")) == null) {
            return viewOnCreateView;
        }
        L2(requestState);
        return viewOnCreateView;
    }

    public final void onDestroyView() {
        this.i = true;
        this.e.set(true);
        super.onDestroyView();
        s sVar = this.f;
        if (sVar != null) {
            sVar.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        i.f(dialogInterface, QuickReplyInfo.ACTION_TYPE_DIALOG);
        super.onDismiss(dialogInterface);
        if (this.i) {
            return;
        }
        G2();
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        i.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (this.h != null) {
            bundle.putParcelable("request_state", this.h);
        }
    }
}
