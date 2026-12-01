package com.taobao.process.interaction.data;

import aa0.z0;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.alibaba.fastjson.JSONObject;
import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteCallArgs implements Parcelable {
    private static final String TAG = "RemoteCallArgs";
    private String action;
    private String[] argTypes;
    private Object[] args;
    private String className;
    private Parcelable data;
    private Map<String, Object> extraData;
    private String method;
    private int pid;
    private int remoteSignature;
    private String sourceProcessName;
    private static AtomicInteger sAtomicIndex = new AtomicInteger(0);
    public static final Parcelable.Creator<RemoteCallArgs> CREATOR = new Parcelable.Creator<RemoteCallArgs>() { // from class: com.taobao.process.interaction.data.RemoteCallArgs.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteCallArgs createFromParcel(Parcel parcel) {
            return new RemoteCallArgs(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteCallArgs[] newArray(int i12) {
            return new RemoteCallArgs[i12];
        }
    };

    public RemoteCallArgs(Extension extension, Method method, Object[] objArr, Parcelable parcelable) {
        this(extension.getClass().getName(), method, objArr);
        this.data = parcelable;
    }

    public void addExtraData(String str, Object obj) {
        if (this.extraData == null) {
            this.extraData = new HashMap();
        }
        this.extraData.put(str, obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAction() {
        return this.action;
    }

    public String[] getArgTypes() {
        return this.argTypes;
    }

    public Object[] getArgs() {
        return this.args;
    }

    public String getClassName() {
        return this.className;
    }

    public Parcelable getData() {
        return this.data;
    }

    public Object getExtraData(String str) {
        Map<String, Object> map = this.extraData;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public String getMethodName() {
        return this.method;
    }

    public int getPid() {
        return this.pid;
    }

    public int getRemoteSignature() {
        return this.remoteSignature;
    }

    public String getSourceProcessName() {
        return this.sourceProcessName;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteCallArgs{pid=");
        sb2.append(this.pid);
        sb2.append(", sourceProcessName=");
        sb2.append(this.sourceProcessName);
        sb2.append(", className=");
        sb2.append(this.className);
        sb2.append(", method=");
        sb2.append(this.method);
        sb2.append(", argTypes=");
        return z0.b(sb2, Arrays.toString(this.argTypes), '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.pid);
        parcel.writeString(this.sourceProcessName);
        parcel.writeString(this.className);
        parcel.writeString(this.method);
        parcel.writeString(this.action);
        parcel.writeInt(this.remoteSignature);
        Object[] objArr = this.args;
        int length = objArr == null ? 0 : objArr.length;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeStringArray(this.argTypes);
            parcel.writeArray(this.args);
        }
        parcel.writeParcelable(this.data, 0);
        if (this.extraData == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeMap(this.extraData);
        }
    }

    private RemoteCallArgs(String str, Method method, Object[] objArr) {
        this.remoteSignature = sAtomicIndex.incrementAndGet();
        this.sourceProcessName = ProcessUtils.getProcessName();
        this.pid = Process.myPid();
        this.className = str;
        this.method = method.getName();
        this.args = objArr;
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length <= 0) {
            return;
        }
        this.argTypes = new String[parameterTypes.length];
        for (int i12 = 0; i12 < parameterTypes.length; i12++) {
            this.argTypes[i12] = parameterTypes[i12].getName();
        }
    }

    public RemoteCallArgs(Parcel parcel) {
        this.pid = parcel.readInt();
        this.sourceProcessName = parcel.readString();
        this.className = parcel.readString();
        this.method = parcel.readString();
        this.action = parcel.readString();
        this.remoteSignature = parcel.readInt();
        int i12 = parcel.readInt();
        if (i12 > 0) {
            String[] strArr = new String[i12];
            this.argTypes = strArr;
            parcel.readStringArray(strArr);
            this.args = parcel.readArray(getClass().getClassLoader());
            int i13 = 0;
            while (true) {
                String[] strArr2 = this.argTypes;
                if (i13 >= strArr2.length) {
                    break;
                }
                if (strArr2[i13].equals(JSONObject.class.getName())) {
                    Object[] objArr = this.args;
                    if (objArr[i13] instanceof Map) {
                        objArr[i13] = new JSONObject((Map<String, Object>) this.args[i13]);
                    }
                }
                i13++;
            }
        }
        this.data = parcel.readParcelable(RemoteCallArgs.class.getClassLoader());
        if (parcel.readByte() == 1) {
            HashMap map = new HashMap();
            this.extraData = map;
            parcel.readMap(map, RemoteCallArgs.class.getClassLoader());
        }
    }
}
