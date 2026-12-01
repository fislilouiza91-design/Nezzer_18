package com.taobao.aranger.core.ipc.provider;

import android.app.Application;
import android.content.AttributionSource;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.IContentProvider;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.handler.reply.ReplyHandlerFactory;
import com.taobao.aranger.core.ipc.entity.AttributionSourceState;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IRemoteService;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.IPCThreadCaller;
import com.taobao.aranger.utils.IPCUtils;
import com.taobao.aranger.utils.ServiceCenter;
import com.taobao.aranger.utils.adapter.OrangeAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ARangerProvider extends ContentProvider implements IRemoteService {
    private static final String TAG = "ARangerProvider";
    private static final AtomicBoolean isConnectFlag = new AtomicBoolean(false);
    private final HookIContentProvider mHookIContentProvider = new HookIContentProvider();

    public class HookIContentProvider extends Binder implements IContentProvider {
        /* JADX WARN: Multi-variable type inference failed */
        public HookIContentProvider() {
            attachInterface(this, Constants.DEFAULT_CONTENT_DESCRIPTOR);
        }

        @Keep
        public IBinder asBinder() {
            return this;
        }

        @Keep
        public Bundle call(String str, String str2, @Nullable String str3, @Nullable Bundle bundle) {
            return ARangerProvider.this.call(str2, str3, bundle);
        }

        public String getProviderName() {
            return ARangerProvider.this.getClass().getName();
        }

        @Override // android.os.Binder
        @Keep
        public boolean onTransact(int i12, @NonNull Parcel parcel, Parcel parcel2, int i13) {
            Bundle bundle;
            if (i12 == 0) {
                boolean z12 = i13 == 17 || i13 == 1;
                try {
                    final Call callCreateFromParcel = Call.CREATOR.createFromParcel(parcel);
                    if (z12) {
                        IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.HookIContentProvider.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ARangerProvider.this.sendCall(callCreateFromParcel);
                                } catch (Exception e12) {
                                    IPCLog.e(ARangerProvider.TAG, "[onTransact][sendCall]", e12, new Object[0]);
                                }
                            }
                        });
                    } else {
                        Reply replySendCall = ARangerProvider.this.sendCall(callCreateFromParcel);
                        if (!callCreateFromParcel.getMethodWrapper().isVoid() || replySendCall.isError() || replySendCall.getFlowParameterWrappers() != null) {
                            replySendCall.writeToParcel(parcel2, 0);
                        }
                    }
                } catch (Exception e12) {
                    IPCLog.e(ARangerProvider.TAG, "[onTransact][oneway:" + z12 + "][sendCall]", e12, new Object[0]);
                    if (!z12) {
                        Reply.obtain().setErrorCode(10).setErrorMessage(e12.getMessage()).writeToParcel(parcel2, i13);
                    }
                }
                return true;
            }
            if (i12 == 1) {
                try {
                    final ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                    IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.HookIContentProvider.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                List<String> list = arrayListCreateStringArrayList;
                                if (list != null) {
                                    ARangerProvider.this.recycle(list);
                                }
                            } catch (Exception e13) {
                                IPCLog.e(ARangerProvider.TAG, "[onTransact][recycle]", e13, new Object[0]);
                            }
                        }
                    });
                } catch (Exception e13) {
                    IPCLog.e(ARangerProvider.TAG, "[onTransact][recycle] create string array list error", e13, new Object[0]);
                }
                return true;
            }
            if (i12 != 21) {
                return true;
            }
            try {
                parcel.enforceInterface(Constants.DEFAULT_CONTENT_DESCRIPTOR);
                int i14 = Build.VERSION.SDK_INT;
                if (i14 >= 31) {
                    AttributionSourceState.CREATOR.createFromParcel(parcel);
                    parcel.readString();
                } else {
                    parcel.readString();
                    if (i14 == 29) {
                        parcel.readString();
                    }
                    if (i14 == 30) {
                        parcel.readString();
                        parcel.readString();
                    }
                }
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle2 = parcel.readBundle(getClass().getClassLoader());
                if (string != null) {
                    bundle = ARangerProvider.this.call(string, string2, bundle2);
                } else {
                    bundle = new Bundle();
                    bundle.putParcelable(Constants.PARAM_REPLY, Reply.obtain().setErrorCode(40).setErrorMessage("read method null from default call parcel."));
                }
            } catch (Exception e14) {
                IPCLog.e(ARangerProvider.TAG, "[onTransact][callTransaction]", e14, new Object[0]);
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable(Constants.PARAM_REPLY, Reply.obtain().setErrorCode(41).setErrorMessage(e14.toString()));
                bundle = bundle3;
            }
            parcel2.writeNoException();
            parcel2.writeBundle(bundle);
            return true;
        }

        @Keep
        public Bundle call(String str, String str2, String str3, @Nullable String str4, @Nullable Bundle bundle) {
            return ARangerProvider.this.call(str3, str4, bundle);
        }

        @Keep
        public Bundle call(String str, @Nullable String str2, String str3, String str4, @Nullable String str5, @Nullable Bundle bundle) {
            return ARangerProvider.this.call(str4, str5, bundle);
        }

        @Keep
        public Bundle call(AttributionSource attributionSource, String str, String str2, @Nullable String str3, @Nullable Bundle bundle) {
            return ARangerProvider.this.call(str2, str3, bundle);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        str.getClass();
        if (str.equals("call")) {
            bundle.setClassLoader(ARanger.class.getClassLoader());
            Call call = (Call) bundle.getParcelable("call");
            try {
                Reply replySendCall = sendCall(call);
                if (call.getMethodWrapper().isVoid()) {
                    if (!replySendCall.isError()) {
                        if (replySendCall.getFlowParameterWrappers() != null) {
                        }
                    }
                }
                bundle2.putParcelable(Constants.PARAM_REPLY, replySendCall);
                return bundle2;
            } catch (Exception e12) {
                IPCLog.e(TAG, "[call][sendCall]", e12, new Object[0]);
                bundle2.putParcelable(Constants.PARAM_REPLY, Reply.obtain().setErrorCode(10).setErrorMessage(e12.getMessage()));
            }
        } else if (str.equals(Constants.METHOD_RECYCLE_REMOTE)) {
            final ArrayList<String> stringArrayList = bundle.getStringArrayList(Constants.PARAM_KEYS);
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        List<String> list = stringArrayList;
                        if (list != null) {
                            ARangerProvider.this.recycle(list);
                        }
                    } catch (Exception e13) {
                        IPCLog.e(ARangerProvider.TAG, "[call][recycle]", e13, new Object[0]);
                    }
                }
            });
            return bundle2;
        }
        return bundle2;
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public void connect() {
        if (isConnectFlag.compareAndSet(false, true)) {
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent();
                        intent.setAction(Constants.ACTION_CONNECT);
                        intent.putExtra(Constants.PARAM_PROCESS_NAME, IPCUtils.getCurrentProcessName());
                        if (OrangeAdapter.normalChangesEnabled()) {
                            intent.setPackage(ARanger.getContext().getPackageName());
                        }
                        ARanger.getContext().sendBroadcast(intent);
                    } catch (Throwable th2) {
                        IPCLog.e(ARangerProvider.TAG, "[connect][sendBroadcast]", th2, new Object[0]);
                    }
                }
            });
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Keep
    public IContentProvider getIContentProvider() {
        return this.mHookIContentProvider;
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public boolean isRemote() {
        return false;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (getContext() != null) {
            ARanger.init((Application) getContext().getApplicationContext());
        }
        connect();
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) {
        ServiceCenter.getInstance().deleteService(list);
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public Reply sendCall(Call call) {
        try {
            return ReplyHandlerFactory.createReplyHandler(call).handleReply();
        } catch (Exception e12) {
            IPCLog.e(TAG, "[sendCall][handleReply]", e12, new Object[0]);
            return e12 instanceof IPCException ? Reply.obtain().setErrorCode(((IPCException) e12).getErrorCode()).setErrorMessage(e12.getMessage()) : Reply.obtain().setErrorCode(11).setErrorMessage(e12.getMessage());
        }
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
