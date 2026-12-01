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
        public RemoteCallArgs[] newArray(int i) {
            return new RemoteCallArgs[i];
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
        StringBuilder sb = new StringBuilder("RemoteCallArgs{pid=");
        sb.append(this.pid);
        sb.append(", sourceProcessName=");
        sb.append(this.sourceProcessName);
        sb.append(", className=");
        sb.append(this.className);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", argTypes=");
        return z0.b(sb, Arrays.toString(this.argTypes), '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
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
        for (int i = 0; i < parameterTypes.length; i++) {
            this.argTypes[i] = parameterTypes[i].getName();
        }
    }

    public RemoteCallArgs(Parcel parcel) {
        this.pid = parcel.readInt();
        this.sourceProcessName = parcel.readString();
        this.className = parcel.readString();
        this.method = parcel.readString();
        this.action = parcel.readString();
        this.remoteSignature = parcel.readInt();
        int i = parcel.readInt();
        if (i > 0) {
            String[] strArr = new String[i];
            this.argTypes = strArr;
            parcel.readStringArray(strArr);
            this.args = parcel.readArray(getClass().getClassLoader());
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.argTypes;
                if (i2 >= strArr2.length) {
                    break;
                }
                if (strArr2[i2].equals(JSONObject.class.getName())) {
                    Object[] objArr = this.args;
                    if (objArr[i2] instanceof Map) {
                        objArr[i2] = new JSONObject((Map) this.args[i2]);
                    }
                }
                i2++;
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
