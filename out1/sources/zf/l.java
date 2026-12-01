package zf;

import androidx.annotation.Nullable;
import androidx.room.TypeConverter;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBodyContent;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBodyExts;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    @TypeConverter
    public static AgooPushMessageBodyContent a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791119419")) {
            return (AgooPushMessageBodyContent) iSurgeon.surgeon$dispatch("1791119419", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        try {
            return (AgooPushMessageBodyContent) JSON.parseObject(str, AgooPushMessageBodyContent.class);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("parse_message_error", th2);
            return null;
        }
    }

    @Nullable
    @TypeConverter
    public static AgooPushMessageBodyExts b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230691751")) {
            return (AgooPushMessageBodyExts) iSurgeon.surgeon$dispatch("230691751", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        try {
            return (AgooPushMessageBodyExts) JSON.parseObject(str, AgooPushMessageBodyExts.class);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("parse_ext_error", th2);
            return null;
        }
    }

    @Nullable
    @TypeConverter
    public static String c(@Nullable AgooPushMessageBodyContent agooPushMessageBodyContent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213431278")) {
            return (String) iSurgeon.surgeon$dispatch("-1213431278", new Object[]{agooPushMessageBodyContent});
        }
        if (agooPushMessageBodyContent == null) {
            return null;
        }
        try {
            return JSON.toJSONString(agooPushMessageBodyContent);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("to_message_error", th2);
            return null;
        }
    }

    @Nullable
    @TypeConverter
    public static String d(@Nullable AgooPushMessageBodyExts agooPushMessageBodyExts) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285856087")) {
            return (String) iSurgeon.surgeon$dispatch("-285856087", new Object[]{agooPushMessageBodyExts});
        }
        if (agooPushMessageBodyExts == null) {
            return null;
        }
        try {
            return JSON.toJSONString(agooPushMessageBodyExts);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("to_ext_error", th2);
            return null;
        }
    }
}
